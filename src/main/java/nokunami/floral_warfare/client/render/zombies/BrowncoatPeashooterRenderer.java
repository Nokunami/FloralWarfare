package nokunami.floral_warfare.client.render.zombies;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.zombies.BrowncoatZombieModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.CustomZombieRenderer;
import nokunami.floral_warfare.client.render.entity.ZombotanyRenderer;
import nokunami.floral_warfare.client.render.entity.layers.CustomArmorLayer;
import nokunami.floral_warfare.client.render.entity.layers.FWCustomHeadLayer;
import nokunami.floral_warfare.common.entity.zombies.entity.basic.Browncoat;
import nokunami.floral_warfare.common.entity.zombies.entity.basic.BrowncoatPeashooter;
import org.jetbrains.annotations.NotNull;

public class BrowncoatPeashooterRenderer<T extends BrowncoatPeashooter> extends ZombotanyRenderer<T, BrowncoatZombieModel<T>> {

    public BrowncoatPeashooterRenderer(EntityRendererProvider.Context context) {
        super(context, new BrowncoatZombieModel<>(context.bakeLayer(FWModelLayers.BROWNCOAT)), 0.5F);
//        addLayer(new ZombieCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
//        addLayer(new CustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
        addLayer(new CustomArmorLayer<>(this, context));
        addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return FWTextureUtils.BROWNCOAT; }
}
