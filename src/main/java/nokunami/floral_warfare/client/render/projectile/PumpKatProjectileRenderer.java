package nokunami.floral_warfare.client.render.projectile;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.projectile.PumpKatProjectileModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.projectile.PumpkinBombProjectile;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class PumpKatProjectileRenderer<T extends PumpkinBombProjectile> extends EntityRenderer<T> {
    public PumpKatProjectileModel<T> model;
    private static final float SIN_45 = (float)Math.sin((Math.PI / 4D));

    public PumpKatProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new PumpKatProjectileModel<>(context.bakeLayer(FWModelLayers.PUMPKAT_PROJECTILE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        if (entity.tickCount >= 3 || !(entity.getOwner() == null || entity.getOwner().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
            float f = getY(entity, partialTick);
            float f1 = ((float) entity.tickCount + partialTick) * 12.0F;
//        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90.0F));
//        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot())));

//        poseStack.mulPose(Axis.XP.rotationDegrees(f1));
            poseStack.mulPose(Axis.YP.rotationDegrees(f1));
//        poseStack.mulPose(Axis.ZP.rotationDegrees(f1));
//        poseStack.translate(0, 1.5F + f / 2.0F, 0);
//        poseStack.translate(1.5F + f / 2.0F, 1.5F + f / 2.0F, 1.5F + f / 2.0F);
//        poseStack.mulPose((new Quaternionf()).setAngleAxis(((float)Math.PI / 3F), SIN_45, 0.0F, SIN_45));

            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
            this.model.renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F,1.0F, 1.0F);
            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    @Override
    public boolean shouldRender(T pLivingEntity, Frustum pCamera, double pCamX, double pCamY, double pCamZ) {
        return super.shouldRender(pLivingEntity, pCamera, pCamX, pCamY, pCamZ);
    }

    public static float getY(PumpkinBombProjectile pEndCrystal, float pPartialTick) {
        float f = (float)pEndCrystal.tickCount + pPartialTick;
        float f1 = Mth.sin(f * 0.2F) / 2.0F + 0.5F;
        f1 = (f1 * f1 + f1) * 0.4F;
        return f1 - 1.4F;
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.PUMPKAT;
    }
}

