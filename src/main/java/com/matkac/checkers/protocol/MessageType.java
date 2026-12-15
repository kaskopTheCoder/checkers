package com.matkac.checkers.protocol;

public enum MessageType {
    JOIN,   // klient chce dołączyć do gry
    START,  // serwer: start gry
    MOVE,   // klient wysyła ruch
    STATE,  // serwer wysyła stan planszy
    ERROR,  // serwer wysyła komunikat o błędzie
    INFO    // zwykła informacja
}