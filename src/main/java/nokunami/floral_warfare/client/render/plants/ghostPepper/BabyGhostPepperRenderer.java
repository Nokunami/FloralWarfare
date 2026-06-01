package nokunami.floral_warfare.client.render.plants.ghostPepper;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyGhostPepperModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;

import java.util.Optional;

public class BabyGhostPepperRenderer<T extends GhostPepper, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyGhostPepperModel<T> babyModel;

    public BabyGhostPepperRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyGhostPepperModel<>(context.bakeLayer(FWModelLayers.GHOST_PEPPER_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}