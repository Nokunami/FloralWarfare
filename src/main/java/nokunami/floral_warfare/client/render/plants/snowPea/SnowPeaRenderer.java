package nokunami.floral_warfare.client.render.plants.snowPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SnowPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySnowPeaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;

@OnlyIn(Dist.CLIENT)
public class SnowPeaRenderer<T extends SnowPea> extends AgeablePlantRenderer<T, SnowPeaModel<T>> {

    public SnowPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowPeaModel<>(context.bakeLayer(FWModelLayers.SNOW_PEA)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
////        return FWTextureUtils.SNOW_PEA[(entity.isBaby() ? 2 : 0) + (entity.blink || !entity.isPlantAlive() ? 1 : 0)];
//        return genericPlant(entity);
//    }

    @Override
    public IAgeableModelProvider<T, SnowPeaModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabySnowPeaModel<>(context));
    }
}
