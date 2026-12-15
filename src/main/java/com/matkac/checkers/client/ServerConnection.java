package com.matkac.checkers.client;

import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageParser;
import com.matkac.checkers.protocol.MessageSerializer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Network part of the client (MVC/MVP).
 * Hides the socket, so the controller uses only Message objects.
 * receive() returns null when the server closes the connection.
 */
public class ServerConnection {

    private final String host;
    private final int port;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public ServerConnection(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void connect() throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
    }

    public void send(Message message) {
        out.println(MessageSerializer.serialize(message));
    }

    public Message receive() throws IOException {
        String line = in.readLine();
        if (line == null) {
            return null;
        }
        return MessageParser.parse(line);
    }

    public void close() throws IOException {
        socket.close();
    }
}