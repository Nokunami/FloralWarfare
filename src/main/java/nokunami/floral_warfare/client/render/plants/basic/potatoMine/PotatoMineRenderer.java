package nokunami.floral_warfare.client.render.plants.basic.potatoMine;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPotatoMineModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;

public class PotatoMineRenderer<T extends PotatoMine> extends AgeablePlantRenderer<T, PotatoMineModel<T>> {

    public PotatoMineRenderer(EntityRendererProvider.Context context) {
        super(context, new PotatoMineModel<>(context.bakeLayer(FWModelLayers.POTATO_MINE)), 0.5F);
        addLayer(new PotatoMineDetectorLayer<>(this));
    }

    @Override
    public IFWModelProvider<T, PotatoMineModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyPotatoMineModel<>(context));
    }
}