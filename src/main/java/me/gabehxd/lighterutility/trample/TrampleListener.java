package me.gabehxd.lighterutility.trample;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class TrampleListener implements Listener {
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onMobTrample(EntityInteractEvent event) {
        if (event.getEntityType().equals(EntityType.PLAYER))
            return;

        if (event.getBlock().getType().equals(Material.FARMLAND)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerTrample(PlayerInteractEvent event) {
        if ((event.getClickedBlock() != null && event.getClickedBlock().getType().equals(Material.FARMLAND)) && event.getAction() == Action.PHYSICAL) {
            event.setCancelled(true);
        }
    }
}
