package nokunami.floral_warfare.client.render.plants.doomShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.DoomShroomModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.bombard.DoomShroom;
import org.jetbrains.annotations.NotNull;

public class DoomShroomRenderer<T extends DoomShroom> extends PlantRenderer<T, DoomShroomModel<T>> {

    public DoomShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new DoomShroomModel<>(context.bakeLayer(FWModelLayers.DOOM_SHROOM)), 0.5F);
        addLayer(new DoomShroomEyeGlowLayer<>(this, context));
    }

//    @Override
//    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
//        if (entity.blink) {
//        }
//        RenderType renderLayer = FWRenderType.eyesNoAlpha(FWTextureUtils.DOOM_SHROOM[2]);
//        VertexConsumer vertex = buffer.getBuffer(renderLayer);
//        model.renderToBuffer(poseStack, vertex, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
//    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isPlantSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.DOOM_SHROOM[i];
    }
}
