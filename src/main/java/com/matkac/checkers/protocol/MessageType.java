package com.matkac.checkers.protocol;
/**
 * Message types of the line protocol ("TYPE payload").
 * From client: JOIN, MOVE.
 * From server: START, ERROR, INFO, and MOVE (confirmation to both players).
 * STATE is reserved for sending the board.
 */
public enum MessageType {
    JOIN,
    START,
    MOVE,
    STATE,
    ERROR,
    INFO
}