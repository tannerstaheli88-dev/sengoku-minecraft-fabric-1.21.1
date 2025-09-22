package com.shioh.sengoku.fabric;

import com.shioh.sengoku.system.PostureHandler;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;

public class FabricEventManager {
    public static void init() {
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            System.out.println("[FabricEventManager] Server starting, posture system active");
        });

        // Listen before damage is applied
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, originalAmount) -> {
            if (entity instanceof Player player) {
                if (player.isBlocking()) {
                    boolean broken = PostureHandler.applyPostureDamage(player, originalAmount);

                    // ✅ play block sound + particles
                    playBlockEffects(player, source);

                    if (broken) {
                        player.disableShield();
                    }

                    return false; // cancel vanilla damage
                }
            }
            return true; // let vanilla damage through
        });
    }

    private static void playBlockEffects(Player player, DamageSource source) {
        // Play the vanilla shield block sound
        player.level().playSound(
                null, // null = audible to all nearby players
                player.getX(), player.getY(), player.getZ(),
                SoundEvents.SHIELD_BLOCK,
                SoundSource.PLAYERS,
                1.0F, 0.8F + player.level().random.nextFloat() * 0.4F
        );

        // TODO: spawn particles like vanilla (optional)
        // Example: player.level().addParticle(ParticleTypes.CRIT, ...);
    }
}
