package nokunami.floral_warfare.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.ForgeHooksClient;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import static nokunami.floral_warfare.client.render.FWTextureUtils.defaultPlant;

public abstract class PlantRenderer<T extends AbstractPlant, M extends EntityModel<T>> extends MobRenderer<T, M> {

    public PlantRenderer(EntityRendererProvider.Context context, M model, float shadow) {
        super(context, model, shadow);
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        renderDeathTick(entity, poseStack, buffer, packedLight);
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return defaultPlant(entity); }

    @Override
    protected float getWhiteOverlayProgress(@NotNull T livingEntity, float pPartialTicks) {
        return super.getWhiteOverlayProgress(livingEntity, pPartialTicks);
    }

    @Override protected float getFlipDegrees(@NotNull T plant) { return 0; }

    @Override protected boolean isShaking(@NotNull T plant) { return plant.canVisuallyShake() && (plant.isShaking() || super.isShaking(plant)); }

    protected void renderDeathTick(T entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        Component deathTickDisplay = Component.literal(String.valueOf((entity.getSwoonTime()/20)));
        double d0 = entityRenderDispatcher.distanceToSqr(entity);

        if (!entity.isPotted()) {
//            if (ForgeHooksClient.isNameplateInRenderDistance(entity, d0) && !entity.isPlantAlive() && entity.getSwoonTime() > 0 && entity.isTamed()) {
            if (ForgeHooksClient.isNameplateInRenderDistance(entity, d0) && entity.showSwoonTick()) {
                boolean flag = !entity.isDiscrete();
                float f = entity.getNameTagOffsetY();
                if (entity.hasCustomName() && shouldShowName(entity)) f += 0.3F;

                poseStack.pushPose();
                poseStack.translate(0.0F, f, 0.0F);
                poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
                poseStack.scale(-0.025F, -0.025F, 0.025F);
                Matrix4f matrix4f = poseStack.last().pose();
                float f1 = Minecraft.getInstance().options.getBackgroundOpacity(0.25F);
                int j = (int) (f1 * 255.0F) << 24;
                Font font = getFont();
                float f2 = (float) (-font.width(deathTickDisplay) / 2);
                font.drawInBatch(deathTickDisplay, f2, 0, 553648127, false, matrix4f, buffer, flag ? Font.DisplayMode.SEE_THROUGH : Font.DisplayMode.NORMAL, j, packedLight);
                if (flag)
                    font.drawInBatch(deathTickDisplay, f2, 0, -1, false, matrix4f, buffer, Font.DisplayMode.NORMAL, 0, packedLight);
                poseStack.popPose();
            }
        }
    }
}
