package nokunami.floral_warfare.client.render.plants.sunflower;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySunflowerModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;

import java.util.Optional;

public class BabySunflowerRenderer<T extends Sunflower, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabySunflowerModel<T> babyModel;

    public BabySunflowerRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabySunflowerModel<>(context.bakeLayer(FWModelLayers.SUNFLOWER_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}