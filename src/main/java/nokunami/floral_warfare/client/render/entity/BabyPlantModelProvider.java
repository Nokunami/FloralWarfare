package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.model.EntityModel;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.Optional;

public class BabyPlantModelProvider<T extends AbstractPlant, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final EntityModel<T> babyModel;

    public BabyPlantModelProvider(EntityModel<T> model) { babyModel = model; }

    @Override
    public Optional<M> getModel(T entity) {
        return entity.isPlantBaby() ? (Optional<M>) Optional.of(babyModel) : Optional.empty();
    }
}