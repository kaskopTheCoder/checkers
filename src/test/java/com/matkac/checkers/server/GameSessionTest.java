package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;
import com.matkac.checkers.protocol.MessageType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests GameSession without a network.
 * FakeConnection (Adapter) stores messages in a list.
 * Covers: start, turns, bad format, wrong turn (error only for the sender).
 */
class GameSessionTest {

    private static class FakeConnection implements PlayerConnection {
        final List<Message> received = new ArrayList<>();

        @Override
        public void send(Message message) {
            received.add(message);
        }

        Message last() {
            return received.get(received.size() - 1);
        }
        // last message of the given type (STATE can come after MOVE)
        Message lastOfType(MessageType type) {
            for (int i = received.size() - 1; i >= 0; i--) {
                if (received.get(i).type() == type) {
                    return received.get(i);
                }
            }
            return null;
        }
    }

    private GameSession startedSession(FakeConnection white, FakeConnection black) {
        GameSession session = new GameSession();
        session.addPlayer(white);
        session.addPlayer(black);
        return session;
    }

    @Test
    void oneOrTwoPlayers_statusChanges() {
        GameSession session = new GameSession();
        assertEquals(SessionStatus.WAITING, session.getStatus());

        session.addPlayer(new FakeConnection());
        assertEquals(SessionStatus.WAITING, session.getStatus());

        session.addPlayer(new FakeConnection());
        assertEquals(SessionStatus.PLAYING, session.getStatus());
        assertTrue(session.isFull());
    }

    @Test
    void bothPlayersGetStartWithTheirColor() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        startedSession(white, black);

        assertEquals(new Message(MessageType.START, "WHITE"), white.lastOfType(MessageType.START));
        assertEquals(new Message(MessageType.START, "BLACK"), black.lastOfType(MessageType.START));
    }

    @Test
    void whiteMove_bothReceiveIt() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        GameSession session = startedSession(white, black);

        session.handleMove(white, "a3-b4");

        assertEquals(new Message(MessageType.MOVE, "A3-B4"), white.lastOfType(MessageType.MOVE));
        assertEquals(new Message(MessageType.MOVE, "A3-B4"), black.lastOfType(MessageType.MOVE));
    }
    @Test
    void acceptedMove_bothReceiveBoard() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        GameSession session = startedSession(white, black);

        session.handleMove(white, "A3-B4");

        assertEquals(MessageType.STATE, white.last().type());
        assertEquals(MessageType.STATE, black.last().type());
    }

    @Test
    void wrongTurn_errorOnlyForSender() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        GameSession session = startedSession(white, black);
        int whiteCount = white.received.size();

        session.handleMove(black, "B6-A5");

        assertEquals(MessageType.ERROR, black.last().type());
        assertEquals(whiteCount, white.received.size());
    }

    @Test
    void turnsAlternate() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        GameSession session = startedSession(white, black);

        session.handleMove(white, "A3-B4");
        session.handleMove(black, "B6-A5");
        assertEquals(new Message(MessageType.MOVE, "B6-A5"), white.lastOfType(MessageType.MOVE));
        session.handleMove(black, "A5-B4");
        assertEquals(MessageType.ERROR, black.last().type());
    }

    @Test
    void badMoveFormat_errorToSender() {
        FakeConnection white = new FakeConnection();
        FakeConnection black = new FakeConnection();
        GameSession session = startedSession(white, black);

        session.handleMove(white, "banan");

        assertEquals(MessageType.ERROR, white.last().type());
    }

    @Test
    void moveBeforeStart_error() {
        FakeConnection white = new FakeConnection();
        GameSession session = new GameSession();
        session.addPlayer(white);

        session.handleMove(white, "A3-B4");

        assertEquals(MessageType.ERROR, white.last().type());
    }
}