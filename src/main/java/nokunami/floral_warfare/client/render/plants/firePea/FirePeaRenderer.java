package nokunami.floral_warfare.client.render.plants.firePea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.FirePeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class FirePeaRenderer<T extends FirePea> extends PlantRenderer<T, FirePeaModel<T>> {

    public FirePeaRenderer(EntityRendererProvider.Context context) {
        super(context, new FirePeaModel<>(context.bakeLayer(FWModelLayers.FIREPEA)), 0.5F);
        addLayer(new FirePeaEmissiveLayer<>(this));
        addLayer(new FirePeaFireLayer<>(this, context));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return entity.isWet() ? FWTextureUtils.PEASHOOTER[entity.blink ? 1 : 0] : FWTextureUtils.FIRE_PEA;
    }
}