package nokunami.floral_warfare.client.render.plants.firePea;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyFirePeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;

import java.util.Optional;

public class BabyFirePeaRenderer<T extends FirePea, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyFirePeaModel<T> babyModel;

    public BabyFirePeaRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyFirePeaModel<>(context.bakeLayer(FWModelLayers.FIRE_PEA_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}