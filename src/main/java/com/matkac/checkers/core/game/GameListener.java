package com.matkac.checkers.core.game;

import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Move;

public interface GameListener {
    public void onMoveApplied(Color player, Move move, MoveResult moveResult);
}
