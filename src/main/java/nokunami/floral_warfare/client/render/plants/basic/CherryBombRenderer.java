package nokunami.floral_warfare.client.render.plants.basic;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CherryBombModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCherryBombModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import org.jetbrains.annotations.NotNull;

public class CherryBombRenderer<T extends CherryBomb> extends AgeablePlantRenderer<T, CherryBombModel<T>> {

    public CherryBombRenderer(EntityRendererProvider.Context context) {
        super(context, new CherryBombModel<>(context.bakeLayer(FWModelLayers.CHERRY_BOMB)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, CherryBombModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyCherryBombModel<>(context));
    }

    @Override
    protected void scale(@NotNull T entity, @NotNull PoseStack poseStack, float partialTicks) {
        float f = entity.getSwelling(partialTicks);
        float f1 = 1 + Mth.sin(f * 100) * f * 0.01F;
        f = Mth.clamp(f, 0, 1);
        f *= f;
        f *= f;
        float f2 = (1 + f * 0.4F) * f1;
        float f3 = (1 + f * 0.1F) / f1;
        poseStack.scale(f2, f3, f2);
    }

    @Override
    protected float getWhiteOverlayProgress(@NotNull T entity, float partialTicks) {
        float f = entity.getSwelling(partialTicks);
        return (int)(f * 10) % 2 == 0 ? 0 : Mth.clamp(f, 0.5F, 1);
    }
}