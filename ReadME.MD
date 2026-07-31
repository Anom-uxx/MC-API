# MCAPI - Minecraft Client API

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.x-green)
![Fabric](https://img.shields.io/badge/Loader-Fabric-blue)
![Java](https://img.shields.io/badge/Java-21-orange)

## About

**MCAPI** is a Fabric client-side Minecraft mod that provides a local HTTP API for external applications.

The API allows programs, bots, dashboards, websites, or scripts to receive live information from your Minecraft client.

Examples of possible uses:

- Discord bots showing your Minecraft status
- Custom Minecraft dashboards
- Stream overlays
- External automation tools
- Personal monitoring applications

MCAPI does not modify gameplay. It only provides information.

---

# Features

## Player Information

Endpoint:

```
GET /player
```

Provides:

- Player name
- UUID
- Health
- Food level
- Saturation
- Gamemode
- Position
- Rotation
- Movement speed
- Sprinting state
- Sneaking state
- Flying state
- Inventory
- Armor

Example:

```json
{
  "playername": "Steve",
  "health": 20,
  "position": {
    "x": 100,
    "y": 64,
    "z": -20
  },
  "sprinting": true
}
```

---

# World Information

Endpoint:

```
GET /world
```

Provides:

- Dimension
- Difficulty
- Server IP
- Ping
- Online player count
- Player position
- Chunk position
- World time
- Biome
- Block light
- Sky light

Example:

```json
{
  "dimension": "minecraft:overworld",
  "difficulty": "normal",
  "server": {
    "ip": "example.com",
    "ping": 25
  }
}
```

---

# Client Information

Endpoint:

```
GET /client
```

Provides:

- FPS
- Client TPS estimate
- Installed Fabric mods

Example:

```json
{
  "fps": 144,
  "client_tps": 20.0,
  "mods": [
    "sodium",
    "iris"
  ]
}
```

---

# API Authentication

MCAPI supports API-Key authentication.

Protected endpoints require:

```
X-API-Key: YOUR_API_KEY
```

Example:

```
GET http://localhost:8080/player

Headers:

X-API-Key: my-secret-key
```

Without a valid key:

```json
{
  "error": "Unauthorized",
  "message": "Invalid API Key"
}
```

---

# Configuration

Example configuration:

```json
{
  "enabled": true,
  "port": 8080,
  "apiKey": "my-secret-key"
}
```

## Options

| Option | Description |
|---|---|
| enabled | Enables or disables the API |
| port | HTTP server port |
| apiKey | Authentication key |

---

# Installation

## Requirements

- Minecraft 1.21.x
- Fabric Loader
- Fabric API
- Java 21

## Steps

1. Install Fabric Loader
2. Install Fabric API
3. Put the MCAPI `.jar` file into your:

```
.minecraft/mods
```

4. Start Minecraft