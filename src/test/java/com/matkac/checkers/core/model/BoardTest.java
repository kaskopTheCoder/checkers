package com.matkac.checkers.core.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    public void initializingBoards() {
        Board board = BoardFactory.createBoard();
        assertEquals(12, board.countPieces(Color.BLACK));
        assertEquals(12, board.countPieces(Color.WHITE));
    }

    @Test
    public void movePieces() {
        Board board = BoardFactory.createBoard();

        Position whiteFrom = new Position(2, 2);
        Position whiteTo = new Position(3, 3);

        Position blackFrom = new Position(1, 5);
        Position blackTo = new Position(2, 4);

        board.movePiece(whiteFrom, whiteTo);
        assertTrue(board.tileBasedOnPosition(whiteFrom).isEmpty());
        assertFalse(board.tileBasedOnPosition(whiteTo).isEmpty());

        board.movePiece(blackFrom, blackTo);
        assertTrue(board.tileBasedOnPosition(blackFrom).isEmpty());
        assertFalse(board.tileBasedOnPosition(blackTo).isEmpty());
    }

    @Test
    public void exceptionForPlacingOnWhiteTile() {
        Board board = BoardFactory.createBoard();

        Position whiteFrom = new Position(0, 2);
        Position whiteTo = new Position(0, 3);

        assertThrows(IllegalArgumentException.class, () -> board.movePiece(whiteFrom, whiteTo));
        assertTrue(board.tileBasedOnPosition(whiteTo).isEmpty());
        assertFalse(board.tileBasedOnPosition(whiteFrom).isEmpty());

    }

    @Test
    public void middleEmpty() {
        Board board = BoardFactory.createBoard();

        for (int c = 0; c < Position.MAX; c++) {
            for (int r = 3; r < 5; r++){
                Position p = new Position(c,r);
                assertTrue(board.tileBasedOnPosition(p).isEmpty());
            }
        }

    }
}
