package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageSerializer;

import java.io.PrintWriter;

/**
 * Pattern: Adapter.
 * Adapts a socket PrintWriter to PlayerConnection:
 * Message -> text -> socket.
 */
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