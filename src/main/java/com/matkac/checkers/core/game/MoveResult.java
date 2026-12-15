package com.matkac.checkers.core.game;

import com.matkac.checkers.core.model.Position;

public record MoveResult(boolean success, String message, Position capturedAt) {

    public static MoveResult success(Position capturedAt) {
        return new MoveResult(true, null, capturedAt);
    }

    public static MoveResult error(String reason) {
        return new MoveResult(false, reason, null);
    }

    public boolean isCapture() {
        return capturedAt != null;
    }
}
