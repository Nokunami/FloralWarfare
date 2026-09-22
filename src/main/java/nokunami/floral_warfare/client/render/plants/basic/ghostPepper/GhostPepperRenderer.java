package nokunami.floral_warfare.client.render.plants.basic.ghostPepper;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperScareModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyGhostPepperModel;
import nokunami.floral_warfare.client.render.entity.CustomPlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static nokunami.floral_warfare.client.render.FWTextureUtils.ghostPepper;

public class GhostPepperRenderer<T extends GhostPepper> extends CustomPlantRenderer<T, GhostPepperModel<T>> {

    public GhostPepperRenderer(EntityRendererProvider.Context context) {
        super(context, new GhostPepperModel<>(context.bakeLayer(FWModelLayers.GHOST_PEPPER)), 0.5F);
        addLayer(new GhostPepperEmissiveLayer<>(this));
        addLayer(new GhostPepperClothLayer<>(this));
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return ghostPepper(entity, 0); }

    @Override
    public IFWModelProvider<T, GhostPepperModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return e -> e.isPlantBaby() ? Optional.of(new BabyGhostPepperModel<>(context))
                : e.getScareState() == 2 && !e.isTired() ? Optional.of(new GhostPepperScareModel<>(context))
                : Optional.empty();
    }

    @Override public float getAlpha(T entity, float partialTick) { return entity.getAlpha(partialTick); }
}