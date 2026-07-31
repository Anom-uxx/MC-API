package com.example.client;

import com.sun.net.httpserver.HttpExchange;

public class APIAuth {

    public static boolean check(HttpExchange exchange) {

        String key = exchange.getRequestHeaders()
                .getFirst("X-API-Key");

        Config config = Configgenerator.InitializeConfig();

        if (key == null) {
            return false;
        }

        return key.equals(config.API_Key);
    }
}