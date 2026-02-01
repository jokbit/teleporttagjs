package org.jokbit.teleporttagjs.teleporttag;

import net.minecraft.server.level.ServerPlayer;
import org.jokbit.teleporttag.provider.TeleportTagApi;

public class TeleportTagHelper {
    public static boolean teleportPlayerToNetherOrBack(ServerPlayer player){
        return TeleportTagApi.teleportPlayerToNetherOrBack(player);
    }

    public static boolean teleportPlayerToTheEnd(ServerPlayer player) {
        return TeleportTagApi.teleportPlayerToTheEnd(player);
    }

    public static boolean backhaul(ServerPlayer player) {
        return TeleportTagApi.backhaul(player);
    }

    public static boolean teleportPlayerToDeathLocation(ServerPlayer player) {
        return TeleportTagApi.teleportPlayerToDeathLocation(player);
    }

    public static boolean teleportPlayerToOtherPlayer(ServerPlayer player, ServerPlayer otherPlayer) {
        return TeleportTagApi.teleportPlayerToOtherPlayer(player, otherPlayer);
    }
}
