package com.shioh.sengoku.block;

import com.shioh.sengoku.init.TansuItemReg;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RamieCropBlock extends CropBlock {

    public RamieCropBlock(Properties properties) {
        super(properties);
    }

    // Tell Minecraft this crop can be planted on farmland
    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(Blocks.FARMLAND);
    }

    // Check if this crop can survive at this position
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return world.getBlockState(pos.below()).is(Blocks.FARMLAND);
    }

    // --- Ensure creative pick block gives RAMIE item ---
    public ItemStack getCloneItemStack(BlockGetter world, BlockPos pos, BlockState state) {
        return new ItemStack(TansuItemReg.RAMIE_I);
    }

    // Optional: for asItem() calls in code that convert block to item
    public Item asItem() {
        return TansuItemReg.RAMIE_I;
    }

    // --- Base seed for CropBlock (used by vanilla pick-block internally) ---
    public Item getBaseSeedId() {
        return TansuItemReg.RAMIE_I;
    }
}
