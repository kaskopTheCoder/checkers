package com.matkac.checkers.server;

import com.matkac.checkers.core.game.Game;
import com.matkac.checkers.core.game.MoveResult;
import com.matkac.checkers.core.model.Color;
import com.matkac.checkers.core.model.Move;
import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageType;

/**
 * One game of two players. First player is white, second is black.
 * Patterns:
 * - Facade: ClientHandler talks only to this class, it talks to Game.
 * - State: the status field decides if moves are accepted.
 * - Observer (simplified): an accepted move goes to both players.
 *   Two fixed receivers, so no subscribe/unsubscribe is needed.
 * The server is the authority: Game validates every move.
 * Methods are synchronized, because players run in different threads.
 */
public class GameSession {
    private PlayerConnection white;
    private PlayerConnection black;
    private SessionStatus status = SessionStatus.WAITING;
    private final Game game = new Game();

    public SessionStatus getStatus() { return status; }
    public boolean isFull() { return white != null && black != null; }

    public synchronized void addPlayer(PlayerConnection player) {
        if (white == null) { white = player; white.send(new Message(MessageType.INFO, "Czekaj na drugiego gracza")); }
        else if (black == null) { black = player; start(); }
        else { player.send(new Message(MessageType.ERROR, "Gra jest już pełna")); }
    }

    private void start() {
        status = SessionStatus.PLAYING;
        Message boardStateMessage = new Message(MessageType.STATE, BoardDrawer.drawBoard(game.getBoard()));
        white.send(new Message(MessageType.START, "WHITE"));
        black.send(new Message(MessageType.START, "BLACK"));

        white.send(boardStateMessage);
        black.send(boardStateMessage);
    }

    public synchronized void handleMove(PlayerConnection player, String moveText) {
        if (status != SessionStatus.PLAYING) { player.send(new Message(MessageType.ERROR, "Gra jeszcze się nie zaczęła")); return; }
        Move move;
        try {
            move = Move.parse(moveText);

        } catch (IllegalArgumentException e) {
            player.send(new Message(MessageType.ERROR, e.getMessage()));
            return;
        }
        MoveResult result = game.makeMove(colorOf(player), move);

        if (!result.success()) {
            player.send(new Message(MessageType.ERROR, result.message()));
            return;
        }
        Message moveMessage = new Message(MessageType.MOVE, moveText.strip().toUpperCase());
        white.send(moveMessage);
        black.send(moveMessage);

        Message boardStateMessage = new Message(MessageType.STATE, BoardDrawer.drawBoard(game.getBoard()));

        white.send(boardStateMessage);
        black.send(boardStateMessage);
    }

    private Color colorOf(PlayerConnection player) {
        if (player == white) { return Color.WHITE; }
        return Color.BLACK;
    }
}