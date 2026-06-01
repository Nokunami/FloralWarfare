package nokunami.floral_warfare.client.render.plants.electroPea;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyElectroPeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;

import java.util.Optional;

public class BabyElectroPeaRenderer<T extends ElectroPea, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyElectroPeaModel<T> babyModel;

    public BabyElectroPeaRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
        return Optional.empty();
    }
}