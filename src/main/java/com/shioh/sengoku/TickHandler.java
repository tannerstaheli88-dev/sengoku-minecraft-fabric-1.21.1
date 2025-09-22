package com.shioh.sengoku.fabric;

import com.shioh.sengoku.system.PostureHandler;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class TickHandler {
    public static void register() {
        // Runs every server tick, after game logic
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                PostureHandler.tick(player);
            }
        });
    }
}
