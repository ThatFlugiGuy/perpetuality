package net.flugi.perpetuality.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.block.custom.PotBlock;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;


@Environment(EnvType.CLIENT)
public class BoilingWaterParticle extends SingleQuadParticle {
    BoilingWaterParticle(ClientLevel clientWorld, double d, double e, double f, double g, double h, double i, TextureAtlasSprite sprite) {
        super(clientWorld, d, e, f, sprite);
        this.gravity = -0.025F;
        this.friction = 0.85F;
        this.setSize(0.02F*0, 0.02F*0);
        this.quadSize = this.quadSize * (this.random.nextFloat() * 0.25F + 0.2F);
        this.xd = 0;
        this.yd = (h + (this.random.nextFloat()))*0.2f;
        this.zd = 0;
        this.lifetime = (int)(20.0 / (this.random.nextFloat() * 0.8 + 0.2));
    }

    @Override
    public void tick() {
        BlockPos pos = BlockPos.containing(this.x, this.y, this.z);
        super.tick();
        if (!this.removed && (this.y-pos.getY()>=10.75/16f|| this.level.getBlockState(pos).getBlock()!=ModBlocks.CROCKPOT_BLOCK || this.level.getBlockState(pos).getValue(PotBlock.LEVEL)>0)) {
            this.remove();
        }
    }

    @Override
    public SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.OPAQUE;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteProvider;

        public Factory(SpriteSet spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        public Particle createParticle(
                SimpleParticleType simpleParticleType, ClientLevel clientWorld, double d, double e, double f, double g, double h, double i, RandomSource random
        ) {
            return new BoilingWaterParticle(clientWorld, d, e, f, g, h, i, this.spriteProvider.get(random));
        }
    }
}