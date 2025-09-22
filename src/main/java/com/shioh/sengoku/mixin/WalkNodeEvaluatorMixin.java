package com.shioh.sengoku.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WalkNodeEvaluator.class)
public abstract class WalkNodeEvaluatorMixin {

    @Inject(
        method = "getPathType(Lnet/minecraft/world/level/pathfinder/PathfindingContext;III)Lnet/minecraft/world/level/pathfinder/PathType;",
        at = @At("RETURN"),
        cancellable = true
    )
    private void sengoku$ignoreTrapdoors(PathfindingContext context, int x, int y, int z, CallbackInfoReturnable<PathType> cir) {
        // Get the BlockState at this position
        BlockState state = context.level().getBlockState(new BlockPos(x, y, z));
        
        if (state.getBlock() instanceof TrapDoorBlock) {
            boolean open = state.getValue(TrapDoorBlock.OPEN);
            // Open trapdoors are walkable, closed are blocked
            cir.setReturnValue(open ? PathType.OPEN : PathType.BLOCKED);
        }
    }
}
