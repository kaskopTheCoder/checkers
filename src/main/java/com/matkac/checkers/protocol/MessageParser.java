package com.matkac.checkers.protocol;

public class MessageParser {

    public static Message parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Pusta wiadomosc");
        }

        String[] parts = line.strip().split(" ", 2);

        // valueOf rzuci IllegalArgumentException, jeśli typ nie istnieje
        MessageType type = MessageType.valueOf(parts[0]);

        String payload = "";
        if (parts.length > 1) {
            payload = parts[1].strip();
        }
        return new Message(type, payload);
    }
}