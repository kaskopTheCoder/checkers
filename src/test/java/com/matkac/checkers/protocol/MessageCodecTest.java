package com.matkac.checkers.protocol;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests serialize and parse: with and without payload,
 * round trip, unknown type and empty line.
 */
class MessageCodecTest {

    @Test
    void serializeMessageWithPayload() {
        Message message = new Message(MessageType.MOVE, "A3-B4");
        assertEquals("MOVE A3-B4", MessageSerializer.serialize(message));
    }

    @Test
    void serializeMessageWithoutPayload() {
        Message message = new Message(MessageType.JOIN, "");
        assertEquals("JOIN", MessageSerializer.serialize(message));
    }

    @Test
    void parseMessageWithPayload() {
        Message message = MessageParser.parse("MOVE A3-B4");
        assertEquals(MessageType.MOVE, message.type());
        assertEquals("A3-B4", message.payload());
    }

    @Test
    void parseMessageWithoutPayload() {
        Message message = MessageParser.parse("JOIN");
        assertEquals(MessageType.JOIN, message.type());
        assertEquals("", message.payload());
    }

    @Test
    void parseKeepsSpacesInPayload() {
        Message message = MessageParser.parse("ERROR Nie twoja tura");
        assertEquals("Nie twoja tura", message.payload());
    }

    @Test
    void serializeAndParseGiveTheSameMessage() {
        Message original = new Message(MessageType.STATE, "abc");
        String text = MessageSerializer.serialize(original);
        assertEquals(original, MessageParser.parse(text));
    }

    @Test
    void parseUnknownTypeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MessageParser.parse("DANCE now"));
    }

    @Test
    void parseEmptyLineThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MessageParser.parse("   "));
    }
}