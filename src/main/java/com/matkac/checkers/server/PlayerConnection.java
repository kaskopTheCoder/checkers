package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;

/**
 * Pattern: Adapter (target interface).
 * One way to send a message to a player (socket, test fake, future bot).
 * Why: GameSession can be tested without a network.
 */
public interface PlayerConnection {

    void send(Message message);
}