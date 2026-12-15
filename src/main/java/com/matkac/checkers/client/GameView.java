package com.matkac.checkers.client;

public interface GameView {

    void showMessage(String text);

    /** Czeka, aż użytkownik wpisze linię. Zwraca null, gdy wejście się skończy. */
    String readInput();
}