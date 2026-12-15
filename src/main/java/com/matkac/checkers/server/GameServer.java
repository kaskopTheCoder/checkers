package com.matkac.checkers.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
/**
 * Accepts connections, one thread per client,
 * so one player never blocks another.
 * All clients share one Lobby.
 */
public class GameServer {

    private final int port;
    private final Lobby lobby = new Lobby();

    public GameServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serwer nasłuchuje na porcie " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Połączył się klient: " + socket.getRemoteSocketAddress());
                new Thread(new ClientHandler(socket, lobby)).start();
            }
        }
    }
}