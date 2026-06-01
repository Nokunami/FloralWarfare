package nokunami.floral_warfare.client.render.plants.repeater;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyRepeaterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Repeater;

import java.util.Optional;

public class BabyRepeaterRenderer<T extends Repeater, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyRepeaterModel<T> babyModel;

    public BabyRepeaterRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyRepeaterModel<>(context.bakeLayer(FWModelLayers.REPEATER_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}