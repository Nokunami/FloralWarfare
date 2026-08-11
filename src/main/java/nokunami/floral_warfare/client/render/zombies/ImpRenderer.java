package nokunami.floral_warfare.client.render.zombies;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.zombies.AbstractBaseImpModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.layers.CustomArmorLayer;
import nokunami.floral_warfare.client.render.entity.layers.FWCustomHeadLayer;
import nokunami.floral_warfare.common.entity.zombies.entity.lightweight.Imp;
import org.jetbrains.annotations.NotNull;

public class ImpRenderer<T extends Imp> extends MobRenderer<T, AbstractBaseImpModel<T>> {

    public ImpRenderer(EntityRendererProvider.Context context) {
        super(context, new AbstractBaseImpModel<>(context.bakeLayer(FWModelLayers.IMP)), 0.25F);
        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
        addLayer(new CustomArmorLayer<>(this, context));
        addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return FWTextureUtils.IMP; }
}
