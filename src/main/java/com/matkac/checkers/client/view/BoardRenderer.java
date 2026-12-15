package com.matkac.checkers.client.view;

public class BoardRenderer {

    public static String renderBoard(String rawMessage) {
        return rawMessage.replace("|", "\n");
    }
}
