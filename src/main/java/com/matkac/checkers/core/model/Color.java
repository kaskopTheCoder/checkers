package com.matkac.checkers.core.model;

public enum Color {
    BLACK,
    WHITE;


    public Color oppositeColor(){
        return this == WHITE ? BLACK : WHITE;
    }

    //White start on bottom
    public int frontDirection() {
        return this == WHITE ? 1 : -1;
    }
}
