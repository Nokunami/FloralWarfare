package nokunami.floral_warfare.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.FlowerHeadGiftRibbonCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.ShadesFlowerHeadCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.TestFlowerHeadCosmetic;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.item.PlantCosmeticItem;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.id;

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
    static ShadesFlowerHeadCosmetic<?> shadesCosmetic;

    void initializeModels() {
    }

    public FWCustomItemRenderer() {
//        super(mcInst.getBlockEntityRenderDispatcher(), mcInst.getEntityModels());
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
        initialized = true;
        EntityModelSet bake = Minecraft.getInstance().getEntityModels();
        testCosmetic = new TestFlowerHeadCosmetic<>(bake.bakeLayer(FWModelLayers.TEST_FLOWER_HEAD_COSMETIC));
        giftRibbonCosmetic = new FlowerHeadGiftRibbonCosmetic<>(bake.bakeLayer(FWModelLayers.GIFT_RIBBON_COSMETIC));
        shadesCosmetic = new ShadesFlowerHeadCosmetic<>(bake.bakeLayer(FWModelLayers.SHADES_COSMETIC));
        blockEntityRenderDispatcher = Minecraft.getInstance().getBlockEntityRenderDispatcher();
    }

    @Override
    public void renderByItem(@NotNull ItemStack stack, @NotNull ItemDisplayContext displayContext, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, int packedOverlay) {
        float partialTick = Minecraft.getInstance().getPartialTick();
        boolean left = itemDisplayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;

        int tick;
        if(Minecraft.getInstance().player == null || Minecraft.getInstance().isPaused()){
            tick = ticksExisted;
        }else{
            tick = Minecraft.getInstance().player.tickCount;
        }
        Item item = stack.getItem();

        if (item instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            BlockState blockState = block.defaultBlockState();
            if (blockState.is(FWBlocks.ZEN_BEACON.get())) {
                if (displayContext == ItemDisplayContext.GUI) {
                    poseStack.translate(0, 0.25, 0);
                    poseStack.mulPose(Axis.XP.rotationDegrees(30));
                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
                    poseStack.scale(0.675F, 0.675F, 0.675F);
                } else if (displayContext == ItemDisplayContext.GROUND) {
                    poseStack.translate(0.375, 0.375, 0.375);
                    poseStack.scale(0.25F, 0.25F, 0.25F);
                } else if (displayContext.firstPerson()) {
                    poseStack.translate(0, -0.5, 0);
                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
                } else {
                    poseStack.scale(0.45F, 0.45F, 0.45F);
                    poseStack.translate(0.25, 1.25, 0.9);
                    poseStack.mulPose(Axis.XP.rotationDegrees(75F));
                    poseStack.mulPose(Axis.YP.rotationDegrees(45));
                }
                blockEntityRenderDispatcher.renderItem(zenBeacon, poseStack, buffer, packedLight, packedOverlay);
            }
        }
        if (item == FWItems.TEST_FLOWER_HEAD_COSMETIC.get()) {
            poseStack.pushPose();
            poseStack.translate(0.5, -1, 0.4375);
            VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, RenderType.entityCutoutNoCullZOffset(id("textures/entity/test_cosmetic.png")), false, stack.hasFoil());
            testCosmetic.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1 ,1);
            poseStack.popPose();
        }
        if (item == FWItems.GIFT_RIBBON_COSMETIC.get()) {
            renderBasicFlowerHead(giftRibbonCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        }
        if (item == FWItems.RED_SHADES_COSMETIC.get()) {
            renderBasicFlowerHead(shadesCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        }
        if (item == FWItems.BLUE_SHADES_COSMETIC.get()) {
            renderBasicFlowerHead(shadesCosmetic, stack, poseStack, buffer, packedLight, packedOverlay);
        }
    }

    public void renderBasicFlowerHead(Model model, ItemStack stack, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        poseStack.translate(0.5, -1, 0.4375);
        VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(buffer, RenderType.entityCutoutNoCullZOffset(getTexture(stack)), false, stack.hasFoil());
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1 ,1);
        poseStack.popPose();
    }

    public ResourceLocation getTexture(ItemStack stack) {
        String name = stack.getItem().toString();
        return stack.getItem() instanceof PlantCosmeticItem cosmeticItem ? id("textures/entity/cosmetics/" + cosmeticItem.getType().getId() + "/" + name + ".png") : id("textures/entity/test_cosmetic.png");
    }
}
