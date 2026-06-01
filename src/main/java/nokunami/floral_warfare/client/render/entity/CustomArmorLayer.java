package nokunami.floral_warfare.client.render.entity;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraftforge.client.ForgeHooksClient;
import nokunami.floral_warfare.api.client.IArmorWearer;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class CustomArmorLayer<T extends LivingEntity, M extends EntityModel<T> & IArmorWearer> extends RenderLayer<T, M> {

    private static final Map<String, ResourceLocation> ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
    private final HumanoidModel<T> outerModel;
    private final HumanoidModel<T> innerModel;
    private RenderLayerParent<T, M> parent;
    private final TextureAtlas armorTrimAtlas;

    public CustomArmorLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        outerModel = new HumanoidModel<>(context.bakeLayer(ModelLayers.ARMOR_STAND_OUTER_ARMOR));
        innerModel = new HumanoidModel<>(context.bakeLayer(ModelLayers.ARMOR_STAND_INNER_ARMOR));
        parent = renderer;
        this.armorTrimAtlas = context.getModelManager().getAtlas(Sheets.ARMOR_TRIMS_SHEET);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float lmbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack helmet = entity.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chestplate = entity.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack leggings = entity.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack boots = entity.getItemBySlot(EquipmentSlot.FEET);

        poseStack.pushPose();
        if (helmet.getItem() instanceof ArmorItem armorItem) {
            if (helmet.canEquip(EquipmentSlot.HEAD, entity)) {
//                HumanoidModel<T> model = outerModel;
                HumanoidModel<T> model = getArmorModel(EquipmentSlot.HEAD);
                model = getArmorModelHook(entity, helmet, EquipmentSlot.HEAD, model);
                boolean notAVanillaModel = model != outerModel;
                setModelSlotVisible(model, EquipmentSlot.HEAD);
                boolean flag1 = helmet.hasFoil();
                boolean isDyeable = armorItem instanceof DyeableArmorItem;
                int i = !isDyeable ? 1 : ((DyeableLeatherItem) armorItem).getColor(helmet);
                float r = !isDyeable ? 1 : (float) (i >> 16 & 255) / 255;
                float g = !isDyeable ? 1 : (float) (i >> 8 & 255) / 255;
                float b = !isDyeable ? 1 : (float) (i & 255) / 255;
                renderHelmet(helmet, entity, poseStack, buffer, packedLight, flag1, model, r, g, b, getArmorResource(entity, helmet, EquipmentSlot.HEAD, null), notAVanillaModel);
                if (isDyeable) renderHelmet(helmet, entity, poseStack, buffer, packedLight, flag1, model, 1, 1, 1, getArmorResource(entity, helmet, EquipmentSlot.HEAD, "overlay"), notAVanillaModel);
            }
        }
        poseStack.popPose();
        poseStack.pushPose();
        if (chestplate.getItem() instanceof ArmorItem armorItem) {
            if (chestplate.canEquip(EquipmentSlot.CHEST, entity)) {
//                HumanoidModel<T> model = outerModel;
                HumanoidModel<T> model = getArmorModel(EquipmentSlot.CHEST);
                model = getArmorModelHook(entity, chestplate, EquipmentSlot.CHEST, model);
                boolean notAVanillaModel = model != outerModel;
                setModelSlotVisible(model, EquipmentSlot.CHEST);
                boolean flag1 = chestplate.hasFoil();
                boolean isDyeable = armorItem instanceof DyeableArmorItem;
                int i = !isDyeable ? 1 : ((DyeableLeatherItem) armorItem).getColor(chestplate);
                float r = !isDyeable ? 1 : (float) (i >> 16 & 255) / 255;
                float g = !isDyeable ? 1 : (float) (i >> 8 & 255) / 255;
                float b = !isDyeable ? 1 : (float) (i & 255) / 255;
                renderChestplate(chestplate, entity, poseStack, buffer, packedLight, flag1, model, r, g, b, getArmorResource(entity, chestplate, EquipmentSlot.CHEST, null), notAVanillaModel);
                if (isDyeable) renderChestplate(chestplate, entity, poseStack, buffer, packedLight, flag1, model, 1, 1, 1, getArmorResource(entity, chestplate, EquipmentSlot.CHEST, "overlay"), notAVanillaModel);
            }
        }
        poseStack.popPose();
        poseStack.pushPose();
        if (leggings.getItem() instanceof ArmorItem armorItem) {
            if (leggings.canEquip(EquipmentSlot.LEGS, entity)) {
//                HumanoidModel<T> model = outerModel;
                HumanoidModel<T> model = getArmorModel(EquipmentSlot.LEGS);
                model = getArmorModelHook(entity, leggings, EquipmentSlot.LEGS, model);
                boolean notAVanillaModel = model != outerModel;
                setModelSlotVisible(model, EquipmentSlot.LEGS);
                boolean flag1 = leggings.hasFoil();
                boolean isDyeable = armorItem instanceof DyeableArmorItem;
                int i = !isDyeable ? 1 : ((DyeableLeatherItem) armorItem).getColor(leggings);
                float r = !isDyeable ? 1 : (float) (i >> 16 & 255) / 255;
                float g = !isDyeable ? 1 : (float) (i >> 8 & 255) / 255;
                float b = !isDyeable ? 1 : (float) (i & 255) / 255;
                renderLeggings(leggings, entity, poseStack, buffer, packedLight, flag1, model, r, g, b, getArmorResource(entity, leggings, EquipmentSlot.LEGS, null), notAVanillaModel);
                if (isDyeable) renderLeggings(leggings, entity, poseStack, buffer, packedLight, flag1, model, 1, 1, 1, getArmorResource(entity, leggings, EquipmentSlot.LEGS, "overlay"), notAVanillaModel);
            }
        }
        poseStack.popPose();
        poseStack.pushPose();
        if (boots.getItem() instanceof ArmorItem armorItem) {
            if (boots.canEquip(EquipmentSlot.FEET, entity)) {
//                HumanoidModel<T> model = outerModel;
                HumanoidModel<T> model = getArmorModel(EquipmentSlot.FEET);
                model = getArmorModelHook(entity, boots, EquipmentSlot.FEET, model);
                boolean notAVanillaModel = model != outerModel;
                setModelSlotVisible(model, EquipmentSlot.FEET);
                boolean flag1 = boots.hasFoil();
                boolean isDyeable = armorItem instanceof DyeableArmorItem;
                int i = !isDyeable ? 1 : ((DyeableLeatherItem) armorItem).getColor(boots);
                float r = !isDyeable ? 1 : (float) (i >> 16 & 255) / 255;
                float g = !isDyeable ? 1 : (float) (i >> 8 & 255) / 255;
                float b = !isDyeable ? 1 : (float) (i & 255) / 255;
                renderBoots(boots, entity, poseStack, buffer, packedLight, flag1, model, r, g, b, getArmorResource(entity, boots, EquipmentSlot.FEET, null), notAVanillaModel);
                if (isDyeable) renderBoots(boots, entity, poseStack, buffer, packedLight, flag1, model, 1, 1, 1, getArmorResource(entity, boots, EquipmentSlot.FEET, "overlay"), notAVanillaModel);
            }
        }
        poseStack.popPose();
    }

    private void renderHelmet(ItemStack stack, LivingEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean glint, HumanoidModel<T> humanoidModel, float red, float green, float blue, ResourceLocation armorResource, boolean notAVanillaModel) {
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBuffer(buffer, RenderType.entityCutoutNoCull(armorResource), false, glint);
        parent.getModel().copyPropertiesTo(humanoidModel);
        setPart(humanoidModel.head).zero();
        setPart(humanoidModel.hat).zero();
        parent.getModel().headList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToHead(part, poseStack);
            humanoidModel.head.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.head, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.HEAD, humanoidModel);
            poseStack.popPose();
        });
    }

    private void renderChestplate(ItemStack stack, LivingEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean glint, HumanoidModel<T> humanoidModel, float red, float green, float blue, ResourceLocation armorResource, boolean notAVanillaModel) {
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBuffer(buffer, RenderType.entityCutoutNoCull(armorResource), false, glint);
        parent.getModel().copyPropertiesTo(humanoidModel);
        setPart(humanoidModel.body).zero();
        setPart(humanoidModel.leftArm).zero();
        setPart(humanoidModel.rightArm).zero();
        parent.getModel().bodyList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToChest(part, poseStack);
            humanoidModel.body.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.body, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.CHEST, humanoidModel);
            poseStack.popPose();
        });
        parent.getModel().leftArmList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToArms(part, poseStack);
            humanoidModel.leftArm.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.leftArm, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.CHEST, humanoidModel);
            poseStack.popPose();
        });
        parent.getModel().rightArmList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToArms(part, poseStack);
            humanoidModel.rightArm.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.rightArm, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.CHEST, humanoidModel);
            poseStack.popPose();
        });
    }

    private void renderLeggings(ItemStack stack, LivingEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean glint, HumanoidModel<T> humanoidModel, float red, float green, float blue, ResourceLocation armorResource, boolean notAVanillaModel) {
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBuffer(buffer, RenderType.entityCutoutNoCull(armorResource), false, glint);
        parent.getModel().copyPropertiesTo(humanoidModel);
        setPart(humanoidModel.body).zero();
        setPart(humanoidModel.leftLeg).zero();
        setPart(humanoidModel.rightLeg).zero();
        parent.getModel().bodyList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToChest(part, poseStack);
            humanoidModel.body.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.body, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.LEGS, humanoidModel);
            poseStack.popPose();
        });
        parent.getModel().leftLegList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToLegs(part, poseStack);
            humanoidModel.leftLeg.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.leftLeg, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.LEGS, humanoidModel);
            poseStack.popPose();
        });
        parent.getModel().rightLegList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToLegs(part, poseStack);
            humanoidModel.rightLeg.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.rightLeg, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.LEGS, humanoidModel);
            poseStack.popPose();
        });
    }

    private void renderBoots(ItemStack stack, LivingEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean glint, HumanoidModel<T> humanoidModel, float red, float green, float blue, ResourceLocation armorResource, boolean notAVanillaModel) {
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBuffer(buffer, RenderType.entityCutoutNoCull(armorResource), false, glint);
        parent.getModel().copyPropertiesTo(humanoidModel);
        setPart(humanoidModel.leftLeg).zero();
        setPart(humanoidModel.rightLeg).zero();
        parent.getModel().leftLegList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToLegs(part, poseStack);
            humanoidModel.leftLeg.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.leftLeg, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.FEET, humanoidModel);
            poseStack.popPose();
        });
        parent.getModel().rightLegList().forEach(part -> {
            poseStack.pushPose();
            parent.getModel().translateToLegs(part, poseStack);
            humanoidModel.rightLeg.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, red, green, blue, 1);
            renderTrim(humanoidModel.rightLeg, stack, entity, poseStack, buffer, packedLight, glint, EquipmentSlot.FEET, humanoidModel);
            poseStack.popPose();
        });
    }

    private void renderTrim(ModelPart part, ArmorMaterial material, PoseStack poseStack, MultiBufferSource buffer, int packedLight, ArmorTrim trim, boolean innerTexture) {
        TextureAtlasSprite textureatlassprite = armorTrimAtlas.getSprite(innerTexture ? trim.innerTexture(material) : trim.outerTexture(material));
        VertexConsumer vertexconsumer = textureatlassprite.wrap(buffer.getBuffer(Sheets.armorTrimsSheet()));
        part.render(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
    }

    private void renderTrim(ModelPart part, ItemStack item, LivingEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean glintIn, EquipmentSlot equipmentSlot, HumanoidModel modelIn) {
        if (item.getItem() instanceof ArmorItem armorItem) {
            ArmorTrim.getTrim(entity.level().registryAccess(), item).ifPresent((trim) -> renderTrim(part, armorItem.getMaterial(), poseStack, buffer, packedLight, trim, usesInnerModel(equipmentSlot)));
        }
    }

//    private void renderGlint(PoseStack poseStack, MultiBufferSource buffer, int packedLight, HumanoidModel<T> model) {
//        renderGlint(poseStack, buffer, packedLight, model);
//    }

    private void renderGlint(PoseStack poseStack, MultiBufferSource buffer, int packedLight, Model model) {
        model.renderToBuffer(poseStack, buffer.getBuffer(RenderType.armorEntityGlint()), packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
    }

    private HumanoidModel<T> getArmorModel(EquipmentSlot slot) {
        return usesInnerModel(slot) ? innerModel : outerModel;
    }

    private boolean usesInnerModel(EquipmentSlot slot) { return slot == EquipmentSlot.LEGS; }

    protected void setModelSlotVisible(HumanoidModel<T> model, EquipmentSlot slotIn) {
        setModelVisible(model);
        switch (slotIn) {
            case HEAD:
                model.head.visible = true;
                model.hat.visible = true;
                break;
            case CHEST:
                model.body.visible = true;
                model.rightArm.visible = true;
                model.leftArm.visible = true;
                break;
            case LEGS:
                model.body.visible = true;
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
                break;
            case FEET:
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
        }
    }

    protected void setModelVisible(HumanoidModel<T> model) {
        model.setAllVisible(false);
    }

    protected HumanoidModel<T> getArmorModelHook(LivingEntity entity, ItemStack itemStack, EquipmentSlot slot, HumanoidModel<T> model) {
        Model basicModel = ForgeHooksClient.getArmorModel(entity, itemStack, slot, model);
        return basicModel instanceof HumanoidModel ? (HumanoidModel<T>) basicModel : model;
    }

    public ResourceLocation getArmorResource(net.minecraft.world.entity.Entity entity, ItemStack stack, EquipmentSlot slot, @javax.annotation.Nullable String type) {
        ArmorItem item = (ArmorItem) stack.getItem();
        String texture = item.getMaterial().getName();
        String domain = "minecraft";
        int idx = texture.indexOf(':');
        if (idx != -1) {
            domain = texture.substring(0, idx);
            texture = texture.substring(idx + 1);
        }
        String s1 = String.format("%s:textures/models/armor/%s_layer_%d%s.png", domain, texture, (usesInnerModel(slot) ? 2 : 1), type == null ? "" : String.format("_%s", type));

        s1 = ForgeHooksClient.getArmorTexture(entity, stack, s1, slot, type);
        ResourceLocation resourcelocation = ARMOR_TEXTURE_RES_MAP.get(s1);

        if (resourcelocation == null) {
            resourcelocation = ResourceLocation.parse(s1);
            ARMOR_TEXTURE_RES_MAP.put(s1, resourcelocation);
        }

        return resourcelocation;
    }
}