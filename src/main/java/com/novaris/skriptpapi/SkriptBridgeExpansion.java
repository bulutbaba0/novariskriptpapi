package com.novaris.skriptpapi;

import ch.njol.skript.variables.Variables;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class SkriptBridgeExpansion extends PlaceholderExpansion {

    private final NovariSkriptPapi plugin;

    public SkriptBridgeExpansion(NovariSkriptPapi plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "novariskript";
    }

    @Override
    public @NotNull String getAuthor() {
        return "FalconR7";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (params.isEmpty()) return "";

        // Genel (sunucu geneli) degisken: %novariskript_global_degiskenadi% -> {degiskenadi}
        if (params.toLowerCase().startsWith("global_")) {
            String varName = params.substring(7);
            Object val = Variables.getVariable(varName, null, false);
            return val != null ? String.valueOf(val) : "";
        }

        // Oyuncu bazli degisken: %novariskript_sezon_ilkgiris% -> {sezon_ilkgiris::%player's uuid%}
        if (player == null) return "";
        String uuidVar = params + "::" + player.getUniqueId();
        Object val = Variables.getVariable(uuidVar, null, false);

        // Eger UUID ile bulunamazsa oyuncu ismiyle kontrol et: {sezon_ilkgiris::%player%}
        if (val == null && player.getName() != null) {
            val = Variables.getVariable(params + "::" + player.getName(), null, false);
        }

        return val != null ? String.valueOf(val) : "Bilinmiyor";
    }
}
