package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PeashooterModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPeashooterModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;

@OnlyIn(Dist.CLIENT)
public class PeashooterRenderer<T extends Peashooter> extends AgeablePlantRenderer<T, PeashooterModel<T>> {

    public PeashooterRenderer(EntityRendererProvider.Context context) {
        super(context, new PeashooterModel<>(context.bakeLayer(FWModelLayers.PEASHOOTER)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, PeashooterModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyPeashooterModel<>(context));
    }
}
