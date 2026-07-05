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

public class DropletSpellParticle extends TextureSheetParticle {
    private static final RandomSource RANDOM = RandomSource.create();
    private final SpriteSet sprites;

    public DropletSpellParticle(DropletEffectParticleOption option, ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        this(option.getRed(), option.getGreen(), option.getBlue(), option.getLifeTime(), option.getPower(), level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
    }

    public DropletSpellParticle(DropletSpellParticleOption option, ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        this(option.getRed(), option.getGreen(), option.getBlue(), option.getLifeTime(), option.getPower(), level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
    }

    public DropletSpellParticle(float r, float g, float b, int time, float power, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, 0.5D - RANDOM.nextDouble(), pYSpeed, 0.5D - RANDOM.nextDouble());
        friction = 0.96F;
        gravity = -0.1F;
        speedUpWhenYMotionIsBlocked = true;
        sprites = spriteSet;
        yd *= 0.2F;
        if (pXSpeed == 0.0D && pZSpeed == 0.0D) {
            xd *= 0.1;
            zd *= 0.1;
        }
        setColor(r, g, b);
        quadSize *= 0.75F;
        lifetime = time;
        hasPhysics = false;
        setSpriteFromAge(spriteSet);
        if (isCloseToScopingPlayer()) setAlpha(0);
        setPower(power);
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

    @OnlyIn(Dist.CLIENT)
    public static class InstantProvider implements ParticleProvider<DropletSpellParticleOption> {
        private final SpriteSet spriteSet;

        public InstantProvider(SpriteSet sprites) { spriteSet = sprites; }

        @Override
        public @Nullable Particle createParticle(@NotNull DropletSpellParticleOption option, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DropletSpellParticle(option, level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<DropletEffectParticleOption> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet sprites) { spriteSet = sprites; }

        @Override
        public @Nullable Particle createParticle(@NotNull DropletEffectParticleOption option, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DropletSpellParticle(option, level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
        }
    }
}