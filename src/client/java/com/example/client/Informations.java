package com.example.client;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.ffm.mapping.Mapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.List;

import java.util.UUID;

public class Informations {

    public static @Nullable LocalPlayer getPlayer() {
        return Minecraft.getInstance().player;
    }

    public static double getPlayerHealth(LocalPlayer player) {
        if (player == null) return -1;

        return player.getHealth();
    }

    public static @Nullable GameType getGamemode(LocalPlayer player) {
        if (Minecraft.getInstance().gameMode == null) return null;

        return Minecraft.getInstance()
                .gameMode
                .getPlayerMode();
    }

    public static Vec3 getPos(LocalPlayer player) {
        return player.position();
    }

    public static double getPosX(LocalPlayer player) {
        return getPos(player).x;
    }

    public static double getPosY(LocalPlayer player) {
        return getPos(player).y;
    }

    public static double getPosZ(LocalPlayer player) {
        return getPos(player).z;
    }

    public static float getYaw(LocalPlayer player) {
        return player.getYRot();
    }

    public static float getPitch(LocalPlayer player) {
        return player.getXRot();
    }

    public static double getSaturation(LocalPlayer player) {
        return player.getFoodData().getSaturationLevel();
    }

    public static int getFood(LocalPlayer player) {
        return player.getFoodData().getFoodLevel();
    }

    public static UUID getUUID(LocalPlayer player) {
        return player.getUUID();
    }

    public static String Playername(LocalPlayer player) {
        return player.getName().getString();
    }

    public static double getXPlevel(LocalPlayer player) {
        return player.experienceLevel;
    }

    public static double getSpeed(LocalPlayer player) {
        return player.getDeltaMovement()
                .horizontalDistance() * 20;
    }

    public static Vec3 getVelocity(LocalPlayer player) {
        return player.getDeltaMovement();
    }

    public static boolean isSprinting(LocalPlayer player) {
        return player.isSprinting();
    }

    public static boolean isSneaking(LocalPlayer player) {
        return player.isShiftKeyDown();
    }

    public static boolean isFlying(LocalPlayer player) {
        return player.getAbilities().flying;
    }

    public static int getSelectedSlot(LocalPlayer player) {
        return player.getInventory().getSelectedSlot();
    }

    public static String getHeldItem(LocalPlayer player) {
        return player.getMainHandItem()
                .getHoverName()
                .getString();
    }

    public static String getDifficulty() {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) {
            return "unknown";
        }

        return minecraft.level
                .getDifficulty()
                .name()
                .toLowerCase();
    }

    public static String getDimension(LocalPlayer player) {
        if (player == null) return "unknown";

        return player.level()
                .dimension()
                .identifier()
                .toString();
    }

    public static String getServerIP() {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.getCurrentServer() != null) {
            return minecraft.getCurrentServer().ip;
        }

        return "Singleplayer";
    }

    public static int getPing(LocalPlayer player) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.getConnection() == null || player == null) {
            return -1;
        }

        var info = minecraft.getConnection()
                .getPlayerInfo(player.getUUID());

        if (info == null) {
            return -1;
        }

        return info.getLatency();
    }


    private static long lastTickTime = 0;
    private static double tps = 20.0;


    public static void updateTPS() {
        long now = System.nanoTime();

        if (lastTickTime != 0) {
            long diff = now - lastTickTime;

            double tickTimeMs = diff / 1_000_000.0;

            if (tickTimeMs > 0) {
                tps = Math.min(20.0, 1000.0 / tickTimeMs);
            }
        }

        lastTickTime = now;
    }


    public static double getTPS() {
        return tps;
    }
    public static int getFPS(){
        return Minecraft.getInstance().getFps();
    }
    public static String getInventory(LocalPlayer player) {
        if (player == null) {
            return "{}";
        }

        return """
            {
              "head": "%s",
              "chest": "%s",
              "leggings": "%s",
              "boots": "%s",
              "mainhand": "%s",
              "offhand": "%s"
            }
            """.formatted(
                player.getItemBySlot(EquipmentSlot.HEAD).getHoverName().getString(),
                player.getItemBySlot(EquipmentSlot.CHEST).getHoverName().getString(),
                player.getItemBySlot(EquipmentSlot.LEGS).getHoverName().getString(),
                player.getItemBySlot(EquipmentSlot.FEET).getHoverName().getString(),
                player.getMainHandItem().getHoverName().getString(),
                player.getOffhandItem().getHoverName().getString()
        );
    }
    public static int getChunkX(LocalPlayer player) {
        if (player == null) return -1;

        return player.chunkPosition().x();
    }

    public static int getChunkZ(LocalPlayer player) {
        if (player == null) return -1;

        return player.chunkPosition().z();
    }


    public static String getBiome(LocalPlayer player) {
        if (player == null) return "unknown";

        return player.level()
                .getBiome(player.blockPosition())
                .unwrapKey()
                .map(key -> key.identifier().toString())
                .orElse("unknown");
    }


    // Licht
    public static int getBlockLight(LocalPlayer player) {
        if (player == null) return -1;

        return player.level()
                .getBrightness(
                        LightLayer.BLOCK,
                        player.blockPosition()
                );
    }

    public static int getSkyLight(LocalPlayer player) {
        if (player == null) return -1;

        return player.level()
                .getBrightness(
                        LightLayer.SKY,
                        player.blockPosition()
                );
    }


    // Weltzeit
    public static long getWorldTime(LocalPlayer player) {
        if (player == null) return -1;

        return player.level().getGameTime();
    }


    // Effekte
    public static String getEffects(LocalPlayer player) {
        if (player == null) return "[]";

        StringBuilder json = new StringBuilder("[");

        for (MobEffectInstance effect : player.getActiveEffects()) {

            json.append("""
                {
                  "name":"%s",
                  "level":%s,
                  "duration":%s
                },
                """.formatted(
                    effect.getEffect()
                            .getRegisteredName(),
                    effect.getAmplifier() + 1,
                    effect.getDuration()
            ));
        }

        if (json.length() > 1) {
            json.deleteCharAt(json.length() - 1);
        }

        return json.append("]").toString();
    }


    // Block anschauen
    public static String getLookingAtBlock() {

        Minecraft mc = Minecraft.getInstance();

        if (mc.hitResult instanceof BlockHitResult hit) {

            return mc.level
                    .getBlockState(hit.getBlockPos())
                    .getBlock()
                    .getName()
                    .getString();
        }

        return "none";
    }


    // Mainhand Haltbarkeit
    public static int getHeldItemDamage(LocalPlayer player) {
        if (player == null) return -1;

        return player.getMainHandItem()
                .getDamageValue();
    }


    public static int getHeldItemMaxDamage(LocalPlayer player) {
        if (player == null) return -1;

        return player.getMainHandItem()
                .getMaxDamage();
    }


    // Spieleranzahl
    public static int getOnlinePlayers() {

        Minecraft mc = Minecraft.getInstance();

        if (mc.getConnection() == null) {
            return -1;
        }

        return mc.getConnection()
                .getOnlinePlayers()
                .size();
    }


    // Mods
    public static String getMods() {

        return FabricLoader.getInstance()
                .getAllMods()
                .stream()
                .map(mod -> mod.getMetadata().getId())
                .toList()
                .toString();
    }

    }

