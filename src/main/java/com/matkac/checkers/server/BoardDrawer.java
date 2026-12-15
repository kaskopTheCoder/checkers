package com.matkac.checkers.server;


import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Piece;
import com.matkac.checkers.core.model.Position;

public class BoardDrawer {

    public static String drawBoard(Board board) {
        StringBuilder sb = new StringBuilder();

        appendColumnLabels(sb);

        for (int r = Position.MAX - 1; r >= 0; r--) {   // row 8 on top
            sb.append(r + 1).append(' ');
            for (int c = 0; c < Position.MAX; c++) {
                sb.append(renderTile(board, new Position(c, r))).append(' ');
            }
            sb.append(r + 1).append('\n');
        }

        appendColumnLabels(sb);
        return sb.toString();
    }

    private static void appendColumnLabels(StringBuilder sb) {
        sb.append("   ");
        for (int c = 0; c < Position.MAX; c++) {
            sb.append(' ').append((char) ('A' + c)).append("  ");
        }
        sb.append('\n');
    }

    private static String renderTile(Board board, Position p) {
        if (!p.isBlackTile()) {
            return "{ }";
        }
        Piece piece = board.getPiece(p);
        if (piece == null) {
            return "[ ]";
        }
        return piece.color() == Color.WHITE ? "[W]" : "[B]";
    }

}
