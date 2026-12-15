package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.model.Piece;

import java.util.Optional;

public class SimpleMoveRule implements MoveRule{

    @Override
    public Optional<ValidationResult> check(Board board, Piece piece, Move move) {
        int dc = move.deltaColumn();
        int dr = move.deltaRow();

        if (Math.abs(dc) != 1 || Math.abs(dr) != 1) {
            return Optional.empty();
        }
        if (dr != piece.movingDirection()) {
            return Optional.of(ValidationResult.error("[RULES] Common piece can not move backwards"));
        }
        if (!board.isEmpty(move.to())) {
            return Optional.of(ValidationResult.error("[RULES] Cannot move to occupied field"));
        }
        return Optional.of(ValidationResult.success());


    }

}
