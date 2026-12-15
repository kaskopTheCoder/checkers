package com.matkac.checkers.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class GameServer {

    private final int port;
    private final Lobby lobby = new Lobby(); // jedno wspólne lobby dla wszystkich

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