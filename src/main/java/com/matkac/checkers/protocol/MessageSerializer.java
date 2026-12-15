package com.matkac.checkers.protocol;
/**
 * Opposite of MessageParser: Message -> one text line.
 * Why: the wire format stays in one place.
 */
public class MessageSerializer {

    public static String serialize(Message message) {
        if (message.payload().isEmpty()) {
            return message.type().name();
        }
        return message.type().name() + " " + message.payload();
    }
}