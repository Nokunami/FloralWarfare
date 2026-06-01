package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PumpkinModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Pumpkin;
import org.jetbrains.annotations.NotNull;

public class PumpkinRenderer<T extends Pumpkin> extends PlantRenderer<T, PumpkinModel<T>> {

    public PumpkinRenderer(EntityRendererProvider.Context context) {
        super(context, new PumpkinModel<>(context.bakeLayer(FWModelLayers.PUMPKIN)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = 0;
        if (entity.getHealth() < (entity.getMaxHealth() / 3) * 2) i = 1;
        if (entity.getHealth() < (entity.getMaxHealth() / 3)) i = 2;
        return FWTextureUtils.PUMPKIN[i];
    }
}
