package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.model.Piece;

public interface RuleSet {
    ValidationResult validate (Board board, Color player, Move move);
}
