package me.initialist.example;

import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;

public class Utils {
    public static Block getBelow(Player player) {
        return player.getLocation().getBlock().getRelative(BlockFace.DOWN);
    }
}
