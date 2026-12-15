package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RulesTest {

    private Board board;
    private RuleSet rules;

    @BeforeEach
    public void setUp() {
        board = BoardFactory.createEmptyBoard();
        rules = new ClassicRuleSet();
    }

    private void put(String pos, Color color) {
        board.place(Position.parse(pos), Piece.common(color));
    }

    private ValidationResult check(Color player, String move) {
        return rules.validate(board, player, Move.parse(move));
    }



    @Test
    public void whiteMovesForward() {
        put("A3", Color.WHITE);
        assertTrue(check(Color.WHITE, "A3-B4").valid());
    }

    @Test
    public void blackMovesDown() {
        put("B6", Color.BLACK);
        assertTrue(check(Color.BLACK, "B6-A5").valid());
    }

    @Test
    public void whiteCannotMoveBackward() {
        put("B4", Color.WHITE);
        assertFalse(check(Color.WHITE, "B4-A3").valid());
    }

    @Test
    public void blackCannotMoveUp() {
        put("B6", Color.BLACK);
        assertFalse(check(Color.BLACK, "B6-C7").valid());
    }

    @Test
    public void cannotMoveOntoOccupiedTile() {
        put("A3", Color.WHITE);
        put("B4", Color.BLACK);
        assertFalse(check(Color.WHITE, "A3-B4").valid());
    }

    @Test
    public void cannotMoveStraightOrSideways() {
        put("B4", Color.WHITE);
        assertFalse(check(Color.WHITE, "B4-B5").valid());
        assertFalse(check(Color.WHITE, "B4-C4").valid());
    }

    @Test
    public void cannotMoveThreeTiles() {
        put("A1", Color.WHITE);
        assertFalse(check(Color.WHITE, "A1-D4").valid());
    }

    @Test
    public void cannotMoveToLightTile() {
        put("A3", Color.WHITE);
        assertFalse(check(Color.WHITE, "A3-A4").valid());
    }

    @Test
    public void cannotMoveOutsideBoard() {
        put("A3", Color.WHITE);
        ValidationResult r = rules.validate(board, Color.WHITE,
                new Move(Position.parse("A3"), new Position(-1, 3)));
        assertFalse(r.valid());
    }

    @Test
    public void cannotMoveFromEmptyTile() {
        assertFalse(check(Color.WHITE, "A3-B4").valid());
    }

    @Test
    public void cannotMoveOpponentsPiece() {
        put("A3", Color.BLACK);
        assertFalse(check(Color.WHITE, "A3-B4").valid());
    }


    @Test
    public void whiteCapturesForward() {
        put("A3", Color.WHITE);
        put("B4", Color.BLACK);
        ValidationResult r = check(Color.WHITE, "A3-C5");
        assertTrue(r.valid());
        assertEquals(Position.parse("B4"), r.capturedAt());
    }

    @Test
    public void whiteCapturesBackward() {
        put("C5", Color.WHITE);
        put("B4", Color.BLACK);
        ValidationResult r = check(Color.WHITE, "C5-A3");
        assertTrue(r.valid());
        assertEquals(Position.parse("B4"), r.capturedAt());
    }

    @Test
    public void cannotCaptureOwnPiece() {
        put("A3", Color.WHITE);
        put("B4", Color.WHITE);
        assertFalse(check(Color.WHITE, "A3-C5").valid());
    }

    @Test
    public void cannotJumpOverEmptyTile() {
        put("A3", Color.WHITE);
        assertFalse(check(Color.WHITE, "A3-C5").valid());
    }

    @Test
    public void cannotLandOnOccupiedTile() {
        put("A3", Color.WHITE);
        put("B4", Color.BLACK);
        put("C5", Color.BLACK);
        assertFalse(check(Color.WHITE, "A3-C5").valid());
    }
}