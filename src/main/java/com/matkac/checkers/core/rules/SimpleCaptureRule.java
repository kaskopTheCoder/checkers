package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.model.Piece;
import com.matkac.checkers.core.model.Position;

import java.util.Optional;

public class SimpleCaptureRule implements MoveRule{

    @Override
    public Optional<ValidationResult> check(Board board, Piece piece, Move move) {
        int dc = move.deltaColumn();
        int dr = move.deltaRow();

        if (Math.abs(dc) != 2 || Math.abs(dr) != 2) {
            return Optional.empty();
        }

        Position between = move.from().add(dc / 2, dr / 2);
        Piece jumped = board.getPiece(between);

        if (jumped == null) {
            return Optional.of(ValidationResult.error("[RULES] Common pieces can only move one field"));
        }
        if (jumped.color() == piece.color()) {
            return Optional.of(ValidationResult.error("[RULES] Cannot jump over your own piece"));
        }
        if (!board.isEmpty(move.to())) {
            return Optional.of(ValidationResult.error("[RULES] Landing field is occupied"));
        }
        return Optional.of(ValidationResult.successWithCapture(between));
    }
}
