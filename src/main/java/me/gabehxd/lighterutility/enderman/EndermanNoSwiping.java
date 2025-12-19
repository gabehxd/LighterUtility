package me.gabehxd.lighterutility.enderman;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityChangeBlockEvent;

public class EndermanNoSwiping implements Listener {
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityInteract(EntityChangeBlockEvent event) {
        if (event.getEntityType().equals(EntityType.ENDERMAN))
            event.setCancelled(true);
    }
}
