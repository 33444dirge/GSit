package cn.jiujiu.gsit.carry;

import org.bukkit.event.*;
import org.bukkit.event.player.PlayerTeleportEvent;

/** Guards paths that actually dispatch the Bukkit event; registration alone cannot enable riding on Folia. */
final class PaperTeleportListener implements Listener {
    private final CarryModule module;
    PaperTeleportListener(CarryModule module) { this.module = module; }
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void teleport(PlayerTeleportEvent event) { if (!module.detachForTeleport(event.getPlayer(), event.getTo())) event.setCancelled(true); }
}
