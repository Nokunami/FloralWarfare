package nokunami.floral_warfare.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.items.MalletModel;
import nokunami.floral_warfare.client.model.items.WateringCanModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.FlowerHeadGiftRibbonCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.TestFlowerHeadCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.CrownPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.LeprechaunPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.TopHatPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.sunflower.SunflowerShadesCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.sunflower.TopHatSunflowerCosmeticModel;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.item.MalletItem;
import nokunami.floral_warfare.common.item.PlantCosmeticItem;
import nokunami.floral_warfare.common.item.WateringCanItem;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWCustomItemRenderer extends BlockEntityWithoutLevelRenderer {
    public static Minecraft mcInst = Minecraft.getInstance();
    public static int ticksExisted = 0;
    public static boolean initialized;
    public ItemDisplayContext itemDisplayContext;
    private final BlockEntityRenderDispatcher blockEntityRenderDispatcher;

    private final ConduitBlockEntity conduit = new ConduitBlockEntity(BlockPos.ZERO, Blocks.CONDUIT.defaultBlockState());
    private final ZenBeaconBlockEntity zenBeacon = new ZenBeaconBlockEntity(BlockPos.ZERO, FWBlocks.ZEN_BEACON.get().defaultBlockState());

    static TestFlowerHeadCosmetic<?> testCosmetic;
    static FlowerHeadGiftRibbonCosmetic<?> giftRibbonCosmetic;
//    static ShadesFlowerHeadCosmetic<?> shadesCosmetic;
    static SunflowerShadesCosmeticModel<?> shadesCosmetic;
    static TopHatSunflowerCosmeticModel<?> topHatSunflowerCosmetic;
    static TopHatPeaHeadCosmeticModel<?> topHatPeaCosmetic;
    static CrownPeaHeadCosmeticModel<?> crownPeaCosmetic;
    static LeprechaunPeaHeadCosmeticModel<?> leprechaunPeaCosmetic;

    static WateringCanModel<?> wateringCanModel;
    static WateringCanModel<?> wateringCanWaterModel;
    static MalletModel<?> malletModel;

    void initializeModels() {
    }

    public FWCustomItemRenderer() {
//        super(mcInst.getBlockEntityRenderDispatcher(), mcInst.getEntityModels());
        super(mcInst.getBlockEntityRenderDispatcher(), mcInst.getEntityModels());
        initialized = true;
        EntityModelSet bake = mcInst.getEntityModels();
        testCosmetic = new TestFlowerHeadCosmetic<>(bake.bakeLayer(FWModelLayers.TEST_FLOWER_HEAD_COSMETIC));
        giftRibbonCosmetic = new FlowerHeadGiftRibbonCosmetic<>(bake.bakeLayer(FWModelLayers.GIFT_RIBBON_COSMETIC));
//        shadesCosmetic = new ShadesFlowerHeadCosmetic<>(bake.bakeLayer(FWModelLayers.SHADES_COSMETIC));
        shadesCosmetic = new SunflowerShadesCosmeticModel<>(bake.bakeLayer(FWModelLayers.SHADES_COSMETIC));
        topHatSunflowerCosmetic = new TopHatSunflowerCosmeticModel<>(bake.bakeLayer(FWModelLayers.TOP_HAT_SUNFLOWER_COSMETIC));
        topHatPeaCosmetic = new TopHatPeaHeadCosmeticModel<>(bake.bakeLayer(FWModelLayers.TOP_HAT_PEA_COSMETIC));
        crownPeaCosmetic = new CrownPeaHeadCosmeticModel<>(bake.bakeLayer(FWModelLayers.CROWN_PEA_COSMETIC));
        leprechaunPeaCosmetic = new LeprechaunPeaHeadCosmeticModel<>(bake.bakeLayer(FWModelLayers.LEPRECHAUN_PEA_COSMETIC));

        wateringCanModel = new WateringCanModel<>(bake.bakeLayer(FWModelLayers.WATERING_CAN));
        wateringCanWaterModel = new WateringCanModel<>(bake.bakeLayer(FWModelLayers.WATERING_CAN_WATER));
        malletModel = new MalletModel<>(bake.bakeLayer(FWModelLayers.MALLET));

        blockEntityRenderDispatcher = mcInst.getBlockEntityRenderDispatcher();
    }

    @Override
    public void renderByItem(@NotNull ItemStack stack, @NotNull ItemDisplayContext displayContext, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, int packedOverlay) {
        float partialTick = mcInst.getPartialTick();
        boolean left = displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
//        boolean firstPerson = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || displayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
        var player = mcInst.player;

        int tick;
        if(player == null || mcInst.isPaused())
            tick = ticksExisted;
        else tick = player.tickCount;
        Item item = stack.getItem();

        if (item instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            BlockState blockState = block.defaultBlockState();
            BlockEntity blockEntity = null;
            if (blockState.is(FWBlocks.ZEN_BEACON.get())) {
                blockEntity = zenBeacon;
//                if (displayContext == ItemDisplayContext.GUI) {
//                    poseStack.translate(0, 0.25, 0);
//                    poseStack.mulPose(Axis.XP.rotationDegrees(30));
//                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
//                    poseStack.scale(0.675F, 0.675F, 0.675F);
//                } else if (displayContext == ItemDisplayContext.GROUND) {
//                    poseStack.translate(0.375, 0.375, 0.375);
//                    poseStack.scale(0.25F, 0.25F, 0.25F);
//                } else if (displayContext.firstPerson()) {
//                    poseStack.translate(0, -0.5, 0);
//                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
//                } else {
//                    poseStack.scale(0.45F, 0.45F, 0.45F);
//                    poseStack.translate(0.25, 1.25, 0.9);
//                    poseStack.mulPose(Axis.XP.rotationDegrees(75F));
//                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
//                }
            }
            if (blockEntity != null)
                blockEntityRenderDispatcher.renderItem(blockEntity, poseStack, buffer, packedLight, packedOverlay);
        }
        if (is(stack, FWItems.PlantCosmetics.TEST_FLOWER_HEAD_COSMETIC)) {
            poseStack.pushPose();
            poseStack.translate(0.5, -1, 0.4375);
            VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, RenderType.entityCutoutNoCullZOffset(fwId("textures/entity/test_cosmetic.png")), false, stack.hasFoil());
            testCosmetic.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1 ,1);
            poseStack.popPose();
        }
        if (is(stack, FWItems.PlantCosmetics.GIFT_RIBBON_COSMETIC))
            renderPlantCosmetic(giftRibbonCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        if (is(stack, FWItems.PlantCosmetics.RED_SHADES_COSMETIC) || is(stack, FWItems.PlantCosmetics.BLUE_SHADES_COSMETIC) || is(stack, FWItems.PlantCosmetics.LINED_SHADES_COSMETIC))
            renderPlantCosmetic(shadesCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        if (is(stack, FWItems.PlantCosmetics.TOP_HAT_SUNFLOWER_COSMETIC))
            renderPlantCosmetic(topHatSunflowerCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        if (is(stack, FWItems.PlantCosmetics.TOP_HAT_PEA_COSMETIC))
            renderPlantCosmetic(topHatPeaCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        if (is(stack, FWItems.PlantCosmetics.CROWN_PEA_COSMETIC))
            renderPlantCosmetic(crownPeaCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        if (is(stack, FWItems.PlantCosmetics.LEPRECHAUN_PEA_COSMETIC))
            renderPlantCosmetic(leprechaunPeaCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);

        if (is(stack, FWItems.WATERING_CAN) || is(stack, FWItems.GOLDEN_WATERING_CAN)) {
            Potion potion = PotionUtils.getPotion(stack);
            boolean isPotion = !(potion == Potions.WATER || potion == Potions.EMPTY);
            int waterLevel = WateringCanItem.getWaterLevel(stack);
            int maxWaterLevel = item instanceof WateringCanItem wateringCanItem ? wateringCanItem.getWaterLimit(stack) : 1;
            float waterPercent = (float) waterLevel / maxWaterLevel;

            poseStack.pushPose();
            poseStack.translate(0, 0, 0);
//            if (stack.is(FWItems.GOLDEN_WATERING_CAN.get())) {
//                if (displayContext.firstPerson()) {
//                    poseStack.mulPose(Axis.XP.rotationDegrees(-12));
//                    poseStack.mulPose(Axis.ZP.rotationDegrees(180));
//                    poseStack.translate(-0.5, -1.3, 0.15);
//                } else {
//                    poseStack.mulPose(Axis.XP.rotationDegrees(isUsingItem ? -10 : 90));
//                    poseStack.mulPose(Axis.ZP.rotationDegrees(180));
//                    poseStack.translate(-0.5, isUsingItem ? -1.2 : -1.4, isUsingItem ? 0.4 : -0.4);
//                }
//            }
            VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, FWRenderType.cutoutNoCullZOffsetTranslucent(getItemTexture(stack)), false, stack.hasFoil());
            wateringCanModel.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1 ,1);
            if (waterLevel > 0) {
                VertexConsumer water = ItemRenderer.getArmorFoilBuffer(buffer, FWRenderType.cutoutNoCullZOffsetTranslucent(getWateringCanWater(tick / 10 % 4)), false, isPotion);
                int color = PotionUtils.getColor(potion);
                float r = (float) ((color >> 16) & 0xFF) / 256;
                float g = (float) ((color >> 8) & 0xFF) / 256;
                float b = (float) (color & 0xFF) / 256;
                wateringCanWaterModel.setWaterLevel(waterPercent);
                wateringCanWaterModel.renderToBuffer(poseStack, water, packedLight, packedOverlay, r, g, b, 0.5F);
            }
            poseStack.popPose();
        }
        if (item instanceof MalletItem) {
            VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, FWRenderType.cutoutNoCullZOffsetTranslucent(getItemTexture(stack)), false, stack.hasFoil());
            malletModel.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1, 1);
        }
    }

    private boolean is(ItemStack stack, Supplier<Item> item) { return is(stack, item.get()); }
    private boolean is(ItemStack stack, Item item) { return stack.is(item); }

    public void renderPlantCosmetic(Model model, ItemStack stack, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        poseStack.translate(0.5, -1, 0.4375);
        VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, FWRenderType.cutoutNoCullZOffsetTranslucent(getCosmeticTexture(stack, false)), false, stack.hasFoil());
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1 ,1);
        if (stack.getItem() instanceof DyeableLeatherItem dyeable) {
            int color = dyeable.getColor(stack);
            VertexConsumer dyeVC = ItemRenderer.getArmorFoilBuffer(buffer, FWRenderType.cutoutNoCullZOffsetTranslucent(getCosmeticTexture(stack, true)), false, stack.hasFoil());
            float r = (float) ((color >> 16) & 255) / 255.0F;
            float g = (float) ((color >> 8) & 255) / 255.0F;
            float b = (float) (color & 255) / 255.0F;
            model.renderToBuffer(poseStack, dyeVC, packedLight, packedOverlay, r, g, b ,1);
        }
        poseStack.popPose();
    }

    public ResourceLocation getCosmeticTexture(ItemStack stack, boolean dyeable) {
        return stack.getItem() instanceof PlantCosmeticItem p && !p.getTypes().isEmpty() ? p.texturePath(stack, dyeable) : fwId("textures/entity/test_cosmetic.png");
    }

    public ResourceLocation getItemTexture(ItemStack stack) { return fwId("textures/item/" + stack.getItem() + "_handheld.png"); }
    public ResourceLocation getWateringCanWater(int i) { return fwId("textures/item/watering_can_water_" + i + ".png"); }
}