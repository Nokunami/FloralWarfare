package nokunami.floral_warfare.client.render.plants.electroPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyElectroPeaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;

public class ElectroPeaRenderer <T extends ElectroPea> extends AgeablePlantRenderer<T, ElectroPeaModel<T>> {

    public ElectroPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new ElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA)), 0.5F);
        addLayer(new ElectroPeaOutlineLayer<>(this, context));
        addLayer(new ElectroPeaEmissiveLayer<>(this));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.ELECTRO_PEA[(entity.isBaby() ? 2 : 0) + (entity.blink || !entity.isPlantAlive() ? 1 : 0)];
//    }

    @Override
    public IAgeableModelProvider<T, ElectroPeaModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyElectroPeaModel<>(context));
    }
}