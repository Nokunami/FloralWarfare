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
import nokunami.floral_warfare.client.model.projectile.PeaOutlineProjectileModel;
import nokunami.floral_warfare.client.model.projectile.PeaProjectileModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantProjectileRenderer;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import org.jetbrains.annotations.NotNull;

public class FrozenPeaProjectileRenderer<T extends PeaProjectile> extends PlantProjectileRenderer<T, PeaProjectileModel<T>> {
//    public PeaProjectileModel<T> model;
    public PeaOutlineProjectileModel<T> modelOutline;

    public FrozenPeaProjectileRenderer(EntityRendererProvider.Context context) {
        super(context, new PeaProjectileModel<>(context.bakeLayer(FWModelLayers.PEA_PROJECTILE)));
//        model = ;
        modelOutline = new PeaOutlineProjectileModel<>(context.bakeLayer(FWModelLayers.PEA_PROJECTILE_OUTLINE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        if (renderProjectile(entity)) {
            poseStack.pushPose();
            poseStack.translate(0, 0.15, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) + 90));
            VertexConsumer texture = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
            if (entity.getPeaType() < -1)
                modelOutline.renderToBuffer(poseStack, texture, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            else {
                model.renderToBuffer(poseStack, texture, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            }

            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return entity.getPeaType() < -1 ? FWTextureUtils.ICE_PEA_PROJECTILE : FWTextureUtils.SNOW_PEA_PROJECTILE;
    }
}