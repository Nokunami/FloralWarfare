package nokunami.floral_warfare.client.render.plants.sunShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SunShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SunShroomRenderer<T extends SunShroom> extends PlantRenderer<T, SunShroomModel<T>> {

    public SunShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new SunShroomModel<>(context.bakeLayer(FWModelLayers.SUN_SHROOM)), 0.45F);
        addLayer(new SunShroomGlowLayer<>(this));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        boolean producingSun = (entity.getActTick() > entity.getDefaultDelay() - (entity.getStartAnimDelay() + 5) || entity.brightnessLayer > 0) && entity.isProducingSun();
        int i = entity.isPlantSleeping() ? 2 : entity.blink || producingSun ? 1 : 0;
        return FWTextureUtils.SUN_SHROOM[i];
    }
}
