package nokunami.floral_warfare.client.render.projectile;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.projectile.CharredPeaProjectileModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantProjectileRenderer;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import org.jetbrains.annotations.NotNull;

public class CharredPeaProjectileRenderer<T extends PeaProjectile> extends PlantProjectileRenderer<T> {
    public CharredPeaProjectileModel<T> model;
    public CharredPeaProjectileModel<T> outline;

    public CharredPeaProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new CharredPeaProjectileModel<>(context.bakeLayer(FWModelLayers.CHARRED_PEA_PROJECTILE));
        outline = new CharredPeaProjectileModel<>(context.bakeLayer(FWModelLayers.CHARRED_PEA_PROJECTILE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        if (entity.tickCount >= 2 || !(entity.getOwner() == null || entity.getOwner().distanceToSqr(entity) < /*12.25*/6.125)) {
        if (renderProjectile(entity)) {
            poseStack.pushPose();
//            poseStack.mulPose(Axis.YP.rotationDegrees(-45));
//            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
//            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 45));
//            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) - 90));
//            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot())));
//            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot())));
//            poseStack.translate(0, -1.5, 0);
//
//            VertexConsumer normal = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
//            this.model.renderToBuffer(poseStack, normal, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F,1.0F, 1.0F);

            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) + 90));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) + 90));
            VertexConsumer normal = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
            model.renderToBuffer(poseStack, normal, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

            VertexConsumer emissive = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.CHARRED_PEA_PROJECTILE[1]));
            model.renderToBuffer(poseStack, emissive, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
            outline.renderToBuffer(poseStack, emissive, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return FWTextureUtils.CHARRED_PEA_PROJECTILE[0]; }
}