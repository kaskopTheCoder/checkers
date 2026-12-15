package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageSerializer;

import java.io.PrintWriter;

/** Wzorzec Adapter: zamienia Message na tekst i wysyła go przez gniazdo. */
public class SocketPlayerConnection implements PlayerConnection {

    private final PrintWriter out;

    public SocketPlayerConnection(PrintWriter out) {
        this.out = out;
    }

    @Override
    public void send(Message message) {
        out.println(MessageSerializer.serialize(message));
    }
}