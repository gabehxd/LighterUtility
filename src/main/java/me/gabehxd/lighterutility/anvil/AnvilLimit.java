package me.gabehxd.lighterutility.anvil;

import me.gabehxd.lighterutility.LighterUtility;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;

public class AnvilLimit implements Listener {
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPrepareAnvilEvent(PrepareAnvilEvent event) {
        event.getView().setMaximumRepairCost(LighterUtility.Config.getNewAnvilLevel());
    }
}
