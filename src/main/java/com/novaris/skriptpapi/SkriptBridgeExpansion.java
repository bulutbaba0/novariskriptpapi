package com.novaris.skriptpapi;

import ch.njol.skript.variables.Variables;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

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
        return "1.0.2";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (params.isEmpty()) return "";

        // Genel (sunucu geneli) degisken: %novariskript_global_degiskenadi% -> {degiskenadi}
        if (params.toLowerCase(Locale.ROOT).startsWith("global_")) {
            String varName = params.substring(7);
            Object val = Variables.getVariable(varName, null, false);
            return val != null ? String.valueOf(val) : "";
        }

        Object val = null;

        // 1) Oyuncu UUID bazli: {params::uuid}
        if (player != null) {
            val = Variables.getVariable(params + "::" + player.getUniqueId(), null, false);
        }

        // 2) Oyuncu ismi bazli: {params::isim}
        if (val == null && player != null && player.getName() != null) {
            val = Variables.getVariable(params + "::" + player.getName(), null, false);
        }

        // 3) Genel degisken fallback: {params} (klan_top1..10 ve diger global skript degiskenleri)
        if (val == null) {
            val = Variables.getVariable(params, null, false);
        }

        return val != null ? String.valueOf(val) : "Bilinmiyor";
    }
}
