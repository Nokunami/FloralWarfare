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
//        rendererContext = context;
//        defaultModel = model;
    }

//    @Override
//    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        var customModel = getCustomModel(entity, rendererContext);
//        if (customModel != null)
//            model = customModel.getModel(entity, () -> defaultModel);
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
//    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return defaultPlantWithBaby(entity); }

//    @Override
//    public Optional<M> getModel(T entity, M customModel) {
//        return entity.isPlantBaby() ? Optional.of(customModel) : Optional.empty();
//    }

    //    public abstract IFWModelProvider<T, M> getCustomModel(T entity, EntityRendererProvider.Context context);
}
