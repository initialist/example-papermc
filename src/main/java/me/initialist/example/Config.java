package me.initialist.example;

import org.bukkit.configuration.file.FileConfiguration;

import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

public class Config {
    private final Example pl;

    public Config(Example pl) {
        this.pl = pl;
        reload();
    }

    public void reload() {
        pl.saveDefaultConfig();
        pl.reloadConfig();

        FileConfiguration cfg = pl.getConfig();
        ComponentLogger logger = pl.getComponentLogger();

        logger.info("Config successfully reloaded.");
    }
}