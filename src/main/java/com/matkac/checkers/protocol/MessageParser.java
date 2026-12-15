package com.matkac.checkers.protocol;
/**
 * Pattern: Factory (static method).
 * Builds a Message from a line "TYPE payload".
 * Why: the text format is in one place. Unknown type -> IllegalArgumentException.
 */
public class MessageParser {

    public static Message parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Pusta wiadomosc");
        }

        String[] parts = line.strip().split(" ", 2);

        MessageType type = MessageType.valueOf(parts[0]);

        String payload = "";
        if (parts.length > 1) {
            payload = parts[1].strip();
        }
        return new Message(type, payload);
    }
}