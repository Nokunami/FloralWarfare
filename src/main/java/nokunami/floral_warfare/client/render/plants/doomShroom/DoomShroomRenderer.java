package nokunami.floral_warfare.client.render.plants.doomShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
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
        addLayer(new DoomShroomLayer<>(this, context));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        int i = entity.isPlantSleeping() || entity.blink ? 1 : 0;
        VertexConsumer vertex = buffer.getBuffer(FWRenderType.eyesNoAlpha(FWTextureUtils.DOOM_SHROOM[i]));
//        float strength = 0.5F + Mth.clamp((float)Math.cos((entity.cooldownVisual + partialTicks) * 0.1F) - 0.25F, -0.25F, 0.5F);
//        if (entity.getExplosionCooldown() <= 0) {
//            strength = 0.0F;
//        }
//
//        strength += Mth.lerp(partialTicks, entity.explodeCooldownO, entity.explodeCooldown) * 1.0F * (float)Math.PI;
//        strength = Mth.clamp(strength, 0.25F, 1.0F);
//        getModel().renderToBuffer(poseStack, vertex, packedLight, packedLight, 0, 0, 0, strength);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isPlantSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.DOOM_SHROOM[i];
    }
}
