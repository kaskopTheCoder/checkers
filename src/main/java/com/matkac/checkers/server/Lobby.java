package com.matkac.checkers.server;

/** Poczekalnia: łączy graczy w pary. Wzorzec Facade: serwer woła tylko join(), a parowanie jest schowane w środku. */
public class Lobby {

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