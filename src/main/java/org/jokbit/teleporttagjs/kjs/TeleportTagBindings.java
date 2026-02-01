package org.jokbit.teleporttagjs.kjs;

import net.minecraft.server.level.ServerPlayer;
import org.jokbit.teleporttagjs.teleporttag.TeleportTagHelper;

public class TeleportTagBindings {
    public boolean teleportPlayerToNetherOrBack(ServerPlayer player){
        return TeleportTagHelper.teleportPlayerToNetherOrBack(player);
    }

    public boolean teleportPlayerToTheEnd(ServerPlayer player) {
        return TeleportTagHelper.teleportPlayerToTheEnd(player);
    }

    public boolean backhaul(ServerPlayer player) {
        return TeleportTagHelper.backhaul(player);
    }

    public boolean teleportPlayerToDeathLocation(ServerPlayer player) {
        return TeleportTagHelper.teleportPlayerToDeathLocation(player);
    }

    public boolean teleportPlayerToOtherPlayer(ServerPlayer player, ServerPlayer otherPlayer) {
        return TeleportTagHelper.teleportPlayerToOtherPlayer(player, otherPlayer);
    }
}
