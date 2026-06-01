package nokunami.floral_warfare.client.render.entity;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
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
import nokunami.floral_warfare.api.client.ICustomHeadedModel;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class FWCustomHeadLayer<T extends LivingEntity, M extends FWHierarchicalModel<T> & ICustomHeadedModel> extends RenderLayer<T, M> {
    private final float scaleX;
    private final float scaleY;
    private final float scaleZ;
    private final Map<SkullBlock.Type, SkullModelBase> skullModels;
    private final ItemInHandRenderer itemInHandRenderer;
//    private RenderLayerParent<T, M> parentRenderer;

    public FWCustomHeadLayer(RenderLayerParent<T, M> pRenderer, EntityModelSet pModelSet, ItemInHandRenderer pItemInHandRenderer) {
        this(pRenderer, pModelSet, 1, 1, 1, pItemInHandRenderer);
//        parentRenderer = pRenderer;
    }

    public FWCustomHeadLayer(RenderLayerParent<T, M> pRenderer, EntityModelSet pModelSet, float sX, float sY, float sZ, ItemInHandRenderer itemRenderer) {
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
            poseStack.pushPose();
            Item item = itemstack.getItem();
            getParentModel().translateToHead(poseStack);
//            poseStack.scale(scaleX, scaleY, scaleZ);

//            getParentModel().getHead().translateAndRotate(poseStack);
//            if (item instanceof BlockItem && ((BlockItem)item).getBlock() instanceof AbstractSkullBlock) {
//                float f2 = 1.1875F;
//                poseStack.scale(f2, -f2, -f2);
//
//                CompoundTag tag = itemstack.getTag();
//                GameProfile gameprofile = tag != null && tag.contains("SkullOwner", 10) ? NbtUtils.readGameProfile(tag.getCompound("SkullOwner")) : null;
//
//                poseStack.translate(-0.5D, 0.0D, -0.5D);
//                SkullBlock.Type skullblock$type = ((AbstractSkullBlock)((BlockItem)item).getBlock()).getType();
//                SkullModelBase skullmodelbase = skullModels.get(skullblock$type);
//                RenderType rendertype = SkullBlockRenderer.getRenderType(skullblock$type, gameprofile);
//                Entity entity1 = entity.getVehicle();
//                WalkAnimationState walkanimationstate;
//                if (entity1 instanceof LivingEntity living) {
//                    walkanimationstate = living.walkAnimation;
//                } else {
//                    walkanimationstate = entity.walkAnimation;
//                }
//
//                float f3 = walkanimationstate.position(partialTicks);
//                SkullBlockRenderer.renderSkull(null, 180, f3, poseStack, buffer, packedLight, skullmodelbase, rendertype);
//            } else {
//                label60: {
//                    if (item instanceof ArmorItem) {
//                        ArmorItem armoritem = (ArmorItem)item;
//                        if (armoritem.getEquipmentSlot() == EquipmentSlot.HEAD) {
//                            break label60;
//                        }
//                    }
//
//                    translateToHead(poseStack);
//                    itemInHandRenderer.renderItem(entity, itemstack, ItemDisplayContext.HEAD, false, poseStack, buffer, packedLight);
//                }
//            }
//            translateToHead(poseStack);
            if (item instanceof BlockItem blockItem && blockItem.getBlock() instanceof AbstractSkullBlock skull) {
                float f2 = 1.1875F;
                poseStack.scale(f2, -f2, -f2);

                CompoundTag tag = itemstack.getTag();
                GameProfile gameprofile = tag != null && tag.contains("SkullOwner", 10) ? NbtUtils.readGameProfile(tag.getCompound("SkullOwner")) : null;
//
                poseStack.translate(-0.5, -0.25, -0.5);
                SkullBlock.Type skullblock$type = skull.getType();
                SkullModelBase skullmodelbase = skullModels.get(skullblock$type);
                RenderType rendertype = SkullBlockRenderer.getRenderType(skullblock$type, gameprofile);
                Entity entity1 = entity.getVehicle();
                WalkAnimationState walkanimationstate;
                if (entity1 instanceof LivingEntity living) {
                    walkanimationstate = living.walkAnimation;
                } else {
                    walkanimationstate = entity.walkAnimation;
                }

                float f3 = walkanimationstate.position(partialTicks);
                SkullBlockRenderer.renderSkull(null, 180, f3, poseStack, buffer, packedLight, skullmodelbase, rendertype);
            } else {
                label60: {
                    if (item instanceof ArmorItem armoritem) {
                        if (armoritem.getEquipmentSlot() == EquipmentSlot.HEAD) {
                            break label60;
                        }
                    }
                    itemInHandRenderer.renderItem(entity, itemstack, ItemDisplayContext.HEAD, false, poseStack, buffer, packedLight);
                }
            }

            poseStack.popPose();
        }
    }

//    private void renderHelmet(ItemStack headItem, LivingEntity entity, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, boolean glintIn, HumanoidModel modelIn, float red, float green, float blue, ResourceLocation armorResource, boolean notAVanillaModel) {
//        VertexConsumer ivertexbuilder = ItemRenderer.getFoilBuffer(bufferIn, RenderType.entityCutoutNoCull(armorResource), false, glintIn);
//        parentRenderer.getModel().copyPropertiesTo(modelIn);
//        modelIn.head.xRot = 0F;
//        modelIn.head.yRot = 0F;
//        modelIn.head.zRot = 0F;
//        modelIn.hat.xRot = 0F;
//        modelIn.hat.yRot = 0F;
//        modelIn.hat.zRot = 0F;
//        modelIn.head.x = 0F;
//        modelIn.head.y = 0F;
//        modelIn.head.z = 0F;
//        modelIn.hat.x = 0F;
//        modelIn.hat.y = 0F;
//        modelIn.hat.z = 0F;
//        parentRenderer.getModel().headPartArmors().forEach(part -> {
//            matrixStackIn.pushPose();
//            parentRenderer.getModel().translateToHead(part, matrixStackIn);
////            modelIn.head.render(matrixStackIn, ivertexbuilder, packedLightIn, OverlayTexture.NO_OVERLAY);
////            renderTrim(modelIn.head, headItem, entity, matrixStackIn, bufferIn, packedLightIn, glintIn, EquipmentSlot.HEAD, modelIn);
//            matrixStackIn.popPose();
//        });
//
//    }


    public void translateToHead(PoseStack poseStack) {
        float f = 0.625F;
        poseStack.scale(f, -f, -f);
    }
}