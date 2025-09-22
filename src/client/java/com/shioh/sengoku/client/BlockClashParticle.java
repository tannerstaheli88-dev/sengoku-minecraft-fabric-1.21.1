package com.shioh.sengoku.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class BlockClashParticle extends TextureSheetParticle {
    private final SpriteSet sprites;

    // base offsets
    private static final double FORWARD_OFFSET = 2.0D;
    private static final double VERTICAL_OFFSET = 0.0D;

    // randomized offsets per particle
    private final double sideOffset;
    private final double verticalOffset;

    protected BlockClashParticle(ClientLevel world, double x, double y, double z,
                                 double vx, double vy, double vz, SpriteSet sprites) {
        super(world, x, y, z, vx, vy, vz);
        this.sprites = sprites;

        this.lifetime = 8;
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.quadSize = 1.2F;
        this.setSpriteFromAge(sprites);

        this.rCol = 1.0F;
        this.gCol = 1.0F;
        this.bCol = 1.0F;

        // small random offsets
        this.sideOffset = (Math.random() - 0.5D) * 0.6D;    // ±0.3 blocks sideways
        this.verticalOffset = (Math.random() - 0.5D) * 0.6D; // ±0.3 blocks up/down
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(sprites);

        // Force particle to appear in front of player with randomized offsets
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            Vec3 eyePos = player.getEyePosition(1.0F);
            Vec3 look = player.getLookAngle().normalize();

            // right vector = cross product of look and up
            Vec3 right = look.cross(new Vec3(0, 1, 0)).normalize();

            double px = eyePos.x + look.x * FORWARD_OFFSET + right.x * sideOffset;
            double py = eyePos.y + look.y * FORWARD_OFFSET + verticalOffset;
            double pz = eyePos.z + look.z * FORWARD_OFFSET + right.z * sideOffset;

            this.setPos(px, py, pz);
        }
    }

    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
        super.render(buffer, renderInfo, partialTicks);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @Override
    public int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    public static class Provider implements net.minecraft.client.particle.ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel world,
                                       double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new BlockClashParticle(world, x, y, z, vx, vy, vz, this.sprites);
        }
    }
}
