package nokunami.floral_warfare.client.render.projectile;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.projectile.ScatterPumpkinProjectileModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.projectile.ScatterPumpkinBombProjectile;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ScatterPumpkinProjectileRenderer<T extends ScatterPumpkinBombProjectile> extends EntityRenderer<T> {
    public ScatterPumpkinProjectileModel<T> model;
    private static final float SIN_45 = (float)Math.sin((Math.PI / 4D));

    public ScatterPumpkinProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new ScatterPumpkinProjectileModel<>(context.bakeLayer(FWModelLayers.PUMPKAT_PROJECTILE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        if (entity.tickCount >= 3 || !(entity.getOwner() == null || entity.getOwner().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
            float f = getY(entity, partialTick);
            float f1 = ((float) entity.tickCount + partialTick) * 12.0F;
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot())));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) - 90));

//        poseStack.mulPose(Axis.XP.rotationDegrees(f1));
            poseStack.mulPose(Axis.YP.rotationDegrees(f1));
//        poseStack.mulPose(Axis.ZP.rotationDegrees(f1));
//        poseStack.translate(0, 1.5F + f / 2.0F, 0);
//        poseStack.translate(1.5F + f / 2.0F, 1.5F + f / 2.0F, 1.5F + f / 2.0F);
//        poseStack.mulPose((new Quaternionf()).setAngleAxis(((float)Math.PI / 3F), SIN_45, 0.0F, SIN_45));

            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
            this.model.renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F,1.0F, 1.0F);
            int i = getOverlayCoords(this.getWhiteOverlayProgress(entity, partialTick));
            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    public static float getY(ScatterPumpkinBombProjectile pEndCrystal, float pPartialTick) {
        float f = (float)pEndCrystal.tickCount + pPartialTick;
        float f1 = Mth.sin(f * 0.2F) / 2.0F + 0.5F;
        f1 = (f1 * f1 + f1) * 0.4F;
        return f1 - 1.4F;
    }

    protected void scale(ScatterPumpkinBombProjectile bomb, PoseStack poseStack, float partialTickTime) {
        float f = bomb.getSwelling(partialTickTime);
        float f1 = 1.0F + Mth.sin(f * 100.0F) * f * 0.01F;
        f = Mth.clamp(f, 0.0F, 1.0F);
        f *= f;
        f *= f;
        float f2 = (1.0F + f * 0.4F) * f1;
        float f3 = (1.0F + f * 0.1F) / f1;
        poseStack.scale(f2, f3, f2);
    }

    protected float getWhiteOverlayProgress(ScatterPumpkinBombProjectile bomb, float partialTicks) {
        float f = bomb.getSwelling(partialTicks);
        return (int)(f * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(f, 0.5F, 1.0F);
    }

    public static int getOverlayCoords(float pU) {
        return OverlayTexture.pack(OverlayTexture.u(pU), 10);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.PUMPKIN_BOMB;
    }
}

