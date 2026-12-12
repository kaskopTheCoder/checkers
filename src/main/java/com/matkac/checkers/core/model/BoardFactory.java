package com.matkac.checkers.core.model;

public class BoardFactory {
    //Factory wzorzec;
    private BoardFactory() {}

    public static Board createBoard() {
        Board board = new Board();

        for (int c = 0; c < Position.MAX; c++) {
            for (int r = 0; r < Position.MAX; r++) {
                Position p = new Position(c, r);
                if (!p.isBlackTile()) continue;
                if (r < 3) {
                    board.place(p, Piece.common(Color.WHITE));
                } else if (r > 4) {
                    board.place(p, Piece.common(Color.BLACK));
                }
            }
        }

        return board;
    }

    //method for testing Board class
    public static Board createEmptyBoard(){
        return new Board();
    }
}
