package nokunami.floral_warfare.client.render.plants.cabbagePult;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCabbagePultModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;

import java.util.Optional;

public class BabyCabbagePultRenderer<T extends CabbagePult, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyCabbagePultModel<T> babyModel;

    public BabyCabbagePultRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyCabbagePultModel<>(context.bakeLayer(FWModelLayers.CABBAGE_PULT_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}