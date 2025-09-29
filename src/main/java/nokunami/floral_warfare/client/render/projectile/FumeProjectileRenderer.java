package nokunami.floral_warfare.client.render.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.entity.projectile.straight.FumeProjectile;
import org.jetbrains.annotations.NotNull;

public class FumeProjectileRenderer<T extends FumeProjectile> extends EntityRenderer<T> {

    public FumeProjectileRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return null;
    }
}
