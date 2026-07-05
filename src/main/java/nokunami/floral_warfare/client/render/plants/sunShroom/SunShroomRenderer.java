package nokunami.floral_warfare.client.render.plants.sunShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SunShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySunShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SunShroomRenderer<T extends SunShroom> extends AgeablePlantRenderer<T, SunShroomModel<T>> {

    public SunShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new SunShroomModel<>(context.bakeLayer(FWModelLayers.SUN_SHROOM)), 0.45F);
        addLayer(new SunShroomGlowLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.sunShroom(entity);
    }

    @Override
    public IAgeableModelProvider<T, SunShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabySunShroomModel<>(context));
    }
}
