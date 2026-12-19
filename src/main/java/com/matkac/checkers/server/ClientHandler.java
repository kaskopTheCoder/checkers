package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageParser;
import com.matkac.checkers.protocol.MessageType;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Serves one client in its own thread.
 * Sends through the PlayerConnection adapter,
 * so game logic never touches the socket.
 * Only parses and passes messages on: rules are checked in GameSession.
 */
public class ClientHandler implements Runnable {

    private final Socket socket;
    private final Lobby lobby;
    private GameSession session;

    public ClientHandler(Socket socket, Lobby lobby) {
        this.socket = socket;
        this.lobby = lobby;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            PlayerConnection connection = new SocketPlayerConnection(out);

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println("Odebrano: " + line);
                try {
                    Message message = MessageParser.parse(line);
                    handle(message, connection);
                } catch (IllegalArgumentException e) {
                    connection.send(new Message(MessageType.ERROR, e.getMessage()));
                }
            }
        } catch (IOException e) {
            System.out.println("Błąd klienta: " + e.getMessage());
        }
        System.out.println("Klient się rozłączył");
    }

    private void handle(Message message, PlayerConnection connection) {
        switch (message.type()) {
            case JOIN -> {
                if (session != null) {
                    connection.send(new Message(MessageType.ERROR, "Już dołączyłeś do gry"));
                } else {
                    session = lobby.join(connection);
                }
            }
            case MOVE -> {
                if (session == null) {
                    connection.send(new Message(MessageType.ERROR, "Najpierw wpisz join"));
                } else {
                    session.handleMove(connection, message.payload());
                }
            }
            default -> connection.send(new Message(MessageType.ERROR, "Nieobsługiwany typ wiadomości"));
        }
    }
}