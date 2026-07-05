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
import net.minecraft.world.item.alchemy.PotionUtils;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.projectile.PeaOutlineProjectileModel;
import nokunami.floral_warfare.client.model.projectile.PeaProjectileModel;
import nokunami.floral_warfare.client.model.projectile.WaterDropletModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantProjectileRenderer;
import nokunami.floral_warfare.common.entity.projectile.WaterDroplet;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.core.object.Color;

import static nokunami.floral_warfare.FloralWarfare.id;

public class WaterDropletRenderer<T extends WaterDroplet> extends EntityRenderer<T> {
    public WaterDropletModel<T> model;

    public WaterDropletRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new WaterDropletModel<>(context.bakeLayer(FWModelLayers.WATER_DROPLET));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        if (entity.tickCount >= 2 || !(entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
//            poseStack.translate(0, 0.15, 0);
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot()) + 90));
            VertexConsumer texture = buffer.getBuffer(FWRenderType.itemEntityTranslucentCull(getTextureLocation(entity)));
            int color = PotionUtils.getColor(entity.getPotion());
            float r = (float) ((color >> 16) & 0xFF) / 256;
            float g = (float) ((color >> 8) & 0xFF) / 256;
            float b = (float) (color & 0xFF) / 256;
            model.renderToBuffer(poseStack, texture, packedLight, OverlayTexture.NO_OVERLAY, r, g, b, 0.5F);

            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return id("textures/entity/projectile/water_droplet.png"); }
}