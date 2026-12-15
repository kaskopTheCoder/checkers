package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.model.Piece;

import java.util.List;
import java.util.Optional;

public class ClassicRuleSet implements RuleSet{

    private final List<MoveRule> rules;

    public ClassicRuleSet() {
        this(List.of(new SimpleMoveRule(), new SimpleCaptureRule()));
    }

    public ClassicRuleSet(List<MoveRule> rulesList) {
        this.rules = rulesList;
    }

    @Override
    public ValidationResult validate(Board board, Color player, Move move) {

        if (!move.from().isOnBoard() || !move.to().isOnBoard()) {
            return ValidationResult.error("[RULES] This move contains field outside of the board");
        }
        if (!move.to().isBlackTile() || !move.from().isBlackTile()) {
            return ValidationResult.error("[RULES] This move contains field that is not black");
        }
        Piece piece = board.getPiece(move.from());

        if (piece == null) {
            //TODO: change MOVE from Rules to move class
            return ValidationResult.error("[MOVE] No piece on this field to move");
        }

        if (piece.color() != player) {
            return ValidationResult.error("[RULES] This is not your piece");
        }

        for (MoveRule rule : rules) {
            Optional<ValidationResult> result = rule.check(board, piece, move);

            if (result.isPresent()) {
                return result.get();
            }
        }

        return ValidationResult.error("[RULES] Illegal move");
    }
}
