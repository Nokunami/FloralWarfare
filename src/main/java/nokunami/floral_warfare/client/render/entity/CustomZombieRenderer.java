package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;

public abstract class CustomZombieRenderer<T extends AbstractBrainMuncher, M extends EntityModel<T>> extends FWMobRenderer<T, M> {

    public CustomZombieRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Override
    protected float getFlipDegrees(@NotNull T entity) {
        return 0;
    }
}
