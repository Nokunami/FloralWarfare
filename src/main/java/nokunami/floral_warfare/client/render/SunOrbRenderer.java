package nokunami.floral_warfare.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

public class SunOrbRenderer<T extends AbstractSunOrb> extends EntityRenderer<T> {
    private final ItemRenderer itemRenderer;
    private final SunOrbModel<?> model;
    private final SunOrbModel<?> modelEmissive;

    public SunOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
//        this.shadowRadius = 0.15F;
//        this.shadowStrength = 0.5F;
        this.itemRenderer = context.getItemRenderer();
        model = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB));
        modelEmissive = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB_EMISSIVE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        twoDeeRenderer(entity, poseStack, buffer);
//        threeDeeRenderer(entity, partialTick, poseStack, buffer);
        modelRenderer(entity, partialTick, poseStack, buffer);
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }
    
    private void twoDeeRenderer(T entity, PoseStack poseStack, @NotNull MultiBufferSource buffer) {
        poseStack.pushPose();
        poseStack.translate(0, 0.375, 0);
        poseStack.scale(0.75F, 0.75F, 0.75F);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        ItemStack itemStack = new ItemStack(FWItems.SUN.get());
        itemRenderer.renderStatic(itemStack, ItemDisplayContext.FIXED, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
        poseStack.popPose();
    }
    
    private void threeDeeRenderer(T entity, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer) {
        poseStack.pushPose();
        poseStack.translate(0, 0.5, 0);
//        poseStack.scale(0.75F, 0.75F, 0.75F);
//        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        float f1 = ((float) entity.tickCount + partialTick) * 3.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f1));
        ItemStack itemStack = new ItemStack(FWItems.SUN.get());
        itemRenderer.renderStatic(itemStack, ItemDisplayContext.HEAD, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
        poseStack.popPose();
    }

    private void modelRenderer(T entity, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer) {
        poseStack.pushPose();
        poseStack.translate(0, 0.5, 0);
//        poseStack.scale(0.75F, 0.75F, 0.75F);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        float f1 = ((float) entity.tickCount + partialTick) * 3.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f1));
//        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
        VertexConsumer consumer = buffer.getBuffer(FWRenderType.eyesNoAlpha(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, consumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(0, 0.5, 0);
        float f2 = ((float) entity.tickCount + partialTick) * 9.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f2));
        poseStack.mulPose(Axis.YP.rotationDegrees(180));
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.scale(-1.5F, -1.5F, -1.5F);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.eyesNoAlpha(FWTextureUtils.SUN_ORB[1]));
        model.renderToBuffer(poseStack, vertexconsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull AbstractSunOrb pEntity) {
        return FWTextureUtils.SUN_ORB[0];
    }
}
