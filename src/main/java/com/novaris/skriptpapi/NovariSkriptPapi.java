package com.novaris.skriptpapi;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class NovariSkriptPapi extends JavaPlugin {

    @Override
    public void onEnable() {
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null ||
            Bukkit.getPluginManager().getPlugin("Skript") == null) {
            getLogger().severe("PlaceholderAPI veya Skript bulunamadi! Eklenti devre disi birakiliyor.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        new SkriptBridgeExpansion(this).register();
        getLogger().info("NovariSkriptPapi aktif! Kullanim: %novariskript_<degisken>%");
    }
}
