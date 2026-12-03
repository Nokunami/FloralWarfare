package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.defaultPlantWithBaby;

// Credits BabySteps : https://github.com/BTrom/BabySteps-1.20.1
public abstract class AgeablePlantRenderer<T extends AbstractPlant, M extends EntityModel<T>> extends CustomPlantRenderer<T, M> {

//    protected M defaultModel;
//    protected EntityRendererProvider.Context rendererContext;

    public AgeablePlantRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return defaultPlantWithBaby(entity); }
}
