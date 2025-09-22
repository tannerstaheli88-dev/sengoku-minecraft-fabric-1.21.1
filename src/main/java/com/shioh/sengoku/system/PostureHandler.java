package com.shioh.sengoku.system;

import com.shioh.sengoku.registry.ParticleRegistry;
import com.shioh.sengoku.registry.SoundRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.particles.ParticleTypes;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PostureHandler {

    private static final float MAX_POSTURE = 20.0f; // max posture before breaking
    private static final int GUARD_BREAK_COOLDOWN_TICKS = 60; // 3 seconds (20 ticks * 3)

    // Track posture per player (UUID → current posture value)
    private static final Map<UUID, Float> postureMap = new HashMap<>();
    // Track which players are guard-broken and until when (UUID → expiry tick)
    private static final Map<UUID, Long> guardBrokenPlayers = new HashMap<>();

    /**
     * Apply posture damage when blocking.
     * Also damages the weapon durability based on incoming damage.
     * @return true if guard is broken
     */
    public static boolean applyPostureDamage(Player player, float damage) {
        if (player == null) return false;

        UUID id = player.getUUID();

        // If guard is already broken, don’t apply posture
        if (isGuardBroken(player)) {
            return false;
        }

        float current = postureMap.getOrDefault(id, 0f);
        float newValue = current + damage;
        postureMap.put(id, newValue);

        // ✨ Sparks on posture hit (reduce spam by 50%)
        if (player.level() != null && !player.level().isClientSide && player instanceof ServerPlayer serverPlayer) {
            if (player.level().random.nextFloat() < 0.5f) {
                serverPlayer.serverLevel().sendParticles(
                        ParticleRegistry.POSTURE_SPARK,
                        player.getX(), player.getY() + 1.0, player.getZ(),
                        5,
                        0.05, 0.05, 0.05,
                        0.01
                );
            }

            // ✅ Block flash particle (always show when blocking an attack)
            serverPlayer.serverLevel().sendParticles(
                    ParticleRegistry.BLOCK_PARTICLE,
                    player.getX(), player.getY() + 1.2, player.getZ(),
                    1,
                    0.0, 0.0, 0.0,
                    0.0
            );
        }

        // ✅ Damage the blocking weapon durability (like shields)
ItemStack blockingItem = player.getUseItem();
if (!blockingItem.isEmpty()) {
    int durabilityLoss = 1 + Mth.floor(damage * 0.5f); // scale softer
    durabilityLoss = Math.min(durabilityLoss, 2);      // never more than 2 per block
    blockingItem.hurtAndBreak(durabilityLoss, player, EquipmentSlot.MAINHAND);
}

        if (newValue >= MAX_POSTURE) {
            // Mark as guard broken (using game ticks instead of system millis)
            guardBrokenPlayers.put(id, player.level().getGameTime() + GUARD_BREAK_COOLDOWN_TICKS);
            postureMap.put(id, MAX_POSTURE); // refill posture immediately

            // GUI cooldown applied to the item in use
            if (!player.level().isClientSide && !blockingItem.isEmpty()) {
                player.getCooldowns().addCooldown(blockingItem.getItem(), GUARD_BREAK_COOLDOWN_TICKS);
            }

            // 🔊 Custom posture break sound
            player.level().playSound(
                    null,
                    player.blockPosition(),
                    SoundRegistry.POSTURE_BREAK,
                    net.minecraft.sounds.SoundSource.PLAYERS,
                    1.0f,
                    1.0f
            );

            // ✨ Burst of particles on guard break
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.serverLevel().sendParticles(
                        ParticleTypes.CRIT,
                        player.getX(), player.getY() + 1.0, player.getZ(),
                        16,
                        1.0, 1.0, 1.0,
                        0.2
                );
            }

            return true;
        }

        return false;
    }

    /**
     * Gradually recovers posture over time.
     * Call this from a player tick.
     */
    public static void tick(Player player) {
        if (player == null) return;

        // regen only every 5 ticks (reduce workload by 80%)
        if (player.tickCount % 5 != 0) return;

        UUID id = player.getUUID();
        float current = postureMap.getOrDefault(id, 0f);

        if (!isGuardBroken(player)) {
            boolean blocking = player.isBlocking();
            // Adjust recovery for 5-tick interval
            float recoveryRate = blocking ? 1f : 5f;

            if (current > 0) {
                float newValue = Math.max(0f, current - recoveryRate);
                postureMap.put(id, newValue);
            }
        }
    }

    /**
     * Check if the player's guard is currently broken.
     */
    public static boolean isGuardBroken(Player player) {
        if (player == null) return false;

        UUID id = player.getUUID();
        Long expiry = guardBrokenPlayers.get(id);

        if (expiry == null) return false;
        if (player.level().getGameTime() > expiry) {
            guardBrokenPlayers.remove(id);
            return false;
        }

        return true;
    }

    /**
     * Reset a player's posture manually (e.g., on death or logout).
     */
    public static void resetPosture(Player player) {
        if (player != null) {
            postureMap.remove(player.getUUID());
            guardBrokenPlayers.remove(player.getUUID());
        }
    }
}
