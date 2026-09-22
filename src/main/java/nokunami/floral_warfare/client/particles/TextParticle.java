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

public class TextParticle extends Particle {
    private final String translation;
    private final int textColor;
    private final int outlineColor;

    public TextParticle(ClientLevel pLevel, double pX, double pY, double pZ, String string, int color1, int color2) {
        super(pLevel, pX, pY, pZ);
        translation = string;
        textColor = color1;
        outlineColor = color2;
        lifetime = 40;
    }

    // Credits: Retro Damage Indicator : DamageIndicatorParticle#render
    @Override
    public void render(@NotNull VertexConsumer consumer, Camera camera, float partialTicks) {
        MultiBufferSource.BufferSource multiBufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
        Vec3 cameraPos = camera.getPosition();
        double pX = (Mth.lerp(partialTicks, xo, x));
        double pY = (Mth.lerp(partialTicks, yo, y));
        double pZ = (Mth.lerp(partialTicks, zo, z));
        PoseStack poseStack = new PoseStack();
        poseStack.pushPose();
        poseStack.translate(pX - cameraPos.x, pY - cameraPos.y, pZ - cameraPos.z);
        poseStack.mulPose(camera.rotation());
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));
        Component text = Component.translatable(translation).withStyle(ChatFormatting.BOLD);
        float f = (-Minecraft.getInstance().font.width(text));
//        poseStack.translate(0, 0, 0);
        poseStack.scale(0.05f, 0.05f, 0.05f);
        Minecraft.getInstance().font.drawInBatch8xOutline(text.getVisualOrderText(), f/2, 0, textColor, outlineColor, poseStack.last().pose(), multiBufferSource, LightTexture.FULL_BRIGHT);
        multiBufferSource.endBatch();
        poseStack.popPose();
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.CUSTOM; }

    @Override public @NotNull Optional<ParticleGroup> getParticleGroup() { return Optional.of(new ParticleGroup(1000)); }

    public static class TextParticleRenderer extends NoRenderParticle {
        private final ParticleEngine engine;
        private final Particle particle;

        protected TextParticleRenderer(ClientLevel level, double pX, double pY, double pZ, ParticleEngine particleEngine, Particle textParticle) {
            super(level, pX, pY, pZ);
            engine = particleEngine;
            particle = textParticle;
            lifetime = 0;
        }

        @Override
        public void tick() {
            engine.add(particle);
            remove();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        String translationString;
        int textColor;
        int outlineColor;
        public Provider(String translation, int color1, int color2) {
            translationString = translation;
            textColor = color1;
            outlineColor = color2;
        }
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new TextParticle(level, pX, pY, pZ, translationString, textColor, outlineColor);
        }
    }

    @OnlyIn(Dist.CLIENT) public static class SpudowProvider extends Provider { public SpudowProvider() { super("particle.floral_warfare.potato_mine_spudow", 0XFF0000, 0XFFFFFF); } }
}