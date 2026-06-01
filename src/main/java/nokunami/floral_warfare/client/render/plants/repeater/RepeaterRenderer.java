package nokunami.floral_warfare.client.render.plants.repeater;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.RepeaterModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyRepeaterModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Repeater;

@OnlyIn(Dist.CLIENT)
public class RepeaterRenderer<T extends Repeater> extends AgeablePlantRenderer<T, RepeaterModel<T>> {

    public RepeaterRenderer(EntityRendererProvider.Context context) {
        super(context, new RepeaterModel<>(context.bakeLayer(FWModelLayers.REPEATER)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
////        return FWTextureUtils.REPEATER[(entity.isBaby() ? 2 : 0) + (entity.blink ? 1 : 0)];
//        return genericPlant(entity);
//    }

    @Override
    public IAgeableModelProvider<T, RepeaterModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyRepeaterModel<>(context));
    }
}
