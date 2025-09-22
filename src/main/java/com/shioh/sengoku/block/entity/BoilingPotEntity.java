package com.shioh.sengoku.block.entity;

import com.shioh.sengoku.init.TansuBlockReg;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SmokerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BoilingPotEntity extends SmokerBlockEntity {
    public BoilingPotEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return TansuBlockReg.BOILING_POT_BLOCK_ENTITY;
    }

    // use furnace ticking logic (same as smoker)
    public static void tick(Level level, BlockPos pos, BlockState state, BoilingPotEntity entity) {
        AbstractFurnaceBlockEntity.serverTick(level, pos, state, entity);
    }
}
