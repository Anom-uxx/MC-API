package com.example.client;

import com.sun.net.httpserver.HttpExchange;
import net.fabricmc.api.ClientModInitializer;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

public class MCAPIClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		Events.register();

		Logger logger = Logger.getLogger(MCAPIClient.class.getName());

		Config config = Configgenerator.InitializeConfig();

		new Thread(() -> {

			try {

				if (!config.enabled) {
					return;
				}

				HttpServer server = HttpServer.create(
						new InetSocketAddress(config.port),
						0
				);


				// Status
				server.createContext("/", exchange -> {

					String response = """
                            {
                              "status": "online",
                              "name": "MCAPI"
                            }
                            """;

					sendJson(exchange, response);
				});


				// Player
				server.createContext("/player", exchange -> {

					if (!checkAPIKey(exchange, config)) {
						return;
					}

					var player = Informations.getPlayer();

					String response = """
                            {
                              "playername": "%s",
                              "uuid": "%s",
                              "health": %s,
                              "saturation": %s,
                              "food": %s,
                              "gamemode": "%s",

                              "position": {
                                "x": %s,
                                "y": %s,
                                "z": %s
                              },

                              "rotation": {
                                "yaw": %s,
                                "pitch": %s
                              },

                              "speed": %s,
                              "sprinting": %s,
                              "sneaking": %s,
                              "flying": %s,

                              "inventory": %s
                            }
                            """.formatted(

							Informations.Playername(player),
							Informations.getUUID(player),

							Informations.getPlayerHealth(player),
							Informations.getSaturation(player),
							Informations.getFood(player),

							Informations.getGamemode(player),

							Informations.getPosX(player),
							Informations.getPosY(player),
							Informations.getPosZ(player),

							Informations.getYaw(player),
							Informations.getPitch(player),

							Informations.getSpeed(player),

							Informations.isSprinting(player),
							Informations.isSneaking(player),
							Informations.isFlying(player),

							Informations.getInventory(player)
					);

					sendJson(exchange, response);
				});



				// World
				server.createContext("/world", exchange -> {

					if (!checkAPIKey(exchange, config)) {
						return;
					}

					var player = Informations.getPlayer();

					String response = """
                            {
                              "dimension": "%s",
                              "difficulty": "%s",

                              "server": {
                                "ip": "%s",
                                "ping": %s,
                                "online_players": %s
                              },

                              "position": {
                                "x": %s,
                                "y": %s,
                                "z": %s,

                                "chunk": {
                                  "x": %s,
                                  "z": %s
                                }
                              },

                              "world": {
                                "time": %s,
                                "biome": "%s",
                                "block_light": %s,
                                "sky_light": %s
                              }
                            }
                            """.formatted(

							Informations.getDimension(player),
							Informations.getDifficulty(),

							Informations.getServerIP(),
							Informations.getPing(player),
							Informations.getOnlinePlayers(),

							Informations.getPosX(player),
							Informations.getPosY(player),
							Informations.getPosZ(player),

							Informations.getChunkX(player),
							Informations.getChunkZ(player),

							Informations.getWorldTime(player),
							Informations.getBiome(player),

							Informations.getBlockLight(player),
							Informations.getSkyLight(player)
					);


					sendJson(exchange, response);
				});



				// Client
				server.createContext("/client", exchange -> {

					if (!checkAPIKey(exchange, config)) {
						return;
					}


					String response = """
                            {
                              "fps": %s,
                              "client_tps": %s,
                              "mods": %s
                            }
                            """.formatted(

							Informations.getFPS(),
							Informations.getTPS(),
							Informations.getMods()
					);


					sendJson(exchange, response);
				});



				server.start();

				logger.info(
						"MCAPI Server gestartet auf Port "
								+ config.port
				);


			} catch (IOException e) {
				e.printStackTrace();
			}


		}, "MCAPI-Server").start();
	}



	private static boolean checkAPIKey(
			HttpExchange exchange,
			Config config
	) throws IOException {


		String key = exchange.getRequestHeaders()
				.getFirst("X-API-Key");


		if (key == null || !key.equals(config.API_Key)) {

			unauthorized(exchange);

			return false;
		}


		return true;
	}



	private static void unauthorized(
			HttpExchange exchange
	) throws IOException {


		String response = """
                {
                  "error": "Unauthorized",
                  "message": "Invalid API Key"
                }
                """;


		byte[] bytes = response.getBytes(StandardCharsets.UTF_8);


		exchange.getResponseHeaders()
				.set(
						"Content-Type",
						"application/json; charset=UTF-8"
				);


		exchange.sendResponseHeaders(
				401,
				bytes.length
		);


		exchange.getResponseBody()
				.write(bytes);


		exchange.close();
	}



	private static void sendJson(
			HttpExchange exchange,
			String response
	) throws IOException {


		byte[] bytes = response.getBytes(StandardCharsets.UTF_8);


		exchange.getResponseHeaders()
				.set(
						"Content-Type",
						"application/json; charset=UTF-8"
				);


		exchange.sendResponseHeaders(
				200,
				bytes.length
		);


		exchange.getResponseBody()
				.write(bytes);


		exchange.close();
	}
}