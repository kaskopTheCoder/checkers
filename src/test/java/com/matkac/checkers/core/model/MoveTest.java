package com.matkac.checkers.core.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoveTest {
    @Test
    public void parseMove() {
        Move move = Move.parse("A3-B4");

        assertEquals(Position.parse("A3"), move.from());
        assertEquals(Position.parse("B4"), move.to());
    }

    @Test
    public void parseLowerCaseAndSpace() {
        Move move = Move.parse("a3 - b4");

        assertEquals(Position.parse("A3"), move.from());
        assertEquals(Position.parse("B4"), move.to());
    }

    @Test
    public void throwExceptionsWhenWrongInput() {
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3B4"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-B4-C5"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-Z9"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse(null));
    }

    @Test
    public void computeDelts() {
        Move move = Move.parse("A3-B5");

        assertEquals(2, move.deltaRow());
        assertEquals(1, move.deltaColumn());
    }
}
