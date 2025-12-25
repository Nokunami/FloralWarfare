package nokunami.floral_warfare.client.render.zombies;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.zombies.BrowncoatZombieModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.zombies.basic.Browncoat;
import org.jetbrains.annotations.NotNull;

public class BrowncoatRenderer<T extends Browncoat> extends MobRenderer<T, BrowncoatZombieModel<T>> {

    public BrowncoatRenderer(EntityRendererProvider.Context context) {
        super(context, new BrowncoatZombieModel<>(context.bakeLayer(FWModelLayers.BROWNCOAT)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.BROWNCOAT;
    }
}
