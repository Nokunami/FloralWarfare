package nokunami.floral_warfare.client.render.plants.peashooter;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;

import java.util.Optional;

public class BabyPeashooterRenderer<T extends Peashooter, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyPeashooterModel<T> babyModel;

    public BabyPeashooterRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyPeashooterModel<>(context.bakeLayer(FWModelLayers.PEASHOOTER_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}