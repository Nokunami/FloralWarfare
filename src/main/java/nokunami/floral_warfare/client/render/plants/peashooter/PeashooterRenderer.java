package nokunami.floral_warfare.client.render.plants.peashooter;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PeashooterModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPeashooterModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;

@OnlyIn(Dist.CLIENT)
public class PeashooterRenderer<T extends Peashooter> extends AgeablePlantRenderer<T, PeashooterModel<T>> {

    public PeashooterRenderer(EntityRendererProvider.Context context) {
        super(context, new PeashooterModel<>(context.bakeLayer(FWModelLayers.PEASHOOTER)), 0.5F);
    }

    @Override
    public IAgeableModelProvider<T, PeashooterModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyPeashooterModel<>(context));
    }
}
