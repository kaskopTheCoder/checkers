package com.matkac.checkers.core.model;

//Playing board is made out of tiles
public class Tile {
    private final Position position;
    private Piece piece;

    public Tile(Position p) {
        this.position = p;
    }

    public Position getPosition() {
        return this.position;
    }

    //Checking if move is possible
    public boolean isBlackTile() {
        return this.position.isBlackTile();
    }


    public boolean isEmpty() {
        return this.piece == null;
    }

    public Piece getPiece() {
        return this.piece;
    }

    public void setPiece(Piece p) {
        this.piece = p;
    }


}
