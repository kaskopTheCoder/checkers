package com.matkac.checkers.protocol;

public record Message(MessageType type, String payload) {

    public Message {
        if (payload == null) {
            payload = "";
        }
    }
}