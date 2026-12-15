package com.matkac.checkers.core.game;

import com.matkac.checkers.core.model.Board;
import com.matkac.checkers.core.model.BoardFactory;
import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.core.rules.ClassicRuleSet;
import com.matkac.checkers.core.rules.RuleSet;
import com.matkac.checkers.core.rules.ValidationResult;

public class Game {
    public final Board board;
    public final RuleSet ruleSet;

    private Color currentColor = Color.WHITE;
    private GameStatus status = GameStatus.IN_PROGRESS;

    public Game() {
        this.board = BoardFactory.createBoard();
        this.ruleSet = new ClassicRuleSet();
    }

    public Game(Board board, RuleSet rules) {
        this.board = board;
        this.ruleSet = rules;
    }

    public MoveResult makeMove(Color player, Move move) {
        if (status != GameStatus.IN_PROGRESS) {
            return MoveResult.error("[GAME] This game is over");
        }

        if (player != currentColor) {
            return MoveResult.error("[GAME] This is not your move");
        }

        ValidationResult validation = ruleSet.validate(board, player, move);

        if (!validation.valid()) {
            return MoveResult.error(validation.reason());
        }
        if (validation.isCapture()) {
            board.remove(validation.capturedAt());
        }

        board.movePiece(move.from(), move.to());
        currentColor = currentColor.oppositeColor();

        MoveResult mResult = MoveResult.success(validation.capturedAt());

        return mResult;
    }

    public Color getCurrentColor() {
        return currentColor;
    }

    public GameStatus getGameStatus () {
        return status;
    }

    public Board getBoard() {
        return board;
    }
}
