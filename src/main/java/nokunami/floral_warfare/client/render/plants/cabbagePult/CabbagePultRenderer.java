package nokunami.floral_warfare.client.render.plants.cabbagePult;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CabbagePultModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCabbagePultModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;

@OnlyIn(Dist.CLIENT)
public class CabbagePultRenderer<T extends CabbagePult> extends AgeablePlantRenderer<T, CabbagePultModel<T>> {

    public CabbagePultRenderer(EntityRendererProvider.Context context) {
        super(context, new CabbagePultModel<>(context.bakeLayer(FWModelLayers.CABBAGE_PULT)), 0.5F);
    }

//    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return genericPlant(entity); }

    @Override
    public IAgeableModelProvider<T, CabbagePultModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyCabbagePultModel<>(context));
    }
}
