package com.matkac.checkers.core.rules;

import com.matkac.checkers.core.model.Position;

public record ValidationResult(boolean valid, String reason, Position capturedAt) {

    public static ValidationResult success() {
        return new ValidationResult(true, null, null);
    }

    public static ValidationResult successWithCapture(Position capturePos) {
        return new ValidationResult(true, null, capturePos);
    }

    public static ValidationResult error(String reasonMess) {
        return new ValidationResult(false, reasonMess, null);
    }

    public boolean isCapture() {
        return (capturedAt != null);
    }
}
