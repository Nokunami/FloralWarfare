package nokunami.floral_warfare.client.render.plants.twinSunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.TwinSunflowerModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import org.jetbrains.annotations.NotNull;

public class TwinSunflowerRenderer<T extends TwinSunflower> extends PlantRenderer<T, TwinSunflowerModel<T>> {

    public TwinSunflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new TwinSunflowerModel<>(context.bakeLayer(FWModelLayers.TWIN_SUNFLOWER)), 0.5F);
        addLayer(new TwinSunflowerFaceLayer<>(this));
        addLayer(new TwinSunflowerGlowLayer<>(this));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.TWIN_SUNFLOWER;
    }
}
