package nokunami.floral_warfare.client.render.plants.potatoMine;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPotatoMineModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import org.jetbrains.annotations.NotNull;

public class PotatoMineRenderer<T extends PotatoMine> extends AgeablePlantRenderer<T, PotatoMineModel<T>> {

    public PotatoMineRenderer(EntityRendererProvider.Context context) {
        super(context, new PotatoMineModel<>(context.bakeLayer(FWModelLayers.POTATO_MINE)), 0.5F);
        addLayer(new PotatoMineDetectorLayer<>(this));
    }

    @Override
    public IAgeableModelProvider<T, PotatoMineModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyPotatoMineModel<>(context));
    }
}