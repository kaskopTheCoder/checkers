package com.matkac.checkers.core.rules;

import java.util.Optional;
import com.matkac.checkers.core.model.Piece;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.model.Board;

public interface MoveRule {

    Optional<ValidationResult> check(Board board, Piece piece, Move move);
}
