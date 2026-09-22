package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.common.zombieTypes.IZombotany;
import nokunami.floral_warfare.client.render.entity.layers.ZombotanyPlantLayer;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

public abstract class ZombotanyRenderer<T extends AbstractBrainMuncher & IZombotany, M extends EntityModel<T>> extends CustomZombieRenderer<T, M> {

    public ZombotanyRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) {
        super(context, model, shadowRadius);
        addLayer(new ZombotanyPlantLayer<>(this));
    }
}
