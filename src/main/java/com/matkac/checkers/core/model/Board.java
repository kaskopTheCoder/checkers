package com.matkac.checkers.core.model;

public class Board {
    private final Tile[][] tiles = new Tile[Position.MAX][Position.MAX];

    public Board() {
        for (int c = 0; c < 8; c++) {
            for (int r = 0; r < 8; r++) {
                tiles[c][r] = new Tile(new Position(c, r));
            }
        }
    }

    public Tile tileBasedOnPosition(Position p) {
        if (!p.isOnBoard()) {
            throw new IllegalArgumentException("Outside of the board: " + p.toString());
        }
        return tiles[p.column()][p.row()];
    }

    public Piece getPiece(Position p) {
        return tiles[p.column()][p.row()].getPiece();
    }

    public boolean isEmpty(Position p) {
        return tiles[p.column()][p.row()].isEmpty();
    }

    public void place(Position pos, Piece piece) {
        if (!tileBasedOnPosition(pos).isBlackTile()) {
            throw new IllegalArgumentException("Light tile: " + pos.toString());
        }

        tileBasedOnPosition(pos).setPiece(piece);
    }

    public Piece remove(Position pos) {
        Piece oldPiece = tileBasedOnPosition(pos).getPiece();
        tileBasedOnPosition(pos).setPiece(null);
        return oldPiece;

    }

    public void movePiece(Position from, Position to) {
        Piece pieceToMove = getPiece(from);
        if (pieceToMove == null) {
            throw new IllegalArgumentException("No pieces to move on tile: " + from.toString());
        }
        if (!tileBasedOnPosition(to).isBlackTile()) {
            throw new IllegalArgumentException("Light tile: " + to.toString());
        }
        if (!isEmpty(to)) {
            throw new IllegalStateException("Target tile occupied: " + to.toString());
        }
        remove(from);
        place(to, pieceToMove);
    }

    public int countPieces(Color color) {
        int cnt = 0;
        for (int i = 0; i < Position.MAX; i++) {
            for (int j = 0; j < Position.MAX; j++) {
                if (!tiles[i][j].isEmpty() && tiles[i][j].getPiece().color() == color) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
