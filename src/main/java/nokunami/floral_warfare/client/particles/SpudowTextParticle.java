package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.particles.ParticleGroup;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class SpudowTextParticle extends Particle {

    public SpudowTextParticle(ClientLevel pLevel, double pX, double pY, double pZ) {
        super(pLevel, pX, pY, pZ);
        lifetime = 40;
    }

    // Credits: Retro Damage Indicator : DamageIndicatorParticle#render
    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        MultiBufferSource.BufferSource multiBufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
        Vec3 cameraPos = camera.getPosition();
        double x = (Mth.lerp(partialTicks, this.xo, this.x));
        double y = (Mth.lerp(partialTicks, this.yo, this.y));
        double z = (Mth.lerp(partialTicks, this.zo, this.z));
        PoseStack poseStack = new PoseStack();
        poseStack.pushPose();
        poseStack.translate(x - cameraPos.x, y - cameraPos.y, z - cameraPos.z);
        poseStack.mulPose(camera.rotation());
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));
        int color = 0XFF0000;
        int colorOutline = 0XFFFFFF;
        Component text = Component.translatable("particle.floral_warfare.potato_mine_spudow").withStyle(ChatFormatting.BOLD);
        float f = (-Minecraft.getInstance().font.width(text));
        poseStack.translate(0.0F, -2.0F, 0.0F);
        poseStack.scale(0.05f, 0.05f, 0.05f);
        Minecraft.getInstance().font.drawInBatch8xOutline(text.getVisualOrderText(), f/2, 0, color, colorOutline, poseStack.last().pose(), multiBufferSource, LightTexture.FULL_BRIGHT);
        multiBufferSource.endBatch();
        poseStack.popPose();
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.CUSTOM;
    }

    @Override
    public @NotNull Optional<ParticleGroup> getParticleGroup() {
        return Optional.of(new ParticleGroup(1000));
    }

    public static class SpudowParticle extends NoRenderParticle {
        private final ParticleEngine engine;

        protected SpudowParticle(ClientLevel level, double pX, double pY, double pZ, ParticleEngine engine) {
            super(level, pX, pY, pZ);
            this.engine = engine;
            lifetime = 1;
        }

        @Override
        public void tick() {
            super.tick();
            engine.add(new SpudowTextParticle(level, x, y, z));
        }

        @OnlyIn(Dist.CLIENT)
        public static class Provider implements ParticleProvider<SimpleParticleType> {
            public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
                return new SpudowParticle(level, pX, pY, pZ, Minecraft.getInstance().particleEngine);
            }
        }
    }
}
