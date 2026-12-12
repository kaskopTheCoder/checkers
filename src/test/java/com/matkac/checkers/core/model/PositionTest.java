package com.matkac.checkers.core.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    void parsingPositions(){

        Position p1 = Position.parse("A7");
        Position p2 = Position.parse("B1");
        Position p3 = Position.parse("H8");

        assertEquals(0, p1.column());
        assertEquals(6, p1.row());

        assertEquals(1, p2.column());
        assertEquals(0, p2.row());

        assertEquals(7, p3.column());
        assertEquals(7, p3.row());
    }

    @Test
    void checkIfOnBlackTile() {
        Position onBlack = Position.parse("A1");
        Position onWhite = Position.parse("F5");

        assertTrue(onBlack.isBlackTile());
        assertFalse(onWhite.isBlackTile());
    }

    @Test
    void checkIfOnBoard() {
        Position p1 = Position.parse("A7").add(3, -2);
        Position p2 = Position.parse("B1").add(-4, 2);
        Position p3 = Position.parse("H4").add(2, 0);


        assertTrue(p1.isOnBoard());
        assertFalse(p2.isOnBoard());
        assertFalse(p3.isOnBoard());

    }

    @Test
    void checkExceptions() {
        assertThrows(IllegalArgumentException.class, () -> Position.parse("Z9"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse(""));
        assertThrows(IllegalArgumentException.class, () -> Position.parse(null));

    }


}
