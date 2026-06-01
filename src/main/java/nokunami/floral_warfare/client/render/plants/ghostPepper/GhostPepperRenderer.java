package nokunami.floral_warfare.client.render.plants.ghostPepper;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyGhostPepperModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

public class GhostPepperRenderer<T extends GhostPepper> extends AgeablePlantRenderer<T, GhostPepperModel<T>> {

    public GhostPepperRenderer(EntityRendererProvider.Context context) {
        super(context, new GhostPepperModel<>(context.bakeLayer(FWModelLayers.GHOST_PEPPER)), 0.5F);
        addLayer(new GhostPepperEmissiveLayer<>(this, context));
        addLayer(new GhostPepperClothLayer<>(this));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public boolean shouldRender(T pLivingEntity, Frustum pCamera, double pCamX, double pCamY, double pCamZ) {
        return super.shouldRender(pLivingEntity, pCamera, pCamX, pCamY, pCamZ);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.GHOST_PEPPER[entity.isBaby() ? 4 : 0];
    }

    @Override
    public IAgeableModelProvider<T, GhostPepperModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyGhostPepperModel<>(context));
    }
}