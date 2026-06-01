package nokunami.floral_warfare.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.defaultPlantWithBaby;

// Credits BabySteps : https://github.com/BTrom/BabySteps-1.20.1
public abstract class AgeablePlantRenderer<T extends AbstractPlant, M extends EntityModel<T>> extends PlantRenderer<T, M> {

    protected M defaultModel;
    protected EntityRendererProvider.Context rendererContext;

    public AgeablePlantRenderer(EntityRendererProvider.Context context, M model1, float shadowRadius) {
        super(context, model1, shadowRadius);
        rendererContext = context;
        defaultModel = model1;
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        var babyRenderer = getBabyRenderer(rendererContext);
        if (babyRenderer != null) model = babyRenderer.getModel(entity, () -> defaultModel);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return defaultPlantWithBaby(entity); }

    public abstract IAgeableModelProvider<T, M> getBabyRenderer(EntityRendererProvider.Context context);
}
