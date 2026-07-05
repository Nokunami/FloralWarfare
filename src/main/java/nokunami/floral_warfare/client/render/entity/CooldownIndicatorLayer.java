package nokunami.floral_warfare.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.common.IHaveCooldown;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class CooldownIndicatorLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {

    public CooldownIndicatorLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity instanceof IHaveCooldown cooldown) {
            if (!entity.isInvisible()) {
                float cooldownTick = cooldown.getCooldownTick(partialTick);
                float cooldownShade = (float) cooldown.getCooldown() / cooldown.getDefaultCooldown();
                VertexConsumer vertex = buffer.getBuffer(RenderType.entityTranslucent(getTextureLocation(entity)));
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 0.5F, 0.5F, 0.5F, cooldownShade);
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 0.5F, 0.5F, 0.5F, cooldownTick);
            }
        }
    }
}
