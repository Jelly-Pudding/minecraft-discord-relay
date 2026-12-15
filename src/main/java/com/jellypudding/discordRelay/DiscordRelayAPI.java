package com.jellypudding.discordRelay;

import org.bukkit.Bukkit;
import java.awt.Color;
import java.util.function.Consumer;
import java.util.logging.Level;

public class DiscordRelayAPI {

    private static DiscordRelay pluginInstance = null;

    static void initialize(DiscordRelay plugin) {
        pluginInstance = plugin;
    }

    static void shutdown() {
        pluginInstance = null;
    }

    public static void sendPlayerJoin(String playerName) {
        relay("sendPlayerJoin for " + playerName, plugin -> plugin.relayPlayerJoin(playerName));
    }

    public static void sendPlayerLeave(String playerName) {
        relay("sendPlayerLeave for " + playerName, plugin -> plugin.relayPlayerLeave(playerName));
    }

    public static void sendPlayerEvent(String playerName, String action, Color colour) {
        relay("sendPlayerEvent for " + playerName, plugin -> plugin.sendPlayerEventToDiscord(playerName, action, colour));
    }

    public static void sendPlayerMessage(String playerName, String message) {
        relay("sendPlayerMessage for " + playerName, plugin -> plugin.relayPlayerMessage(playerName, message));
    }

    public static void sendPlayerDeath(String playerName, String deathMessage) {
        relay("sendPlayerDeath for " + playerName, plugin -> plugin.relayPlayerDeath(playerName, deathMessage));
    }

    public static void sendCustomMessage(String message) {
        relay("sendCustomMessage: " + message, plugin -> plugin.relayCustomMessage(message));
    }

    public static void sendFormattedMessage(String title, String description, Color colour) {
        relay("sendFormattedMessage: " + title, plugin -> plugin.relayFormattedMessage(title, description, colour));
    }

    // Trouble on the Discord side stays here. Thrown at a plugin that only asked for a message
    // it would cut that plugin's own work short.
    private static void relay(String call, Consumer<DiscordRelay> send) {
        DiscordRelay plugin = pluginInstance;
        if (plugin == null || !plugin.isPluginConfigured()) {
            logWarning("DiscordRelayAPI called while plugin not ready (" + call + ")");
            return;
        }
        try {
            send.accept(plugin);
        } catch (RuntimeException e) {
            plugin.getLogger().warning("Could not relay to Discord (" + call + "): " + e);
        }
    }

    private static void logWarning(String message) {
        if (pluginInstance != null) {
            pluginInstance.getLogger().warning(message);
        } else {
            Bukkit.getLogger().log(Level.WARNING, "[DiscordRelayAPI] " + message);
        }
    }

    public static boolean isReady() {
        return pluginInstance != null && pluginInstance.isPluginConfigured();
    }
}
