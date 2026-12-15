package com.matkac.checkers.server;

import com.matkac.checkers.core.model.Position;

public class MoveTextParser {

    /** Zamienia tekst "A3-B4" na ruch z dwiema pozycjami. */
    public static ParsedMove parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Brak ruchu");
        }

        String[] parts = text.strip().split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Ruch ma format A3-B4: " + text);
        }

        Position from = parsePosition(parts[0]);
        Position to = parsePosition(parts[1]);
        return new ParsedMove(from, to);
    }

    /** Zamienia tekst "A3" na pozycję (kolumna 0, rząd 2). */
    public static Position parsePosition(String text) {
        String field = text.strip().toUpperCase();
        if (field.length() != 2) {
            throw new IllegalArgumentException("Pole ma format A3: " + text);
        }

        int column = field.charAt(0) - 'A';
        int row = field.charAt(1) - '1';

        if (column < 0 || column >= Position.MAX || row < 0 || row >= Position.MAX) {
            throw new IllegalArgumentException("Pole poza planszą: " + text);
        }
        return new Position(column, row);
    }
}