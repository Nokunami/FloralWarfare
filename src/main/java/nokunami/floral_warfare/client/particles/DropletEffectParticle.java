package nokunami.floral_warfare.client.particles;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DropletEffectParticle extends TextureSheetParticle {
    private static final RandomSource RANDOM = RandomSource.create();
    private final SpriteSet sprites;

    public DropletEffectParticle(DropletEffectParticleOption option, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet pSprites) {
        super(pLevel, pX, pY, pZ, 0.5D - RANDOM.nextDouble(), pYSpeed, 0.5D - RANDOM.nextDouble());
        friction = 0.96F;
        gravity = -0.1F;
        speedUpWhenYMotionIsBlocked = true;
        sprites = pSprites;
        yd *= 0.2F;
        if (pXSpeed == 0.0D && pZSpeed == 0.0D) {
            xd *= 0.1;
            zd *= 0.1;
        }
        setColor(option.getRed(), option.getGreen(), option.getBlue());
        quadSize *= 0.75F;
        lifetime = option.getLifeTime();
        hasPhysics = false;
        setSpriteFromAge(pSprites);
        if (isCloseToScopingPlayer()) setAlpha(0);
        setPower(option.getPower());
    }

    public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    public void tick() {
        super.tick();
        setSpriteFromAge(sprites);
        if (isCloseToScopingPlayer()) setAlpha(0);
        else setAlpha(Mth.lerp(0.05F, alpha, 1));
    }

    private boolean isCloseToScopingPlayer() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer localplayer = minecraft.player;
        return localplayer != null && localplayer.getEyePosition().distanceToSqr(x, y, z) <= 9 && minecraft.options.getCameraType().isFirstPerson() && localplayer.isScoping();
    }

//    @OnlyIn(Dist.CLIENT)
//    public static class AmbientMobProvider implements ParticleProvider<SimpleParticleType> {
//        private final SpriteSet sprite;
//
//        public AmbientMobProvider(SpriteSet pSprites) {
//            this.sprite = pSprites;
//        }
//
//        public Particle createParticle(SimpleParticleType pType, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
//            Particle particle = new DropletSpellParticle(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, this.sprite);
//            particle.setAlpha(0.15F);
//            particle.setColor((float)pXSpeed, (float)pYSpeed, (float)pZSpeed);
//            return particle;
//        }
//    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<DropletEffectParticleOption> {
        private final SpriteSet sprite;

        public Provider(SpriteSet pSprites) { this.sprite = pSprites; }

        @Override
        public @Nullable Particle createParticle(@NotNull DropletEffectParticleOption option, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DropletEffectParticle(option, level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
        }
    }
}