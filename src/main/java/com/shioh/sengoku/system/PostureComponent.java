package com.shioh.sengoku.system;

import net.minecraft.world.entity.LivingEntity;

/**
 * Tracks posture (blocking stamina) for entities.
 */
public class PostureComponent {
    private final LivingEntity entity;

    private int posture;
    private int maxPosture;
    private int cooldownTicks;
    private boolean broken;

    public PostureComponent(LivingEntity entity, int maxPosture) {
        this.entity = entity;
        this.maxPosture = maxPosture;
        this.posture = maxPosture;
        this.cooldownTicks = 0;
        this.broken = false;
    }

    /** Apply posture damage. */
    public void damage(int amount) {
        if (broken) return;

        posture -= amount;
        if (posture <= 0) {
            breakPosture();
        }
    }

    /** Break posture and disable blocking temporarily. */
    private void breakPosture() {
        broken = true;
        cooldownTicks = 100; // 5 seconds @ 20 ticks/sec
        posture = 0;
        // TODO: optionally send packet/trigger animation
    }

    /** Called every tick to regen or handle cooldown. */
    public void tick() {
        if (broken) {
            if (cooldownTicks > 0) {
                cooldownTicks--;
            } else {
                reset();
            }
        } else {
            // Passive regeneration when not broken
            if (posture < maxPosture) {
                posture++;
            }
        }
    }

    /** Reset posture after cooldown. */
    private void reset() {
        posture = maxPosture;
        broken = false;
    }

    public boolean isBroken() {
        return broken;
    }

    public int getPosture() {
        return posture;
    }

    public int getMaxPosture() {
        return maxPosture;
    }
}
