package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.misc.TestLivingEntityModel;
import nokunami.floral_warfare.common.entity.TestLivingEntity;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.defaultPlant;

public class TestLivingEntityRenderer<T extends TestLivingEntity> extends FWMobRenderer<T, TestLivingEntityModel<T>> {

    public TestLivingEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new TestLivingEntityModel<>(context.bakeLayer(FWModelLayers.TEST_LIVING_ENTITY)), 0.5F);
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return defaultPlant(entity); }
}
