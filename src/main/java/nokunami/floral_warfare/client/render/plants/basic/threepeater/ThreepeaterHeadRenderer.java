package nokunami.floral_warfare.client.render.plants.basic.threepeater;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.appease.ThreepeaterHead;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class ThreepeaterHeadRenderer<T extends ThreepeaterHead> extends EntityRenderer<T> /*MobRenderer<T, ThreepeaterModel<T>> */{

    public ThreepeaterHeadRenderer(EntityRendererProvider.Context context) {
//        super(context, new ThreepeaterModel<>(context.bakeLayer(FWModelLayers.THREEPEATER)), 0.5F);
        super(context);
    }

    @Override
    public void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.THREEPEATER;
    }
}
