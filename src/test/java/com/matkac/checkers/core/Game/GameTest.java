package com.matkac.checkers.core.game;

import com.matkac.checkers.core.model.*;
import com.matkac.checkers.core.rules.ClassicRuleSet;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private MoveResult move(Game g, Color c, String m) {
        return g.makeMove(c, Move.parse(m));
    }

    @Test
    public void whiteStarts() {
        Game g = new Game();
        assertEquals(Color.WHITE, g.getCurrentColor());
        assertEquals(GameStatus.IN_PROGRESS, g.getGameStatus());
    }

    @Test
    public void blackCannotStart() {
        Game g = new Game();
        MoveResult r = move(g, Color.BLACK, "B6-C5");
        assertFalse(r.success());
        assertEquals(Color.WHITE, g.getCurrentColor());
    }

    @Test
    public void turnsAlternate() {
        Game g = new Game();
        assertTrue(move(g, Color.WHITE, "C3-D4").success());
        assertEquals(Color.BLACK, g.getCurrentColor());
        assertTrue(move(g, Color.BLACK, "B6-C5").success());
        assertEquals(Color.WHITE, g.getCurrentColor());
    }

    @Test
    public void moveIsAppliedToBoard() {
        Game g = new Game();
        move(g, Color.WHITE, "C3-D4");
        assertTrue(g.getBoard().isEmpty(Position.parse("C3")));
        assertFalse(g.getBoard().isEmpty(Position.parse("D4")));
    }

    @Test
    public void illegalMoveChangesNothing() {
        Game g = new Game();
        MoveResult r = move(g, Color.WHITE, "A3-A5");
        assertFalse(r.success());
        assertNotNull(r.error("error"));
        assertEquals(Color.WHITE, g.getCurrentColor());
        assertFalse(g.getBoard().isEmpty(Position.parse("A3")));
        assertEquals(12, g.getBoard().countPieces(Color.WHITE));
    }

    @Test
    public void capturedPieceIsRemoved() {
        Board b = BoardFactory.createEmptyBoard();
        b.place(Position.parse("A3"), Piece.common(Color.WHITE));
        b.place(Position.parse("B4"), Piece.common(Color.BLACK));
        b.place(Position.parse("H8"), Piece.common(Color.BLACK));
        Game g = new Game(b, new ClassicRuleSet());

        MoveResult r = move(g, Color.WHITE, "A3-C5");

        assertTrue(r.success());
        assertTrue(r.isCapture());
        assertTrue(b.isEmpty(Position.parse("B4")));
        assertTrue(b.isEmpty(Position.parse("A3")));
        assertFalse(b.isEmpty(Position.parse("C5")));
        assertEquals(1, b.countPieces(Color.BLACK));
        assertEquals(Color.BLACK, g.getCurrentColor());
    }

}