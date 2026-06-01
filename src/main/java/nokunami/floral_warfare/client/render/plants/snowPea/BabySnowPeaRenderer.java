package nokunami.floral_warfare.client.render.plants.snowPea;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySnowPeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;

import java.util.Optional;

public class BabySnowPeaRenderer<T extends SnowPea, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabySnowPeaModel<T> babyModel;

    public BabySnowPeaRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabySnowPeaModel<>(context.bakeLayer(FWModelLayers.SNOW_PEA_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}