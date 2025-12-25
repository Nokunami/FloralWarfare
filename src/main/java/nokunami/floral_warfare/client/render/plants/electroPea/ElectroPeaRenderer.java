package nokunami.floral_warfare.client.render.plants.electroPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.ElectroPeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

public class ElectroPeaRenderer <T extends ElectroPea> extends PlantRenderer<T, ElectroPeaModel<T>> {

    public ElectroPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new ElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA)), 0.5F);
        addLayer(new ElectroPeaOutlineLayer<>(this, context));
        addLayer(new ElectroPeaEmissiveLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T pea) {
        return FWTextureUtils.ELECTRO_PEA;
    }
}