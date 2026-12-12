package com.matkac.checkers.core.model;

public record Piece(Color color, PieceType pt) {

    public static Piece common(Color c) {
        return new Piece(c, PieceType.COMMON);
    }

    public int movingDirection() {
        return color.frontDirection();
    }

}
