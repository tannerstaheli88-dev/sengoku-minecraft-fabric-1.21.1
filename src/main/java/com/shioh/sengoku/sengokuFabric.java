package com.shioh.sengoku;

import com.shioh.sengoku.fabric.TickHandler;
import com.shioh.sengoku.fabric.FabricEventManager;
import com.shioh.sengoku.registry.CreativeModeTabHandler;
import com.shioh.sengoku.registry.FabricLootTableModifier;
import com.shioh.sengoku.registry.SoundRegistry;
import com.shioh.sengoku.init.POIReplacer;
import com.shioh.sengoku.init.TansuBlockReg;
import com.shioh.sengoku.init.TansuItemReg;
import com.shioh.sengoku.init.GrassBedBlockReg;
import com.shioh.sengoku.init.GrassBedItemInit;
import com.shioh.sengoku.materialpack.MaterialPackLoader;
import com.shioh.sengoku.registry.EnchantmentRegistry;
import com.shioh.sengoku.registry.WeaponRegistry;
import com.shioh.sengoku.registry.SengokuBlocks;
import com.shioh.sengoku.registry.helper.Reggie;
import com.shioh.sengoku.registry.helper.Reginald;
import com.shioh.sengoku.util.BedShapeState;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.sounds.SoundEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class sengokuFabric implements ModInitializer {

    public static final String MODID = "sengoku";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    // Mod detection
    public static final boolean bettercombat_mod_loaded = FabricLoader.getInstance().isModLoaded("bettercombat");
    public static final boolean bronze_mod_loaded = FabricLoader.getInstance().isModLoaded("bronze");

    // Registrars
    public static final Reginald REGISTRARS = new Reginald();
    public static final Reggie<Item> ITEM_REGISTRAR = REGISTRARS.get(Registries.ITEM);

    @Override
    public void onInitialize() {
        // --- Grass Bed ---
        GrassBedBlockReg.registerBedBlocks();
        GrassBedItemInit.registerBedItems();
        ServerLifecycleEvents.START_DATA_PACK_RELOAD.register((server, resourceManager) -> {
            BedShapeState.needsToBeChecked = true;
            BedShapeState.silent = false;
        });
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            if (server.isDedicatedServer()) {
                BedShapeState.ServerConfig.checkServerConfig();
            }
        });
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            BedShapeState.needsToBeChecked = true;
            BedShapeState.silent = false;
        });

        // --- Commands ---
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            registerCommands(dispatcher);
        });

        // --- Common Initialization merged here ---
        MaterialPackLoader.loadPacks();

        SengokuBlocks.init();
        SoundRegistry.init();
        WeaponRegistry.init();
        EnchantmentRegistry.init();

        REGISTRARS.registerAll();

        // Optionally log furnace fuel registration warning if needed
        // if (!Fabric-specific logic for furnace fuels) { LOGGER.info(...); }

        if (FabricLoader.getInstance().isModLoaded(MODID)) {
            LOGGER.info("- Basic Weapons Loaded -");
        }

        // --- Tansu Blocks & Items ---
        TansuBlockReg.registerBlocks();
        TansuItemReg.registerItems();

        // --- POI Replacement ---
        POIReplacer.replaceFishermanPOI(TansuBlockReg.FISHING_NET);

        // --- Event Handlers & Misc ---
        FabricEventManager.init();
        FabricLootTableModifier.init();
        CreativeModeTabHandler.buildContents();
        TickHandler.register();
    }

    // Helper method for resource IDs
    public static ResourceLocation asId(String path) {
        return ResourceLocation.parse(MODID + ":" + path);
    }

    // Commands
    private static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("setbedshape")
                .requires(source -> source.hasPermission(2) && source.getServer().isDedicatedServer())
                .executes(context -> {
                    context.getSource().sendFailure(Component.translatable("commands.setbedshape.warn"));
                    return -1;
                })
                .then(Commands.literal("vanilla")
                    .executes(context -> {
                        BedShapeState.isPillowedPackActive = false;
                        BedShapeState.isPillowedConnectedPackActive = false;
                        BedShapeState.ServerConfig.writeServerConfig();
                        BedShapeState.needsToBeChecked = false;
                        context.getSource().sendSuccess(() -> Component.translatable("commands.setbedshape.vanilla"), true);
                        return 0;
                    })
                )
                .then(Commands.literal("pillowed")
                    .executes(context -> {
                        context.getSource().sendFailure(Component.translatable("commands.setbedshape.pillowed.warn"));
                        return -1;
                    })
                    .then(Commands.literal("connected")
                        .executes(context -> {
                            BedShapeState.isPillowedConnectedPackActive = true;
                            BedShapeState.isPillowedPackActive = false;
                            BedShapeState.ServerConfig.writeServerConfig();
                            BedShapeState.needsToBeChecked = false;
                            context.getSource().sendSuccess(() -> Component.translatable("commands.setbedshape.pillowed.connected"), true);
                            return 2;
                        })
                    )
                    .then(Commands.literal("unconnected")
                        .executes(context -> {
                            BedShapeState.isPillowedConnectedPackActive = false;
                            BedShapeState.isPillowedPackActive = true;
                            BedShapeState.ServerConfig.writeServerConfig();
                            BedShapeState.needsToBeChecked = false;
                            context.getSource().sendSuccess(() -> Component.translatable("commands.setbedshape.pillowed.unconnected"), true);
                            return 1;
                        })
                    )
                )
        );
    }

    // Optional: access giant footsteps sound directly
    public static SoundEvent getGiantFootsteps() {
        return SoundRegistry.GIANT_FOOTSTEPS;
    }
}
