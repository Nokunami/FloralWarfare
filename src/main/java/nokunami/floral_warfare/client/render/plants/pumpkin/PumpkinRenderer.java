package nokunami.floral_warfare.client.render.plants.pumpkin;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PumpkinModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Pumpkin;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

public class PumpkinRenderer<T extends Pumpkin> extends /*Custom*/PlantRenderer<T, PumpkinModel<T>> {

    public PumpkinRenderer(EntityRendererProvider.Context context) {
        super(context, new PumpkinModel<>(context.bakeLayer(FWModelLayers.PUMPKIN)), 0.5F);
        addLayer(new PumpkinLayer<>(this, context));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        boolean jackenstein = entity.hasCustomName() && "Jackenstein".equals(entity.getName().getString());
        var path = plant("pumpkin/pumpkin" + (jackenstein ? "_jackenstein" : "") + (entity.isBaby() ? "_baby" : "") + ".png");
        int i = 0;
        if (entity.getHealth() < (entity.getMaxHealth() / 3) * 2) i = 1;
        if (entity.getHealth() < (entity.getMaxHealth() / 3)) i = 2;
//        return FWTextureUtils.PUMPKIN[i];
        return path;
    }

//    @Override
//    public IAgeableModelProvider<T, PumpkinModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
//        boolean jackenstein = entity.hasCustomName() && "Jackenstein".equals(entity.getName().getString());
//        var pumpkinPart = context.bakeLayer(FWModelLayers.PUMPKIN);
//        var jackensteinPart = context.bakeLayer(FWModelLayers.PUMPKIN_JACKENSTEIN);
//        return new BabyPlantModelProvider<>(jackenstein ? new PumpkinOutlineModel<>(jackensteinPart) : new PumpkinModel<>(pumpkinPart));
//    }
}

