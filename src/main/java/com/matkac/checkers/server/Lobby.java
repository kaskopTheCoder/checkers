package com.matkac.checkers.server;

/**
 * Pattern: Facade.
 * The server calls only join(); pairing players is hidden inside.
 * join() is synchronized, because many client threads call it at once.
 */public class Lobby {

    private GameSession waitingSession;

    // synchronized: wielu klientów (wątków) może wołać join() naraz
    public synchronized GameSession join(PlayerConnection player) {
        if (waitingSession == null || waitingSession.isFull()) {
            waitingSession = new GameSession();
        }
        waitingSession.addPlayer(player);
        return waitingSession;
    }
}