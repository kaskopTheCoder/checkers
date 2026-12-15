package com.matkac.checkers.server;

import java.io.IOException;
/**
 * Server entry point.
 * Default port 5050 (port 5000 is used by AirPlay on macOS).
 */
public class ServerApp {

    public static void main(String[] args) throws IOException {
        int port = 5050;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        }
        new GameServer(port).start();
    }
}