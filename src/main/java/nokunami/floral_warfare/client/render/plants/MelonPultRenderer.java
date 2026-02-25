package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.MelonPultModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class MelonPultRenderer<T extends MelonPult> extends PlantRenderer<T, MelonPultModel<T>> {

    public MelonPultRenderer(EntityRendererProvider.Context context) {
        super(context, new MelonPultModel<>(context.bakeLayer(FWModelLayers.MELON_PULT)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
        return FWTextureUtils.MELON_PULT[i];
    }
}
