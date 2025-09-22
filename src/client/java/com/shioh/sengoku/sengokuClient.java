package com.shioh.sengoku;

import com.shioh.sengoku.registry.ParticleRegistry;
import com.shioh.sengoku.registry.WeaponRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import com.shioh.sengoku.struct.WeaponType;
import com.shioh.sengoku.client.BlockClashParticle;
import com.shioh.sengoku.sengokuFabric; // gives access to MODID and helpers
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.renderer.item.ItemProperties;
import com.shioh.sengoku.util.BedShapeState;
import net.fabricmc.fabric.api.resource.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import org.jetbrains.annotations.NotNull;

public class sengokuClient implements ClientModInitializer {
    
    private static final ResourceLocation BLOCKING = ResourceLocation.withDefaultNamespace("blocking");

    @Override
    public void onInitializeClient() {

        if (FabricLoader.getInstance().isModLoaded("enhancedblockentities")) {
            ResourceManagerHelper.registerBuiltinResourcePack(
                    sengokuFabric.asId("enhanced-beds-lighting-fix"),
                    FabricLoader.getInstance().getModContainer(sengokuFabric.MODID).orElseThrow(),
                    Component.translatable("resourcePack.sengoku.enhanced-beds-lighting-fix.name"),
                    ResourcePackActivationType.ALWAYS_ENABLED);
        }
            ResourceManagerHelper.registerBuiltinResourcePack(
                    sengokuFabric.asId("more-pillowed-bed-variants"),
                    FabricLoader.getInstance().getModContainer(sengokuFabric.MODID).orElseThrow(),
                    Component.translatable("resourcePack.sengoku.more-pillowed-bed-variants.name"),
                    ResourcePackActivationType.NORMAL);
            ResourceManagerHelper.registerBuiltinResourcePack(
                    sengokuFabric.asId("more-pillowed-connected-bed-variants"),
                    FabricLoader.getInstance().getModContainer(sengokuFabric.MODID).orElseThrow(),
                    Component.translatable("resourcePack.sengoku.more-pillowed-connected-bed-variants.name"),
                    ResourcePackActivationType.NORMAL);
                ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(
            new IdentifiableResourceReloadListener() {
                final ResourceLocation mBedVListener = sengokuFabric.asId("resource_reload_listener");
                @Override
                public ResourceLocation getFabricId() {
                    return mBedVListener;
                }

                @Override
                public @NotNull CompletableFuture<Void> reload(PreparationBarrier preparationBarrier, ResourceManager resourceManager, ProfilerFiller preparationsProfiler, ProfilerFiller reloadProfiler, Executor backgroundExecutor, Executor gameExecutor) {
                    return CompletableFuture.runAsync(() -> {}, backgroundExecutor).thenCompose(preparationBarrier::wait).thenRunAsync(() ->
                    {
                     BedShapeState.needsToBeChecked = true;
                    }, gameExecutor);
                }

                @Override
                public @NotNull String getName() {
                    return mBedVListener.toString();
                }
        });
    
        // ✅ Register spark particles
        ParticleFactoryRegistry.getInstance().register(
            ParticleRegistry.POSTURE_SPARK,
            SparkParticleProvider::new
        );

        // ✅ Register block clash particles
        ParticleFactoryRegistry.getInstance().register(
            ParticleRegistry.BLOCK_PARTICLE,
            BlockClashParticle.Provider::new
        );

        System.out.println("✅ Sengoku particles registered");

        // ✅ Blocking property for vanilla swords
        registerBlocking(Items.DIAMOND_SWORD);
        registerBlocking(Items.NETHERITE_SWORD);
        registerBlocking(Items.STONE_SWORD);
        registerBlocking(Items.WOODEN_SWORD);
        registerBlocking(Items.IRON_SWORD);
        registerBlocking(Items.GOLDEN_SWORD);
        registerBlocking(Items.DIAMOND_AXE);
        registerBlocking(Items.NETHERITE_AXE);
        registerBlocking(Items.STONE_AXE);
        registerBlocking(Items.WOODEN_AXE);
        registerBlocking(Items.IRON_AXE);
        registerBlocking(Items.GOLDEN_AXE);
        registerBlocking(Items.DIAMOND_HOE);
        registerBlocking(Items.NETHERITE_HOE);
        registerBlocking(Items.STONE_HOE);
        registerBlocking(Items.WOODEN_HOE);
        registerBlocking(Items.IRON_HOE);
        registerBlocking(Items.GOLDEN_HOE);

        // ✅ Blocking property for custom weapons
        for (Item odachi : WeaponRegistry.getItemsByType(WeaponType.ODACHI)) registerBlocking(odachi);
        for (Item yari : WeaponRegistry.getItemsByType(WeaponType.YARI)) registerBlocking(yari);
        for (Item naginata : WeaponRegistry.getItemsByType(WeaponType.NAGINATA)) registerBlocking(naginata);
        for (Item tanto : WeaponRegistry.getItemsByType(WeaponType.TANTO)) registerBlocking(tanto);
        for (Item kanabo : WeaponRegistry.getItemsByType(WeaponType.KANABO)) registerBlocking(kanabo);
        for (Item tetsubo : WeaponRegistry.getItemsByType(WeaponType.TETSUBO)) registerBlocking(tetsubo);
    }

    private void registerBlocking(Item item) {
        ItemProperties.register(item, BLOCKING,
            (stack, level, entity, seed) ->
                (entity != null && entity.isUsingItem() && entity.getUseItem() == stack) ? 1.0F : 0.0F
        );
    }

    // ============================================================
    // Spark Particle (flying sparks, falls down, small + quick)
    // ============================================================
    public static class GlowParticle extends TextureSheetParticle {
        private final SpriteSet sprites;

        protected GlowParticle(ClientLevel world, double x, double y, double z,
                               double velocityX, double velocityY, double velocityZ,
                               SpriteSet spriteSet) {
            super(world, x, y, z, velocityX, velocityY, velocityZ);
            this.sprites = spriteSet;

            this.gravity = 0.4F;
            this.lifetime = 15 + this.random.nextInt(5);
            this.scale(0.3F + this.random.nextFloat() * 0.1F);
            this.setSpriteFromAge(spriteSet);

            this.rCol = 1.0F;
            this.gCol = 0.8F + this.random.nextFloat() * 0.2F;
            this.bCol = 0.3F + this.random.nextFloat() * 0.2F;
        }

        @Override
        public void tick() {
            super.tick();
            this.setSpriteFromAge(sprites);
        }

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
        }

        @Override
        public int getLightColor(float partialTick) {
            return 0xF000F0;
        }
    }

    public static class SparkParticleProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public SparkParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel world,
                                       double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ) {
            return new GlowParticle(world, x, y, z, velocityX, velocityY, velocityZ, spriteSet);
        }
    }
}
