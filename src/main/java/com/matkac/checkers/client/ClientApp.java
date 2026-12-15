package com.matkac.checkers.client;

import java.io.IOException;
/**
 * Client entry point.
 * Creates the connection, view and controller and wires them together.
 * Default server: localhost:5050.
 */
public class    ClientApp {

    public static void main(String[] args) throws IOException {
        String host = "localhost";
        int port = 5050;
        if (args.length > 0) {
            host = args[0];
        }
        if (args.length > 1) {
            port = Integer.parseInt(args[1]);
        }

        ServerConnection connection = new ServerConnection(host, port);
        GameView view = new ConsoleView();
        new ClientController(connection, view).start();
    }
}