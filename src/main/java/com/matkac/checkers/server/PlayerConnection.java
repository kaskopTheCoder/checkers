package com.matkac.checkers.server;

import com.matkac.checkers.protocol.Message;

/** Wzorzec Adapter: wspólne "gniazdko" do wysyłania wiadomości, niezależnie od tego, co jest pod spodem (sieć, atrapa, bot). */
public interface PlayerConnection {

    void send(Message message);
}