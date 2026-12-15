package com.matkac.checkers.server;

import com.matkac.checkers.core.game.Game;
import com.matkac.checkers.core.game.MoveResult;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageType;

/**
 * Jedna gra dwóch graczy.
 * Wzorce: State (pole status), Observer w prostej wersji (ruch idzie do obu graczy),
 * Facade (ClientHandler rozmawia tylko z tą klasą).
 */
public class GameSession {

    private PlayerConnection white;
    private PlayerConnection black;
    private PlayerConnection current; // czyja jest kolej
    private SessionStatus status = SessionStatus.WAITING;
    private Game game;

    public SessionStatus getStatus() {
        return status;
    }

    public boolean isFull() {
        return white != null && black != null;
    }

    public synchronized void addPlayer(PlayerConnection player) {
        if (white == null) {
            white = player;
            white.send(new Message(MessageType.INFO, "Czekaj na drugiego gracza"));
        } else if (black == null) {
            black = player;
            start();
        } else {
            player.send(new Message(MessageType.ERROR, "Gra jest już pełna"));
        }
    }

    private void start() {
        status = SessionStatus.PLAYING;
        current = white; // białe zaczynają
        white.send(new Message(MessageType.START, "WHITE"));
        black.send(new Message(MessageType.START, "BLACK"));
    }

    public synchronized void handleMove(PlayerConnection player, String moveText) {
        if (status != SessionStatus.PLAYING) {
            player.send(new Message(MessageType.ERROR, "Gra jeszcze się nie zaczęła"));
            return;
        }
        if (player != current) {
            player.send(new Message(MessageType.ERROR, "To nie Twoja kolej")); //TODO: Do wyjebania
            return;
        }
        try {
            Move inGameMove = Move.parse(moveText); // Sprawdz tutaj cos takiego myslkalem ze najpierw parsujemy ten move
            MoveResult result = game.makeMove(//TODO: Dodaj inGameMove i jak wyciagnac kolor)

                    //TODO: Dodaj walidacje ze jak jest success w make move to w takim razie jest dalej gra jak error to ma powtórzyc
                    if(result.success()) {
                        //NIechdalej idzie gra
            }else {
                        //ma ponowic ruch
            }
        } catch (IllegalArgumentException e) {
            player.send(new Message(MessageType.ERROR, e.getMessage()));
            return;
        }

        // wzorzec Observer: wysyłamy ruch do obu graczy
        Message move = new Message(MessageType.MOVE, moveText.strip().toUpperCase());
        white.send(move);
        black.send(move);

        if (current == white) {
            current = black;
        } else {
            current = white;
        }
    }
}