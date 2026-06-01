package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.ItemLayerModelBuilder;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.item.FWItemPredicate;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.id;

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

        generatedItem(FWItems.PLANT_COMMAND_ITEM);

//        generatedItem(FWItems.SUNFLOWER_SEED_COOKIE);
        generatedItem(FWItems.PEA_SOUP);

        itemWithCustomModel(FWItems.ZombieItems.BRAIN_FLAG, id("item/flag_model"));
        itemWithCustomModel(FWItems.ZombieItems.SAFETY_CONE, id("item/basic_cone_model"));
        itemWithCustomModel(FWItems.ZombieItems.STAINED_BUCKET, id("item/basic_bucket_model"));

        generatedItem(FWItems.FERTILIZER);

//        zombieArmor(FWItems.ZombieItems.SAFETY_CONE, id("item/basic_cone_model").toString(), new zombieArmor().degradation(0.6, id("item/basic_cone_1_model").toString(), 0.3, id("item/basic_cone_2_model").toString()));

        plantSeedPackets();
    }

    void plantSeedPackets() {
        seedPacket(FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CHERRY_BOMB_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.WALL_NUT_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.POTATO_MINE_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SNOW_PEA_SEED_PACKET);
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
        seedPacket(FWItems.PlantSeedPackets.TALL_NUT_SEED_PACKET);

//        seedPacket(FWItems.PlantSeedPackets.SEA_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.PLANTERN_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CACTUS_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.BLOVER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPLIT_PEA_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.STARFRUIT_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.PUMPKIN_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.MAGNET_SHROOM_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.CABBAGE_PULT_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.FLOWER_POT_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.KERNEL_PULT_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.COFFEE_BEAN_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GARLIC_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.UMBRELLA_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.MARIGOLD_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.MELON_PULT_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GLOOM_SHROOM_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.WINTER_MELON_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GOLD_MAGNET_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPIKEROCK_SEED_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.COB_CANNON_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.GATLING_PEA_UPGRADE_PACKET);
        seedPacket(FWItems.PlantSeedPackets.TWIN_SUNFLOWER_UPGRADE_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GLOOM_SHROOM_UPGRADE_PACKET);
        seedPacket(FWItems.PlantSeedPackets.CATTAIL_UPGRADE_PACKET);
        seedPacket(FWItems.PlantSeedPackets.WINTER_MELON_UPGRADE_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.GOLD_MAGNET_UPGRADE_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.SPIKEROCK_UPGRADE_PACKET);
//        seedPacket(FWItems.PlantSeedPackets.COB_CANNON_UPGRADE_PACKET);

        seedPacket(FWItems.PlantSeedPackets.EXPLODE_O_NUT_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.ELECTRO_PEA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.CURENDULA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.SOLAR_PEA_SEED_PACKET);

        seedPacket(FWItems.PlantSeedPackets.GHOST_PEPPER_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SNAPDRAGON_SEED_PACKET);
        seedPacket(FWItems.PlantSeedPackets.SHADOW_PEA_SEED_PACKET);

        builtinModel(FWItems.TEST_FLOWER_HEAD_COSMETIC);
        builtinModel(FWItems.GIFT_RIBBON_COSMETIC);
        builtinModel(FWItems.RED_SHADES_COSMETIC);
        builtinModel(FWItems.BLUE_SHADES_COSMETIC);
    }

    public String name(Supplier<? extends Item> item) { return "item/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }
    public String name(Supplier<? extends Item> item, String loc) { return "item/" + loc + "/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }

    public void builtinModel(Supplier<? extends Item> item) {
        getBuilder(name(item)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }

    public void itemWithCustomModel(Supplier<Item> item, ResourceLocation customModel) {
        itemWithCustomModel(item, customModel.toString());
    }

    public void itemWithCustomModel(Supplier<Item> item, String customModel) {
        generatedItem(item, "_gui");

        withExistingParent(name(item), "item/handheld").customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_handheld", customModel)
                        .texture("layer0", modLoc(name(item) + "_handheld"))))

                .perspective(ItemDisplayContext.GUI, nested().parent(getExistingFile(id(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.GROUND, nested().parent(getExistingFile(id(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.FIXED, nested().parent(getExistingFile(id(name(item) + "_gui"))))
        ;
//        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
//        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
//                .base(nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_gui"))))
//                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_model"))));
    }

    public void zombieArmor(Supplier<Item> item, String customModel, zombieArmor stuff) {
        //Base
        if (stuff.firstModel) {
            zombieArmorWhole(item, "_1", "_1", stuff.firstModelM);
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_1"))).end();
        }
        if (stuff.secondModel) {
            zombieArmorWhole(item, "_1", "_1", stuff.firstModelM);
            zombieArmorWhole(item, "_2", "_2", stuff.secondModelM);
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_1"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.secondModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_2"))).end();
        }
        if (stuff.thirdModel) {
            zombieArmorWhole(item, "_1", "_1", stuff.firstModelM);
            zombieArmorWhole(item, "_2", "_2", stuff.secondModelM);
            zombieArmorWhole(item, "_3", "_3", stuff.thirdModelM);
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_1"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.secondModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_2"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.thirdModelP)
                    .model(getExistingFile(modLoc("item/" + name(item) + "_3"))).end();
        }
    }

    public ItemModelBuilder zombieArmorWhole(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1 + "_head", customModel).texture("layer0", modLoc(name(item) + suffix1 + "_head"));

        return withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(id(name(item) + "_head")))).end();
    }

    public void zombieArmorHead(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(id(name(item) + "_head"))));
    }
    public void zombieArmorGui(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1, customModel).texture("layer0", modLoc(name(item) + suffix1));
    }

    public void zombieArmor(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1 + "_head", customModel).texture("layer0", modLoc(name(item) + suffix1 + "_head"));

        withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(id(name(item) + "_head"))));
    }

    public void peaItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(id(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(id(FWID, name(item) + "_model"))));
    }

    public void sunItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(id(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(id(FWID, name(item) + "_model")))).end()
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

    public static class zombieArmor {
        boolean firstModel = false;
        float firstModelP = 0.6F;
        String firstModelM;
        boolean secondModel = false;
        float secondModelP = 0.3F;
        String secondModelM;
        boolean thirdModel = false;
        float thirdModelP;
        String thirdModelM;

        public zombieArmor degradation(double value, String string) {
            firstModel = true;
            firstModelP = (float) value;
            firstModelM = string;
            return this;
        }

        public zombieArmor degradation(double value1, String string1, double value2, String string2) {
            firstModel = true;
            firstModelP = (float) value1;
            firstModelM = string1;
            secondModel = true;
            secondModelP = (float) value2;
            firstModelM = string2;
            return this;
        }

        public zombieArmor degradation(double value1, String string1, double value2, String string2, double value3, String string3) {
            firstModel = true;
            firstModelP = (float) value1;
            firstModelM = string1;
            secondModel = true;
            secondModelP = (float) value2;
            firstModelM = string2;
            thirdModel = true;
            thirdModelP = (float) value3;
            firstModelM = string3;
            return this;
        }
    }
}
