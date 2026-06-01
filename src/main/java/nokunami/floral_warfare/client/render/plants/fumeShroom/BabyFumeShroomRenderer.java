package nokunami.floral_warfare.client.render.plants.fumeShroom;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyFumeShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;

import java.util.Optional;

public class BabyFumeShroomRenderer<T extends FumeShroom, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyFumeShroomModel<T> babyModel;

    public BabyFumeShroomRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyFumeShroomModel<>(context.bakeLayer(FWModelLayers.FUME_SHROOM_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}