package com.shioh.sengoku.registry;

import com.shioh.sengoku.struct.WeaponType;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;

import java.util.List;

public class CreativeModeTabHandler {

    public static void buildContents() {
        // === Tatami after slabs of their wood type ===
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            addTatamiAfter(entries, Items.OAK_SLAB, "oak");
            addTatamiAfter(entries, Items.BIRCH_SLAB, "birch");
            addTatamiAfter(entries, Items.SPRUCE_SLAB, "black_pine");
            addTatamiAfter(entries, Items.DARK_OAK_SLAB, "dark_cedar");
            addTatamiAfter(entries, Items.ACACIA_SLAB, "keyaki");
            addTatamiAfter(entries, Items.JUNGLE_SLAB, "kiso");
            addTatamiAfter(entries, Items.MANGROVE_SLAB, "mangrove");
            addTatamiAfter(entries, Items.BAMBOO_SLAB, "bamboo");
            addTatamiAfter(entries, Items.CHERRY_SLAB, "sakura");
            addTatamiAfter(entries, Items.CRIMSON_SLAB, "bloodgood");
            addTatamiAfter(entries, Items.WARPED_SLAB, "weeping_willow");
        });

        // === Shoji after their corresponding vanilla doors ===
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            addShojiAfter(entries, Items.OAK_DOOR, "oak");
            addShojiAfter(entries, Items.BIRCH_DOOR, "birch");
            addShojiAfter(entries, Items.SPRUCE_DOOR, "black_pine");
            addShojiAfter(entries, Items.DARK_OAK_DOOR, "dark_cedar");
            addShojiAfter(entries, Items.ACACIA_DOOR, "keyaki");
            addShojiAfter(entries, Items.JUNGLE_DOOR, "kiso");
            addShojiAfter(entries, Items.MANGROVE_DOOR, "mangrove");
            addShojiAfter(entries, Items.BAMBOO_DOOR, "bamboo");
            addShojiAfter(entries, Items.CHERRY_DOOR, "sakura");
            addShojiAfter(entries, Items.CRIMSON_DOOR, "bloodgood");
            addShojiAfter(entries, Items.WARPED_DOOR, "weeping_willow");
        });

        // === Natural tab (leaves + reeds) ===
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.addAfter(Items.OAK_LEAVES, SengokuBlocks.BLOODGOOD_LEAVES.asItem());
            entries.addAfter(SengokuBlocks.BLOODGOOD_LEAVES.asItem(), SengokuBlocks.WEEPING_WILLOW_LEAVES.asItem());
            entries.addAfter(Items.HAY_BLOCK, SengokuBlocks.PALE_REEDS_BLOCK.asItem());
            entries.addAfter(SengokuBlocks.PALE_REEDS_BLOCK.asItem(), SengokuBlocks.DARK_REEDS_BLOCK.asItem());
        });

        // === Weapons in combat tab ===
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            Item lastItem = Items.NETHERITE_AXE; // where to start inserting
            for (WeaponType type : WeaponType.values()) {
                List<Item> items = WeaponRegistry.getItemsByType(type);
                for (Item item : items) {
                    if (item != null) {
                        entries.addAfter(lastItem, item);
                        lastItem = item; // update so next weapon goes after this one
                    }
                }
            }
        });
    }

    // Helper: insert tatami (block + mat) after matching slab
    private static void addTatamiAfter(FabricItemGroupEntries entries, Item vanillaSlab, String woodName) {
        for (var entry : SengokuBlocks.TATAMI_BLOCKS.entrySet()) {
            if (entry.getKey().startsWith(woodName)) {
                entries.addAfter(vanillaSlab, entry.getValue().asItem());
            }
        }
        for (var entry : SengokuBlocks.TATAMI_MATS.entrySet()) {
            if (entry.getKey().startsWith(woodName)) {
                entries.addAfter(vanillaSlab, entry.getValue().asItem());
            }
        }
    }

    // Helper: insert shoji doors & panels after vanilla door
    private static void addShojiAfter(FabricItemGroupEntries entries, Item vanillaDoor, String woodName) {
        for (var entry : SengokuBlocks.SHOJI_DOORS.entrySet()) {
            if (entry.getKey().startsWith(woodName)) {
                entries.addAfter(vanillaDoor, entry.getValue().asItem());
            }
        }
        for (var entry : SengokuBlocks.SHOJI_PANELS.entrySet()) {
            if (entry.getKey().startsWith(woodName)) {
                entries.addAfter(vanillaDoor, entry.getValue().asItem());
            }
        }
    }
}
