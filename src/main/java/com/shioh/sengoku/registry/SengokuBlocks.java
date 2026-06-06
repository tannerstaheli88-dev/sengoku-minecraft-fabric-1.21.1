package com.shioh.sengoku.registry;

import com.shioh.sengoku.Constants;
import com.shioh.sengoku.sengokuFabric;
import com.shioh.sengoku.block.ShojiDoorBlock;
import com.shioh.sengoku.block.ShojiTrapdoorBlock;
import com.shioh.sengoku.block.TatamiBlock;
import com.shioh.sengoku.block.TatamiMatBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.HashMap;
import java.util.Map;

public class SengokuBlocks {

    // Shoji blocks
    public static final Map<String, Block> SHOJI_DOORS = new HashMap<>();
    public static final Map<String, Block> SHOJI_PANELS = new HashMap<>();

    // Tatami blocks
    public static final Map<String, Block> TATAMI_BLOCKS = new HashMap<>();
    public static final Map<String, Block> TATAMI_MATS = new HashMap<>();

    // Leaves
    public static Block BLOODGOOD_LEAVES;
    public static Block WEEPING_WILLOW_LEAVES;

    // Reeds (simple cube blocks, no axis)
    public static Block PALE_REEDS_BLOCK;
    public static Block DARK_REEDS_BLOCK;

    // Limestone Ore Variants
    public static Block LIMESTONE_COAL_ORE;
    public static Block LIMESTONE_DIAMOND_ORE;
    public static Block LIMESTONE_JADE_ORE;
    public static Block LIMESTONE_GOLD_ORE;
    public static Block LIMESTONE_IRON_ORE;
    public static Block LIMESTONE_LAPIS_ORE;
    public static Block LIMESTONE_REDSTONE_ORE;
    public static Block LIMESTONE_COPPER_ORE;

    public static void init() {
        // Doors (3 variants per wood)
        registerShojiSet("oak", BlockSetType.OAK, Blocks.OAK_DOOR);
        registerShojiSet("birch", BlockSetType.BIRCH, Blocks.BIRCH_DOOR);
        registerShojiSet("black_pine", BlockSetType.SPRUCE, Blocks.SPRUCE_DOOR);
        registerShojiSet("dark_cedar", BlockSetType.DARK_OAK, Blocks.DARK_OAK_DOOR);
        registerShojiSet("keyaki", BlockSetType.ACACIA, Blocks.ACACIA_DOOR);
        registerShojiSet("kiso", BlockSetType.JUNGLE, Blocks.JUNGLE_DOOR);
        registerShojiSet("mangrove", BlockSetType.MANGROVE, Blocks.MANGROVE_DOOR);
        registerShojiSet("bamboo", BlockSetType.BAMBOO, Blocks.BAMBOO_DOOR);
        registerShojiSet("sakura", BlockSetType.CHERRY, Blocks.CHERRY_DOOR);
        registerShojiSet("bloodgood", BlockSetType.CRIMSON, Blocks.CRIMSON_DOOR);
        registerShojiSet("weeping_willow", BlockSetType.WARPED, Blocks.WARPED_DOOR);

        // Panels (trapdoor variants)
        registerShojiTrapdoorSet("oak", BlockSetType.OAK, Blocks.OAK_TRAPDOOR);
        registerShojiTrapdoorSet("birch", BlockSetType.BIRCH, Blocks.BIRCH_TRAPDOOR);
        registerShojiTrapdoorSet("black_pine", BlockSetType.SPRUCE, Blocks.SPRUCE_TRAPDOOR);
        registerShojiTrapdoorSet("dark_cedar", BlockSetType.DARK_OAK, Blocks.DARK_OAK_TRAPDOOR);
        registerShojiTrapdoorSet("keyaki", BlockSetType.ACACIA, Blocks.ACACIA_TRAPDOOR);
        registerShojiTrapdoorSet("kiso", BlockSetType.JUNGLE, Blocks.JUNGLE_TRAPDOOR);
        registerShojiTrapdoorSet("mangrove", BlockSetType.MANGROVE, Blocks.MANGROVE_TRAPDOOR);
        registerShojiTrapdoorSet("bamboo", BlockSetType.BAMBOO, Blocks.BAMBOO_TRAPDOOR);
        registerShojiTrapdoorSet("sakura", BlockSetType.CHERRY, Blocks.CHERRY_TRAPDOOR);
        registerShojiTrapdoorSet("bloodgood", BlockSetType.CRIMSON, Blocks.CRIMSON_TRAPDOOR);
        registerShojiTrapdoorSet("weeping_willow", BlockSetType.WARPED, Blocks.WARPED_TRAPDOOR);

        // Tatami Blocks (full, axis like logs)
        registerTatamiSet("oak");
        registerTatamiSet("birch");
        registerTatamiSet("black_pine");
        registerTatamiSet("dark_cedar");
        registerTatamiSet("keyaki");
        registerTatamiSet("kiso");
        registerTatamiSet("mangrove");
        registerTatamiSet("bamboo");
        registerTatamiSet("sakura");
        registerTatamiSet("bloodgood");
        registerTatamiSet("weeping_willow");

        // Tatami Mats (slabs with axis behavior)
        registerTatamiMatSet("oak");
        registerTatamiMatSet("birch");
        registerTatamiMatSet("black_pine");
        registerTatamiMatSet("dark_cedar");
        registerTatamiMatSet("keyaki");
        registerTatamiMatSet("kiso");
        registerTatamiMatSet("mangrove");
        registerTatamiMatSet("bamboo");
        registerTatamiMatSet("sakura");
        registerTatamiMatSet("bloodgood");
        registerTatamiMatSet("weeping_willow");

        // Leaves (decay & shears behavior via LeavesBlock)
        BLOODGOOD_LEAVES = register("bloodgood_leaves",
                new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
        WEEPING_WILLOW_LEAVES = register("weeping_willow_leaves",
                new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));

        // Reeds (plain blocks; no axis)
        PALE_REEDS_BLOCK = register("pale_reeds_block",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK)));
        DARK_REEDS_BLOCK = register("dark_reeds_block",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK)));

        // Limestone Ore Variants (hardness matches red sandstone: 0.8F)
        LIMESTONE_COAL_ORE = register("limestone_coal_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_DIAMOND_ORE = register("limestone_diamond_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_JADE_ORE = register("limestone_jade_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_GOLD_ORE = register("limestone_gold_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_IRON_ORE = register("limestone_iron_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_LAPIS_ORE = register("limestone_lapis_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.LAPIS_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_REDSTONE_ORE = register("limestone_redstone_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_ORE).strength(0.8F, 0.8F)));
        LIMESTONE_COPPER_ORE = register("limestone_copper_ore",
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_ORE).strength(0.8F, 0.8F)));

        Constants.LOG.info(
            "Registered " + SHOJI_DOORS.size() + " Shoji doors, "
          + SHOJI_PANELS.size() + " Shoji panels, "
          + TATAMI_BLOCKS.size() + " Tatami blocks, "
          + TATAMI_MATS.size() + " Tatami mats, "
          + "8 Limestone ore variants, "
          + "plus custom leaves, reeds, and furniture!"
        );
    }

    // === Shoji Door Helpers ===
    private static void registerShojiSet(String woodName, BlockSetType setType, Block baseDoor) {
        registerShoji(woodName + "_shoji_door", setType, baseDoor);
        registerShoji(woodName + "_checkered_shoji_door", setType, baseDoor);
        registerShoji(woodName + "_paly_shoji_door", setType, baseDoor);
    }

    private static void registerShoji(String name, BlockSetType setType, Block baseDoor) {
        Block block = new ShojiDoorBlock(setType, BlockBehaviour.Properties.ofFullCopy(baseDoor));
        register(name, block);
        SHOJI_DOORS.put(name, block);
    }

    // === Shoji Panel Helpers ===
    private static void registerShojiTrapdoorSet(String woodName, BlockSetType setType, Block baseTrapdoor) {
        registerShojiTrapdoor(woodName + "_shoji_panel", setType, baseTrapdoor);
        registerShojiTrapdoor(woodName + "_checkered_shoji_panel", setType, baseTrapdoor);
        registerShojiTrapdoor(woodName + "_paly_shoji_panel", setType, baseTrapdoor);
    }

    private static void registerShojiTrapdoor(String name, BlockSetType setType, Block baseTrapdoor) {
        Block block = new ShojiTrapdoorBlock(setType,
                BlockBehaviour.Properties.ofFullCopy(baseTrapdoor).noOcclusion());
        register(name, block);
        SHOJI_PANELS.put(name, block);
    }

    // === Tatami Helpers ===
    private static void registerTatamiSet(String woodName) {
        String name = woodName + "_tatami_block";
        Block block = new TatamiBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));
        register(name, block);
        TATAMI_BLOCKS.put(name, block);
    }

    private static void registerTatamiMatSet(String woodName) {
        String name = woodName + "_tatami_mat";
        Block block = new TatamiMatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
        register(name, block);
        TATAMI_MATS.put(name, block);
    }

    // === Shared Registry Helper ===
    private static Block register(String name, Block block) {
        sengokuFabric.REGISTRARS.get(Registries.BLOCK).register(name, () -> block);
        sengokuFabric.ITEM_REGISTRAR.register(name, () -> new BlockItem(block, new Item.Properties()));
        return block;
    }
}
