package nokunami.floral_warfare.client.render.plants.basic.electroPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyElectroPeaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;

public class ElectroPeaRenderer <T extends ElectroPea> extends AgeablePlantRenderer<T, ElectroPeaModel<T>> {

    public ElectroPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new ElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA)), 0.5F);
        addLayer(new ElectroPeaOutlineLayer<>(this, context));
    }

    @Override
    public IFWModelProvider<T, ElectroPeaModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyElectroPeaModel<>(context));
    }
}