package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public abstract class PlantRenderer<T extends AbstractPlant, M extends EntityModel<T>> extends MobRenderer<T, M> {

    public PlantRenderer(EntityRendererProvider.Context context, M model, float shadow) {
        super(context, model, shadow);
    }

    @Override
    protected float getFlipDegrees(@NotNull T plant) {
        return 0;
    }

    @Override
    protected boolean isShaking(@NotNull T plant) {
        return plant.isShaking() || super.isShaking(plant);
    }
}
