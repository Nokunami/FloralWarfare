package nokunami.floral_warfare.client.render.plants.ampliflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.AmpliflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyAmpliflowerModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class AmpliflowerRenderer<T extends Ampliflower> extends AgeablePlantRenderer<T, AmpliflowerModel<T>> {

    public AmpliflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new AmpliflowerModel<>(context.bakeLayer(FWModelLayers.AMPLIFLOWER)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = !entity.canPerformActions() || entity.blink ? 1 : 0;
//        if (entity.cheerTick > 0) i = 5;
//        if (!entity.isPlantAlive()) i = 4;
//        return FWTextureUtils.AMPLIFLOWER[i];
//    }

    @Override
    public IAgeableModelProvider<T, AmpliflowerModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyAmpliflowerModel<>(context));
    }
}
