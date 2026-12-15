package com.matkac.checkers.server;

import java.io.IOException;

public class ServerApp {

    public static void main(String[] args) throws IOException {
        int port = 5050;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        }
        new GameServer(port).start();
    }
}