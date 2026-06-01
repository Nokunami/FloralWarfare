package nokunami.floral_warfare.client.render.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.projectile.straight.PuffSporeProjectile;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

public class SporeProjectileRenderer<T extends PuffSporeProjectile> extends EntityRenderer<T> {
    private final ItemRenderer itemRenderer;

    public SporeProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        if (entity.tickCount >= 3 || !(entity.getOwner().distanceToSqr(entity) < 12.25D || entity.getOwner() != null)) {
        if (entity.tickCount >= 3 || !(entity.getOwner() == null || entity.getOwner().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
            //Credits: justliliandev @link{https://github.com/justliliandev/arrow-sprites/blob/1.20.x/common/src/main/java/dev/agnor/spritearrows/SpriteArrowRenderer.java}
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, entity.yRotO, entity.getYRot()) - 90.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, entity.xRotO, entity.getXRot())));
            poseStack.translate(0, 0.5, 0);
            ItemStack itemStack = new ItemStack(FWItems.SPORE.get());
            itemRenderer.renderStatic(itemStack, ItemDisplayContext.HEAD, packedLight, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
            poseStack.popPose();
        }
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(T pEntity) {
        return null;
    }
}
