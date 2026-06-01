package nokunami.floral_warfare.client.render.plants.snapdragon;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySnapdragonModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;

import java.util.Optional;

public class BabySnapdragonRenderer<T extends Snapdragon, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabySnapdragonModel<T> babyModel;

    public BabySnapdragonRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabySnapdragonModel<>(context.bakeLayer(FWModelLayers.SNAPDRAGON_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}