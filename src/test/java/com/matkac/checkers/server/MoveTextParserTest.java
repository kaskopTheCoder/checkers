package com.matkac.checkers.server;

import com.matkac.checkers.core.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoveTextParserTest {

    @Test
    void parsesFirstField() {
        Position position = MoveTextParser.parsePosition("A1");
        assertEquals(0, position.column());
        assertEquals(0, position.row());
    }

    @Test
    void parsesLastField() {
        Position position = MoveTextParser.parsePosition("H8");
        assertEquals(7, position.column());
        assertEquals(7, position.row());
    }

    @Test
    void parsesMove() {
        ParsedMove move = MoveTextParser.parse("A3-B4");
        assertEquals(new Position(0, 2), move.from());
        assertEquals(new Position(1, 3), move.to());
    }

    @Test
    void acceptsLowerCase() {
        assertEquals(MoveTextParser.parse("A3-B4"), MoveTextParser.parse("a3-b4"));
    }

    @Test
    void rejectsWrongFormat() {
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("A3B4"));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("A3-"));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("A3-B4-C5"));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse(""));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse(null));
    }

    @Test
    void rejectsFieldOutsideBoard() {
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("Z9-B4"));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("A0-B1"));
        assertThrows(IllegalArgumentException.class, () -> MoveTextParser.parse("A9-B1"));
    }
}