package com.matkac.checkers.client;
/**
 * Pattern: MVC/MVP (View).
 * Why: the controller knows only this interface,
 * so the console can be replaced by a GUI.
 * readInput() returns null when the input ends.
 */
public interface GameView {

    void showMessage(String text);

    String readInput();
}