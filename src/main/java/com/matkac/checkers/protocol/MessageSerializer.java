package com.matkac.checkers.protocol;

public class MessageSerializer {

    public static String serialize(Message message) {
        if (message.payload().isEmpty()) {
            return message.type().name();
        }
        return message.type().name() + " " + message.payload();
    }
}