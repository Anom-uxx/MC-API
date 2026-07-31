package com.example.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Events {

    public static void register() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Informations.updateTPS();
        });

    }
}