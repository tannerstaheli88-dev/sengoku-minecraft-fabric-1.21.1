package com.shioh.sengoku.mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Spider.class)
public class SpiderMixin {
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void addIllagerTargets(CallbackInfo ci) {
        Spider self = (Spider)(Object)this;
        Mob mob = (Mob)(Object)this;

        ((MobAccessor)mob).getTargetSelector().addGoal(3, new NearestAttackableTargetGoal<>(self, Vindicator.class, true));
        ((MobAccessor)mob).getTargetSelector().addGoal(3, new NearestAttackableTargetGoal<>(self, Pillager.class, true));
        ((MobAccessor)mob).getTargetSelector().addGoal(3, new NearestAttackableTargetGoal<>(self, Evoker.class, true));
    }
}
