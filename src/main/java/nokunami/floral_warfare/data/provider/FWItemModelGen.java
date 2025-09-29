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
        peaItem(FWItems.FROSTED_PEA_SEED);
        peaItem(FWItems.BLAZING_PEA_SEED);
        peaItem(FWItems.CHARRED_PEA_SEED);
        peaItem(FWItems.SPORE);
        peaItem(FWItems.SUN);
        generatedItem(FWItems.RADIANT_SUN);
        handheldItem(FWItems.GARDENING_SHOVEL);

        generatedItem(FWItems.SEED_PACKET);
        generatedItem(FWItems.PEASHOOTER_SEED_PACKET);
        generatedItem(FWItems.SUNFLOWER_SEED_PACKET);
        generatedItem(FWItems.CHERRY_BOMB_SEED_PACKET);
        generatedItem(FWItems.WALL_NUT_SEED_PACKET);
        generatedItem(FWItems.POTATO_MINE_SEED_PACKET);
        generatedItem(FWItems.SNOWPEA_SEED_PACKET);
        generatedItem(FWItems.CHOMPER_SEED_PACKET);
        generatedItem(FWItems.REPEATER_SEED_PACKET);

        generatedItem(FWItems.PUFF_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.SUN_SHROOM_SEED_PACKET);
        generatedItem(FWItems.FUME_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.GRAVE_BUSTER_SEED_PACKET);
//        generatedItem(FWItems.HYPNO_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.SCAREDY_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.ICE_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.DOOM_SHROOM_SEED_PACKET);

//        generatedItem(FWItems.LILY_PAD_SEED_PACKET);
//        generatedItem(FWItems.SQUASH_SEED_PACKET);
//        generatedItem(FWItems.THREEPEATER_SEED_PACKET);
//        generatedItem(FWItems.TANGLE_KELP_SEED_PACKET);
//        generatedItem(FWItems.JALAPENO_SEED_PACKET);
//        generatedItem(FWItems.SPIKEWEED_SEED_PACKET);
//        generatedItem(FWItems.TORCHWOOD_SEED_PACKET);
//        generatedItem(FWItems.TALL_NUT_SEED_PACKET);

//        generatedItem(FWItems.SEA_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.PLANTERN_SEED_PACKET);
//        generatedItem(FWItems.CACTUS_SEED_PACKET);
//        generatedItem(FWItems.BLOVER_SEED_PACKET);
//        generatedItem(FWItems.SPLIT_PEA_SEED_PACKET);
//        generatedItem(FWItems.STARFRUIT_SEED_PACKET);
        generatedItem(FWItems.PUMPKIN_SEED_PACKET);
//        generatedItem(FWItems.MAGNET_SHROOM_SEED_PACKET);

//        generatedItem(FWItems.CABBAGE_PULT_SEED_PACKET);
//        generatedItem(FWItems.FLOWER_POT_SEED_PACKET);
//        generatedItem(FWItems.KERNEL_PULT_SEED_PACKET);
//        generatedItem(FWItems.COFFEE_BEAN_SEED_PACKET);
//        generatedItem(FWItems.GARLIC_SEED_PACKET);
//        generatedItem(FWItems.UMBRELLA_SEED_PACKET);
//        generatedItem(FWItems.MARIGOLD_SEED_PACKET);
//        generatedItem(FWItems.MELON_PULT_SEED_PACKET);

        generatedItem(FWItems.GATLING_PEA_SEED_PACKET);
//        generatedItem(FWItems.TWIN_SUNFLOWER_SEED_PACKET);
//        generatedItem(FWItems.GLOOM_SHROOM_SEED_PACKET);
//        generatedItem(FWItems.CATTAIL_SEED_PACKET);
//        generatedItem(FWItems.WINTER_MELON_SEED_PACKET);
//        generatedItem(FWItems.GOLD_MAGNET_SEED_PACKET);
//        generatedItem(FWItems.SPIKEROCK_SEED_PACKET);
//        generatedItem(FWItems.COB_CANNON_SEED_PACKET);

        generatedItem(FWItems.EXPLODE_O_NUT_SEED_PACKET);

        generatedItem(FWItems.FIRE_PEA_SEED_PACKET);
//        generatedItem(FWItems.ELECTRO_PEA_SEED_PACKET);
    }

    private String name(Supplier<Item> item) {
        return "item/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath();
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

    public ItemModelBuilder customModel(Supplier<Item> item, String suffix, String modelLoc, String layer0) {
        return withExistingParent(name(item) + suffix, modelLoc)
                .texture("layer0", layer0);
    }

    public ItemModelBuilder customModel(Supplier<Item> item, String modelLoc, String layer0) {
        return withExistingParent(name(item), modelLoc)
                .texture("layer0", layer0);
    }
}
