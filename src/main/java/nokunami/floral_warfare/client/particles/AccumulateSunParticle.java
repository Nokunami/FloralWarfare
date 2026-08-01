package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.MathFunc;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@OnlyIn(Dist.CLIENT)
public class AccumulateSunParticle extends HugeExplosionParticle {
    private final SpriteSet sprites;
    int ageO;

    public AccumulateSunParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pQuadSizeMultiplier, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, pQuadSizeMultiplier, spriteSet);
        lifetime = 10;
        quadSize = 1;
        sprites = spriteSet;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public void render(VertexConsumer pBuffer, Camera pRenderInfo, float partialTicks) {
        super.render(pBuffer, pRenderInfo, partialTicks);
//        float s = (float) age / lifetime;
//        float sO = (float) ageO / lifetime;
//        float qs = Mth.lerp(partialTicks, sO, s);
////        s = MathFunc.Easing.easeOutExpo.apply(s);
//        qs = MathFunc.Easing.easeOutExpo.apply(qs);
//        quadSize *= qs;

//        Vec3 vec3 = pRenderInfo.getPosition();
//        float f = (float)(Mth.lerp(partialTicks, this.xo, this.x) - vec3.x());
//        float f1 = (float)(Mth.lerp(partialTicks, this.yo, this.y) - vec3.y());
//        float f2 = (float)(Mth.lerp(partialTicks, this.zo, this.z) - vec3.z());
//        Quaternionf quaternionf;
//        if (this.roll == 0.0F) {
//            quaternionf = pRenderInfo.rotation();
//        } else {
//            quaternionf = new Quaternionf(pRenderInfo.rotation());
//            quaternionf.rotateZ(Mth.lerp(partialTicks, this.oRoll, this.roll));
//        }
//
//        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};
//        float f3 = this.getQuadSize(partialTicks);
//
//        for(int i = 0; i < 4; ++i) {
//            Vector3f vector3f = avector3f[i];
//            vector3f.rotate(quaternionf);
//            vector3f.mul(f3);
//            vector3f.add(f, f1, f2);
//        }
//
//        float f6 = this.getU0();
//        float f7 = this.getU1();
//        float f4 = this.getV0();
//        float f5 = this.getV1();
//        int j = this.getLightColor(partialTicks);
//        pBuffer.vertex((double)avector3f[0].x(), (double)avector3f[0].y(), (double)avector3f[0].z()).uv(f7, f5).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
//        pBuffer.vertex((double)avector3f[1].x(), (double)avector3f[1].y(), (double)avector3f[1].z()).uv(f7, f4).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
//        pBuffer.vertex((double)avector3f[2].x(), (double)avector3f[2].y(), (double)avector3f[2].z()).uv(f6, f4).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
//        pBuffer.vertex((double)avector3f[3].x(), (double)avector3f[3].y(), (double)avector3f[3].z()).uv(f6, f5).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();

    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (age++ >= this.lifetime) {
            remove();
        } else {
            setSpriteFromAge(this.sprites);
        }
        ageO = age;
        int limit = 5;
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        float a = (ageTime / life);
        alpha = 1 - a;
//        quadSize += 0.05F;
//        float s = (float) Math.min(age, lifetime) / lifetime;
//        s = MathFunc.Easing.easeOutExpo.apply(s);
//        quadSize = s;
    }

    @Override
    public float getQuadSize(float partialTick) {
        var a = super.getQuadSize(partialTick);
//        var halfLife = lifetime / 2;
//        var s = age < halfLife ?  Math.pow((age + a) / (halfLife), 0.1F) : Math.pow(1-((age + a - (halfLife)) / (lifetime - halfLife)), 1F);
//        float s = (float) Math.min(age, lifetime) / lifetime;
//        s = MathFunc.Easing.easeOutExpo.apply(s);
//        return (float) (quadSize * s);

        float s = (float) age / lifetime;
        float sO = (float) ageO / lifetime;
        float qs = Mth.lerp(partialTick, sO, s);
//        s = MathFunc.Easing.easeOutExpo.apply(s);
        qs = MathFunc.Easing.easeOutExpo.apply(qs);
        return quadSize * qs;
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            AccumulateSunParticle particle = new AccumulateSunParticle(pLevel, pX, pY, pZ, pXSpeed, sprites);
            particle.setAlpha(1);
            particle.rCol = 1;
            particle.gCol = 1;
            particle.bCol = 1;
            return particle;
        }
    }
}
