package nokunami.floral_warfare.client.render.plants.basic.plantern;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PlanternModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class PlanternRenderer<T extends Plantern> extends PlantRenderer<T, PlanternModel<T>> {

    public PlanternRenderer(EntityRendererProvider.Context context) {
        super(context, new PlanternModel<>(context.bakeLayer(FWModelLayers.PLANTERN)), 0.5F);
        addLayer(new PlanternEmissiveLayer<>(this, context));
        addLayer(new PlanternCoreLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.PLANTERN[0];
    }
}