package nokunami.floral_warfare.client.render.projectile;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.projectile.ElectricPeaProjectileModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantProjectileRenderer;
import nokunami.floral_warfare.client.render.entity.layers.ElectricArcLayer;
import nokunami.floral_warfare.common.entity.projectile.straight.ElectricPeaProjectile;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWRenderType.noShading;

public class ElectricPeaProjectileRenderer<T extends ElectricPeaProjectile> extends PlantProjectileRenderer<T, ElectricPeaProjectileModel<T>> {
//    public ElectricPeaProjectileModel<T> model;

    public ElectricPeaProjectileRenderer(EntityRendererProvider.Context context) {
        super(context, new ElectricPeaProjectileModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA_PROJECTILE)));
        addLayer(new ElectricArcLayer<>(this));
//        model = ;
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        if (renderProjectile(entity)) {
            poseStack.pushPose();
            poseStack.translate(0, 0.15, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) + 90));

            VertexConsumer core = buffer.getBuffer(noShading(getTextureLocation(entity)));
            model.renderCore(poseStack, core, OverlayTexture.NO_OVERLAY, 1);

            VertexConsumer outline = buffer.getBuffer(noShading(getTextureLocation(entity)));
            poseStack.mulPose(Axis.YP.rotationDegrees(180));
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1F, -1F, -1F);
//            poseStack.translate(0, -0.125, 0);
            model.renderOutline(poseStack, outline, OverlayTexture.NO_OVERLAY, 1);
            model.setupAnim(entity, 0, 0, entity.tickCount + partialTick, entityYaw, 0);

//            new ElectricArcRender(entity.position(), Vec3.ZERO).render(buffer, entityRenderDispatcher.camera, partialTick);

            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.ELECTRIC_PEA_PROJECTILE;
    }
}

