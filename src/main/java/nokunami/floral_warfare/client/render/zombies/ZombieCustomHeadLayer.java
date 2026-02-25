package nokunami.floral_warfare.client.render.zombies;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.SkullBlock;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.ZombieHeadedModel;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class ZombieCustomHeadLayer<T extends LivingEntity, M extends FWHierarchicalModel<T> & ZombieHeadedModel> extends RenderLayer<T, M> {
    private final float scaleX;
    private final float scaleY;
    private final float scaleZ;
    private final Map<SkullBlock.Type, SkullModelBase> skullModels;
    private final ItemInHandRenderer itemInHandRenderer;

    public ZombieCustomHeadLayer(RenderLayerParent<T, M> pRenderer, EntityModelSet pModelSet, ItemInHandRenderer pItemInHandRenderer) {
        this(pRenderer, pModelSet, 1.0F, 1.0F, 1.0F, pItemInHandRenderer);
    }

    public ZombieCustomHeadLayer(RenderLayerParent<T, M> pRenderer, EntityModelSet pModelSet, float sX, float sY, float sZ, ItemInHandRenderer itemRenderer) {
        super(pRenderer);
        scaleX = sX;
        scaleY = sY;
        scaleZ = sZ;
        skullModels = SkullBlockRenderer.createSkullRenderers(pModelSet);
        itemInHandRenderer = itemRenderer;
    }

    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack itemstack = entity.getItemBySlot(EquipmentSlot.HEAD);
        if (!itemstack.isEmpty()) {
            Item item = itemstack.getItem();
            poseStack.pushPose();
            poseStack.scale(scaleX, scaleY, scaleZ);

//            getParentModel().getHead().translateAndRotate(poseStack);
            if (item instanceof BlockItem && ((BlockItem)item).getBlock() instanceof AbstractSkullBlock) {
                float f2 = 1.1875F;
                poseStack.scale(f2, -f2, -f2);

                GameProfile gameprofile = null;
                if (itemstack.hasTag()) {
                    CompoundTag compoundtag = itemstack.getTag();
                    if (compoundtag.contains("SkullOwner", 10)) {
                        gameprofile = NbtUtils.readGameProfile(compoundtag.getCompound("SkullOwner"));
                    }
                }

                poseStack.translate(-0.5D, 0.0D, -0.5D);
                SkullBlock.Type skullblock$type = ((AbstractSkullBlock)((BlockItem)item).getBlock()).getType();
                SkullModelBase skullmodelbase = skullModels.get(skullblock$type);
                RenderType rendertype = SkullBlockRenderer.getRenderType(skullblock$type, gameprofile);
                Entity vehicle = entity.getVehicle();
                WalkAnimationState walkanimationstate;
                if (vehicle instanceof LivingEntity livingentity) {
                    walkanimationstate = livingentity.walkAnimation;
                } else {
                    walkanimationstate = entity.walkAnimation;
                }

                float f3 = walkanimationstate.position(partialTicks);
                SkullBlockRenderer.renderSkull(null, 180.0F, f3, poseStack, buffer, packedLight, skullmodelbase, rendertype);
            } else {
                label60: {
                    if (item instanceof ArmorItem armoritem) {
                        if (armoritem.getEquipmentSlot() == EquipmentSlot.HEAD) {
                            break label60;
                        }
                    }

//                    translateToHead(poseStack);
//                    getParentModel().translateToHead(poseStack);
//                    itemInHandRenderer.renderItem(entity, itemstack, ItemDisplayContext.HEAD, false, poseStack, buffer, packedLight);



                    float f1 = ((float) entity.tickCount + partialTicks) * 2;
//                    poseStack.mulPose(Axis.XP.rotationDegrees(-f1));

//                    poseStack.translate(0, -0.075, 0);
                    setPart(getParentModel().getHead()).posOS(0, 11, 1);

                    poseStack.mulPose(Axis.XP.rotationDegrees(12.5F));
                    getParentModel().getHead().translateAndRotate(poseStack);
                    poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
//                    poseStack.translate(0, 0.5, -0.125);
                    poseStack.translate(0, 0.5125, -0.125);
                    float f = 0.625F;
                    poseStack.scale(f, -f, -f);


                    renderArmWithItem(entity, itemstack, poseStack, buffer, packedLight);
                }
            }

            poseStack.popPose();
        }
    }

    public void translateToHead(PoseStack poseStack) {
//        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.mulPose(Axis.YP.rotationDegrees(180));
        poseStack.mulPose(Axis.XP.rotationDegrees(10));
        float f = 0.625F;
        poseStack.scale(f, -f, -f);
        getParentModel().translateToHead(poseStack);
    }

    protected void renderArmWithItem(LivingEntity entity, ItemStack stack, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (!stack.isEmpty()) {
            poseStack.pushPose();
//            getParentModel().translateToHead(poseStack);
//            getParentModel().root().getChild("body").translateAndRotate(poseStack);
            itemInHandRenderer.renderItem(entity, stack, ItemDisplayContext.HEAD, false, poseStack, buffer, packedLight);
            poseStack.popPose();
        }
    }
}