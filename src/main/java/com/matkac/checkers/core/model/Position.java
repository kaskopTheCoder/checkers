package com.matkac.checkers.core.model;

public record Position(int column, int row) {

    public static final int MAX = 8;

    //parsing text input into Position class instance of int
    public static Position parse(String posInTxt) {
        if (posInTxt == null || posInTxt.length() != 2) {
            throw new IllegalArgumentException("[POSITION] Wrong format of position typed: " + posInTxt);
        }

        char c = Character.toUpperCase(posInTxt.charAt(0));
        char r = Character.toUpperCase(posInTxt.charAt(1));

        if (c < 'A' || c > 'H' || r < '1' || r > '8') {
            throw new IllegalArgumentException("[POSITION] Wrong position typed: " + posInTxt);
        }

        return new Position(c - 'A', r - '1');
    }

    public boolean isOnBoard() {
        return column >= 0 && column < 8 && row >= 0 && row < 8;
    }

    public boolean isBlackTile() {
        return (column + row) % 2 == 0;
    }

    public Position add(int dc, int dr) {
        return new Position(this.column + dc, this.row + dr );
    }

    @Override
    public String toString(){
        char c = (char) ('A' + column);
        char r = (char) ('1' + row);

        return "" + c + r;

    }

}
