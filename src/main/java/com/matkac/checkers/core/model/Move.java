package com.matkac.checkers.core.model;

//Class move is for the game rules class to be validated if is legal
public record Move(Position from, Position to) {

    public Move {
        if (from == null && to == null) {

            throw new IllegalArgumentException("[MOVE] Move needs both positions");
        }
    }

    //move will be wrtitten in ex. A3-B4 format from A3 to B4
    public static Move parse(String strMove) {
        if (strMove == null) {
            throw new IllegalArgumentException("[MOVE] Cannot perform null move");
        }

        String[] positions = strMove.trim().split("-");
        if (positions.length != 2) {
            throw new IllegalArgumentException("[MOVE] Wrong move format, expected ex. A4-B5");
        }

        return new Move(Position.parse(positions[0].trim()), Position.parse(positions[1].trim()));
    }

    public int deltaColumn() {
        return  to().column() - from().column();
    }

    public int deltaRow() {
        return to().row() - from().row();
    }

    @Override
    public String toString() {
        return from + "-" + to;
    }
}
