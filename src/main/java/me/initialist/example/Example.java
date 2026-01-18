package me.initialist.example;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Example extends JavaPlugin implements Listener {
  private Config cfg;

  @Override
  public void onEnable() {
    // Plugin startup logic
    
    // Load config and data
    cfg = new Config(this);
    // Register command and events
    
    getServer().getPluginManager().registerEvents(this, this);
  }

  @Override
  public void onDisable() {
    // Plugin shutdown logic
  }

  @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
  public void onPlayerJoin(PlayerJoinEvent event) {
    Player p = event.getPlayer();
    p.sendMessage("This is an example listener!");
  }
}
