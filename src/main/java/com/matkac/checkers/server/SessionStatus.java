package com.matkac.checkers.server;

/** Wzorzec State (uproszczony): stan sesji decyduje, co wolno zrobić; enum zamiast osobnych klas. */
public enum SessionStatus {
    WAITING,   // jest jeden gracz, czekamy na drugiego
    PLAYING    // jest dwóch graczy, gra trwa
}