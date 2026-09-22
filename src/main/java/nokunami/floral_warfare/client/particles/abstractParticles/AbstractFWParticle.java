package nokunami.floral_warfare.client.particles.abstractParticles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.Easing;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

import static java.lang.Math.max;
import static java.lang.Math.min;
import static net.minecraft.client.particle.ParticleRenderType.PARTICLE_SHEET_OPAQUE;

//TODO set up a base particle class to extend off of...
public class AbstractFWParticle extends TextureSheetParticle {
    private ParticleRenderType renderType = PARTICLE_SHEET_OPAQUE;
    private boolean shouldCull = false;
    private boolean ageSprite = true;
    private final SpriteSet sprites;
    protected int ageO;
    private particleKeyframe[] fadePoints;
    private particleKeyframe[] scalePoints;
    private particleKeyframe[] rollPoints;

    private boolean overrideLight = false;
    private int light = 0;

    public AbstractFWParticle(ClientLevel level, double pX, double pY, double pZ, SpriteSet spriteSet) {
        super(level, pX, pY, pZ);
        if (spriteSet != null) {
            sprites = spriteSet;
            if (ageSprite) setSpriteFromAge(sprites);
        } else sprites = null;
    }

    public AbstractFWParticle(ClientLevel level, double pX, double pY, double pZ, double xSpeed, double ySpeed, double zSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ, xSpeed, ySpeed, zSpeed);
        if (spriteSet != null) {
            sprites = spriteSet;
            if (ageSprite) setSpriteFromAge(sprites);
        } else sprites = null;
    }

    @Override
    public void tick() {
        ageTick();
        positionTick();
        rollTick();
    }

    public void ageTick() {
        ageO = age;
        if (age++ >= lifetime)
            remove();
        if (ageSprite && sprites != null)
            setSpriteFromAge(sprites);
    }

    public void positionTick() {
        xo = x;
        yo = y;
        zo = z;

        yd -= 0.04D * gravity;
        move(xd, yd, zd);
        if (speedUpWhenYMotionIsBlocked && y == yo) {
            xd *= 1.1D;
            zd *= 1.1D;
        }

        xd *= friction;
        yd *= friction;
        zd *= friction;
        if (onGround) {
            xd *= 0.7F;
            zd *= 0.7F;
        }
    }

    public void rollTick() { oRoll = roll; }

    @Override
    public void render(@NotNull VertexConsumer consumer, @NotNull Camera camera, float partialTicks) {
        renderParticle(consumer, camera, partialTicks, q -> {});
    }

    protected void renderParticle(VertexConsumer consumer, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        Vec3 vec3 = camera.getPosition();
        float f = (float)(Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float)(Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float)(Mth.lerp(partialTick, zo, z) - vec3.z());
        Quaternionf quaternionf;
        if (roll == 0) {
            quaternionf = camera.rotation();
        } else {
            quaternionf = new Quaternionf(camera.rotation());
            quaternionf.rotateZ(Mth.lerp(partialTick, oRoll, roll));
        }

        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1, -1, 0), new Vector3f(-1, 1, 0), new Vector3f(1, 1, 0), new Vector3f(1, -1, 0)};
        float f3 = getQuadSize(partialTick);

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.rotate(quaternionf);
            vector3f.mul(f3);
            vector3f.add(f, f1, f2);
        }

        float f6 = getU0();
        float f7 = getU1();
        float f4 = getV0();
        float f5 = getV1();
        float alpha = getAlpha(partialTick);
        int light = getLightColor(partialTick);
        vertex(consumer, avector3f[0], f7, f5, alpha, light);
        vertex(consumer, avector3f[1], f7, f4, alpha, light);
        vertex(consumer, avector3f[2], f6, f4, alpha, light);
        vertex(consumer, avector3f[3], f6, f5, alpha, light);
    }

    protected void vertex(VertexConsumer consumer, Vector3f vector3f, float pU, float pV, float alpha, int packedLight) {
        consumer.vertex(vector3f.x(), vector3f.y(), vector3f.z()).uv(pU, pV).color(rCol, gCol, bCol, alpha).uv2(packedLight).endVertex();
    }

    public float getAlpha(float partialTick) {
        float time = (float) age / lifetime;
        float timeO = (float) ageO / lifetime;
        float fade = interpolate(time, fadePoints);
        float fadeO = interpolate(timeO, fadePoints);
        float finalScale = Mth.lerp(partialTick, fadeO, fade);
        return Mth.clamp(finalScale, 0, 1);
    }

    @Override
    public float getQuadSize(float partialTick) {
        float time = (float) age / lifetime;
        float timeO = (float) ageO / lifetime;
        float base = quadSize;
        float scale = interpolate(time, scalePoints);
        float scaleO = interpolate(timeO, scalePoints);
        float finalScale = Mth.lerp(partialTick, scaleO, scale);
        return base * Mth.clamp(finalScale, 0, 1);
    }

//    public float getRoll(float partialTick) {
//        oRoll = roll;
//        float time = (float) age / lifetime;
//        float timeO = (float) ageO / lifetime;
//        float r = interpolate(time, rollPoints);
//        float rO = interpolate(timeO, rollPoints);
//        float finalScale = Mth.lerp(partialTick, rO, r);
//        return Mth.clamp(finalScale, 0, 1);
//    }

    @Override
    protected int getLightColor(float pPartialTick) {
        return overrideLight ? light : super.getLightColor(pPartialTick);
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return renderType; }
    public void setRenderType(ParticleRenderType type) { renderType = type; }

    @Override public boolean shouldCull() { return shouldCull; }
    public void setShouldCull(boolean cull) { shouldCull = cull; }

    public void ageSprite(boolean b) {
        ageSprite = b;
        if (!b && sprites != null) pickSprite(sprites);
    }
    
//    public void setFadeIn(double percent, Easing easing) {
//        fadeInPercent = (float) Mth.clamp(percent, 0 ,1);
//        fadeInEasing = easing;
//    }
//    public void setFadeOut(double percent, Easing easing) {
//        fadeOutPercent = (float) Mth.clamp(1 - percent, 0, 1);
//        fadeOutEasing = easing;
//    }
//
//    public void setScaleIn(double percent, Easing easing) {
//        scaleInPercent = (float) Mth.clamp(percent, 0 ,1);
//        scaleInEasing = easing;
//    }
//    public void setScaleOut(double percent, Easing easing) {
//        scaleOutPercent = (float) Mth.clamp(1 - percent, 0, 1);
//        scaleOutEasing = easing;
//    }

    public void addFadePoints(particleKeyframe... points) { fadePoints = points; }
    public void addScalePoints(particleKeyframe... points) { scalePoints = points; }
    public void addRollPoints(particleKeyframe... points) { rollPoints = points; }

    public void fullBright() { setLight(15728880); }
    public void setLight(int lightLevel) {
        overrideLight = true; light = lightLevel;
    }

    protected float interpolate(double time, particleKeyframe[] points) {
        if (points == null || points.length == 0) return 1;
        if (time <= points[0].time) {
            return (float) points[0].value;
        }
        if (time >= points[points.length - 1].time) {
            return (float) points[points.length - 1].value;
        }

        for (int i = 0; i < points.length - 1; i++) {
            var p1 = points[i];
            var p2 = points[i + 1];

            if (p2 == null /*|| p2.step*/) return (float) points[points.length - 1].value;

            if (time >= p1.time && time <= p2.time) {
                return (float) p1.easing.apply(Mth.lerp(time, p1.value, p2.value));
            }
        }
        return 1;
    }

    public static class particleKeyframe {
        double time;
        double value;
//        boolean step;
        Easing easing;

//        public particleKeyframe(double t, double v) { this(t, v, false, Easing.easeInOutSine); }
//        public particleKeyframe(double t, double v, Easing e) { this(t, v, false, e); }
//        public particleKeyframe(double t, double v, boolean s) { this(t, v, s, Easing.easeInOutSine); }
//        public particleKeyframe(double t, double v, boolean s, Easing e) { time = t; value = v; step = s; easing = e; }

//        public particleKeyframe(double t, double v) { this(t, v, false, Easing.easeInOutSine); }
        public particleKeyframe(double t, double v) { this(t, v, Easing.easeInOutSine); }
        public particleKeyframe(double t, double v, Easing e) { time = t; value = v; easing = e; }

        public static particleKeyframe zero() { return new particleKeyframe(0, 0); }
        public static particleKeyframe zero(Easing easing) { return new particleKeyframe(0, 0, easing); }
    }
}