package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.PeashooterModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class PeashooterRenderer<T extends Peashooter> extends PlantRenderer<T, PeashooterModel<T>> {

    public PeashooterRenderer(EntityRendererProvider.Context context) {
        super(context, new PeashooterModel<>(context.bakeLayer(FWModelLayers.PEASHOOTER)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.PEASHOOTER[entity.blink ? 1 : 0];
    }
}
