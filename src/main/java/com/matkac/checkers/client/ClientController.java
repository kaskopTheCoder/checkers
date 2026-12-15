package com.matkac.checkers.client;

import com.matkac.checkers.client.view.BoardRenderer;
import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageType;

import java.io.IOException;
/**
 * Pattern: MVC/MVP (Controller).
 * Player input goes to the server, server messages go to the view.
 * A separate thread receives messages, so waiting for input does not block output.
 * No game logic here: the server validates moves.
 */
public class ClientController {

    private final ServerConnection connection;
    private final GameView view;
    private volatile boolean running = true;

    public ClientController(ServerConnection connection, GameView view) {
        this.connection = connection;
        this.view = view;
    }

    public void start() throws IOException {
        connection.connect();
        view.showMessage("Połączono z serwerem. Wpisz: join, ruch (np. A3-B4) albo quit.");

        Thread receiver = new Thread(this::receiveMessages);
        receiver.setDaemon(true);
        receiver.start();

        String input;
        while ((input = view.readInput()) != null) {
            if (input.equalsIgnoreCase("quit")) {
                break;
            }
            connection.send(createMessage(input));
        }

        running = false;
        connection.close();
    }

    private Message createMessage(String input) {
        if (input.equalsIgnoreCase("join")) {
            return new Message(MessageType.JOIN, "");
        }
        return new Message(MessageType.MOVE, input.strip());
    }

    private void receiveMessages() {
        try {
            Message message;
            while ((message = connection.receive()) != null) {
                String payload = message.payload();
                if (message.type() == MessageType.STATE) {
                    payload = BoardRenderer.renderBoard(payload);
                }
                view.showMessage("Serwer: " + message.type() + " " + payload);
            }
            view.showMessage("Serwer zamknął połączenie.");
        } catch (IOException e) {
            if (running) {
                view.showMessage("Błąd połączenia: " + e.getMessage());
            }
        } catch (IllegalArgumentException e) {
            view.showMessage("Niepoprawna wiadomość od serwera: " + e.getMessage());
        }
    }
}