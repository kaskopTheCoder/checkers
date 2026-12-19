package com.matkac.checkers.server;

/**
 * Pattern: State (simplified). Moves are accepted only while PLAYING.
 * WAITING = one player, PLAYING = two players.
 * Why an enum: two states, no state-specific behavior.
 */
public enum SessionStatus {
    WAITING,
    PLAYING
}