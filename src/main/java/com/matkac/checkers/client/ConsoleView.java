package com.matkac.checkers.client;

import java.util.Scanner;
/**
 * Console implementation of GameView (MVC/MVP, View).
 */
public class ConsoleView implements GameView {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMessage(String text) {
        System.out.println(text);
    }

    @Override
    public String readInput() {
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return null;
    }
}