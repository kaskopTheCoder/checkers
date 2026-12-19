package com.matkac.checkers.client.view;

/**
 * Client side of the board display: turns the STATE text back into a readable board.
 * It only replaces '|' with new lines. The client knows nothing about the rules.
 * It is the counterpart of BoardDrawer on the server.
 */
public class BoardRenderer {

    public static String renderBoard(String rawMessage) {
        return rawMessage.replace("|", "\n");
    }
}
