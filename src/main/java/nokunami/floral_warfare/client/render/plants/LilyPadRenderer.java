package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.LilyPadModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.contain.LilyPad;
import org.jetbrains.annotations.NotNull;

public class LilyPadRenderer<T extends LilyPad> extends PlantRenderer<T, LilyPadModel<T>> {

    public LilyPadRenderer(EntityRendererProvider.Context context) {
        super(context, new LilyPadModel<>(context.bakeLayer(FWModelLayers.LILY_PAD)), 0.0F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.LILY_PAD;
//    }
}
