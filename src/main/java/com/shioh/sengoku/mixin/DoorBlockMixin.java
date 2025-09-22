package com.shioh.sengoku.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DoorBlock.class)
public abstract class DoorBlockMixin {
    private static final double SLIDE = 13.0;

    @Inject(method = "getShape", at = @At("HEAD"), cancellable = true)
    private void hookShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
        // Resolve to lower half
        BlockState actualState = state;
        if (state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER) {
            BlockState lower = level.getBlockState(pos.below());
            if (lower.getBlock() instanceof DoorBlock) {
                actualState = lower;
            }
        }

        boolean open = actualState.getValue(DoorBlock.OPEN);
        if (!open) return; // keep vanilla closed shape

        Direction facing = actualState.getValue(DoorBlock.FACING);
        DoorHingeSide hinge = actualState.getValue(DoorBlock.HINGE);

        VoxelShape shape;

        switch (facing) {
            case NORTH:
                shape = (hinge == DoorHingeSide.LEFT) ? DoorBlock.box(-SLIDE,0,14,16-SLIDE,16,16)
                                                      : DoorBlock.box(SLIDE,0,14,16+SLIDE,16,16);
                break;
            case SOUTH:
                shape = (hinge == DoorHingeSide.LEFT) ? DoorBlock.box(SLIDE,0,0,16+SLIDE,16,2)
                                                      : DoorBlock.box(-SLIDE,0,0,16-SLIDE,16,2);
                break;
            case WEST:
                shape = (hinge == DoorHingeSide.LEFT) ? DoorBlock.box(14,0,SLIDE,16,16,16+SLIDE)
                                                      : DoorBlock.box(14,0,-SLIDE,16,16,16-SLIDE);
                break;
            case EAST:
            default:
                shape = (hinge == DoorHingeSide.LEFT) ? DoorBlock.box(0,0,-SLIDE,2,16,16-SLIDE)
                                                      : DoorBlock.box(0,0,SLIDE,2,16,16+SLIDE);
                break;
        }

        cir.setReturnValue(shape);
    }
}
