package com.shioh.sengoku.entity.ai;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.player.Player;
import java.util.EnumSet;

public class GiantChasePlayerGoal extends Goal {
    private final Giant giant;
    private Player targetPlayer;

    // Max chase distance in blocks
    private static final double CHASE_RADIUS = 60.0;
    private static final double CHASE_RADIUS_SQR = CHASE_RADIUS * CHASE_RADIUS;

    public GiantChasePlayerGoal(Giant giant) {
        this.giant = giant;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        // Target nearest player within 150 blocks
        this.targetPlayer = giant.level().getNearestPlayer(giant, CHASE_RADIUS);
        return this.targetPlayer != null;
    }

    @Override
    public void tick() {
        if (targetPlayer != null) {
            giant.getLookControl().setLookAt(targetPlayer, 30.0f, 30.0f);
            giant.getNavigation().moveTo(targetPlayer, 1.2); // Movement speed
        }
    }

    @Override
    public boolean canContinueToUse() {
        // Keep chasing while target is alive and within 150 blocks
        return targetPlayer != null 
            && targetPlayer.isAlive() 
            && giant.distanceToSqr(targetPlayer) < CHASE_RADIUS_SQR;
    }
}
