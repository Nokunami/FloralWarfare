package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PuffShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPuffShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import org.jetbrains.annotations.NotNull;

public class PuffShroomRenderer<T extends PuffShroom> extends AgeablePlantRenderer<T, PuffShroomModel<T>> {

    public PuffShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new PuffShroomModel<>(context.bakeLayer(FWModelLayers.PUFF_SHROOM)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.ailShroom(entity, entity.getSporeType() > 0);
    }

    @Override
    public IFWModelProvider<T, PuffShroomModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyPuffShroomModel<>(context));
    }
}
