package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.loaders.ItemLayerModelBuilder;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWItemModelGen extends ItemModelProvider {
    private static final String genModel = "minecraft:generated";
    private static final String handheldModel = "minecraft:handheld";

    public FWItemModelGen(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        peaItem(FWItems.PEA_SEED);
        peaItem(FWItems.CHILLED_PEA_SEED);
        peaItem(FWItems.BLAZING_PEA_SEED);
        peaItem(FWItems.CHARRED_PEA_SEED);
        peaItem(FWItems.SPORE);
        peaItem(FWItems.SUN);
        generatedItem(FWItems.RADIANT_SUN);
        handheldItem(FWItems.GARDENING_SHOVEL);

        handheldItem(FWItems.WATERING_CAN);
        handheldItem(FWItems.GOLDEN_WATERING_CAN);

        generatedItem(FWItems.SUN_POUCH);

        generatedItem(FWItems.SEED_PACKET);

        generatedItem(FWItems.SPROUT);
        generatedItem(FWItems.PEA_SPROUT);
        generatedItem(FWItems.SUN_SPROUT);
        generatedItem(FWItems.LATENT_SPROUT);
        generatedItem(FWItems.SHROOM_SPROUT);

        generatedItem(FWItems.SPROUTENTIAL);

        generatedItem(FWItems.SUN_BOMB);
        generatedItem(FWItems.ICY_SUN_BOMB);

        seedPacket(FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CHERRY_BOMB_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.WALL_NUT_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.POTATO_MINE_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SNOWPEA_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CHOMPER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.REPEATER_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.PUFF_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SUN_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.FUME_SHROOM_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GRAVE_BUSTER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.HYPNO_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SCAREDY_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.DOOM_SHROOM_SEED_PACKET);

//        seedPacket(FWItems.PlantSeedPackets.LILY_PAD_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SQUASH_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.THREEPEATER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.TANGLE_KELP_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.JALAPENO_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPIKEWEED_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.TORCHWOOD_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.TALL_NUT_SEED_PACKET);

//        seedPacket(FWItems.PlantSeedPackets.SEA_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.PLANTERN_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.CACTUS_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.BLOVER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPLIT_PEA_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.STARFRUIT_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.PUMPKIN_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.MAGNET_SHROOM_SEED_PACKET);

//        seedPacket(FWItems.PlantSeedPackets.CABBAGE_PULT_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.FLOWER_POT_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.KERNEL_PULT_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.COFFEE_BEAN_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GARLIC_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.UMBRELLA_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.MARIGOLD_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.MELON_PULT_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GLOOM_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.WINTER_MELON_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GOLD_MAGNET_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPIKEROCK_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.COB_CANNON_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.EXPLODE_O_NUT_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.ELECTRO_PEA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.CURENDULA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET);
    }

    private String name(Supplier<Item> item) {
        return "item/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath();
    }

    private String name(Supplier<Item> item, String loc) {
        return "item/" + loc + "/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath();
    }

    public void peaItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_model"))));
    }

    public void sunItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_model")))).end()
                .customLoader(ItemLayerModelBuilder::begin).emissive(15, 15, 0);
    }

    public ItemModelBuilder generatedItem(Supplier<Item> item, String suffix) {
        return customModel(item, suffix, genModel, name(item) + suffix);
    }

    public ItemModelBuilder generatedItem(Supplier<Item> item) {
        return customModel(item, "", genModel, name(item));
    }

    public ItemModelBuilder handheldItem(Supplier<Item> item) {
        return customModel(item, "", handheldModel, name(item));
    }

    public void seedPacket(Supplier<Item> item) {
        customModel(item, "", genModel, name(item, "packet"));
    }

    public ItemModelBuilder customModel(Supplier<Item> item, String suffix, String modelLoc, String layer0) {
        return withExistingParent(name(item) + suffix, modelLoc)
                .texture("layer0", layer0);
    }

    public ItemModelBuilder customModel(Supplier<Item> item, String modelLoc, String layer0) {
        return withExistingParent(name(item), modelLoc)
                .texture("layer0", layer0);
    }
}
