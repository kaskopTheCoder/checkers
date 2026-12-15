package com.matkac.checkers.protocol;
/**
 * Immutable message (record): type + text payload.
 * The payload is never null.
 */
public record Message(MessageType type, String payload) {

    public Message {
        if (payload == null) {
            payload = "";
        }
    }
}