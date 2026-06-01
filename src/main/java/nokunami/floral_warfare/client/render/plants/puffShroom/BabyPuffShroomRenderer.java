package nokunami.floral_warfare.client.render.plants.puffShroom;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPuffShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;

import java.util.Optional;

public class BabyPuffShroomRenderer<T extends PuffShroom, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyPuffShroomModel<T> babyModel;

    public BabyPuffShroomRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyPuffShroomModel<>(context.bakeLayer(FWModelLayers.PUFF_SHROOM_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}