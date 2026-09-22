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
import nokunami.floral_warfare.client.model.projectile.BombkinSeedProjectileModel;
import nokunami.floral_warfare.client.render.entity.PlantProjectileRenderer;
import nokunami.floral_warfare.common.entity.projectile.BombkinSeedProjectile;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;
import static nokunami.floral_warfare.client.render.FWTextureUtils.projectile;

public class BombkinSeedProjectileRenderer<T extends BombkinSeedProjectile> extends PlantProjectileRenderer<T, BombkinSeedProjectileModel<T>> {
//    public ScatterPumpkinSeedProjectileModel<T> model;
//    public BombkinSeedProjectileModel<T> model;

    public BombkinSeedProjectileRenderer(EntityRendererProvider.Context context) {
        super(context, new BombkinSeedProjectileModel<>(context.bakeLayer(FWModelLayers.BOMBKIN_SEED_PROJECTILE)));
//        model = new ScatterPumpkinSeedProjectileModel<>(context.bakeLayer(FWModelLayers.PUMPKAT_SEED_PROJECTILE));
//        model = ;
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0, 0.125, 0);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot())));

        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F,1.0F, 1.0F);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.PUMPKIN_BOMB_FRAG;
        return projectile("bombkin_seed_projectile.png");
    }
}

