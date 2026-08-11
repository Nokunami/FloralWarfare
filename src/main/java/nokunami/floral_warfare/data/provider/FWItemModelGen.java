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
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.item.FWItemPredicate;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.registries.FWItems.PlantSeedPackets.*;

public class FWItemModelGen extends ItemModelProvider {
    public static final String genModel = "minecraft:generated";
    public static final String handheldModel = "minecraft:handheld";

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

//        handheldItem(FWItems.WATERING_CAN);
//        handheldItem(FWItems.GOLDEN_WATERING_CAN);
        wateringCan(FWItems.WATERING_CAN);
        wateringCan(FWItems.GOLDEN_WATERING_CAN);

        generatedItem(FWItems.SUN_POUCH);

        itemWithCustomModel(FWItems.MALLET_ITEM, FloralWarfare.fwId("item/mallet_model"));

//        generatedItem(FWItems.SEED_PACKET);

        generatedItem(FWItems.SPROUT);
        generatedItem(FWItems.PEA_SPROUT);
//        generatedItem(FWItems.SUN_SPROUT);
//        generatedItem(FWItems.LATENT_SPROUT);
        generatedItem(FWItems.SHROOM_SPROUT);

//        generatedItem(FWItems.SPROUTENTIAL);

        generatedItem(FWItems.SUN_BOMB);
        generatedItem(FWItems.ICY_SUN_BOMB);
        generatedItem(FWItems.ZAPPY_SUN_BOMB);

//        generatedItem(FWItems.PLANT_MEGAPHONE);
        itemWithCustomModel(FWItems.PLANT_MEGAPHONE, FloralWarfare.fwId("item/plant_megaphone_model"));
//        plantMegaphone(FWItems.PLANT_MEGAPHONE);

//        generatedItem(FWItems.SUNFLOWER_SEED_COOKIE);
        generatedItem(FWItems.PEA_SOUP);

        itemWithCustomModel(FWItems.ZombieItems.BRAIN_FLAG, FloralWarfare.fwId("item/flag_model"));
        zombieArmor(FWItems.ZombieItems.SAFETY_CONE,
                FloralWarfare.fwId("item/basic_cone_model").toString(),
                new zombieArmor()
                        .degradation1(FloralWarfare.fwId("item/basic_cone_1_model").toString())
                        .degradation2(FloralWarfare.fwId("item/basic_cone_2_model").toString())
        );
        zombieArmor(FWItems.ZombieItems.STAINED_BUCKET,
                FloralWarfare.fwId("item/basic_bucket_model").toString(),
                new zombieArmor()
                        .degradation1(FloralWarfare.fwId("item/basic_bucket_model").toString())
                        .degradation2(FloralWarfare.fwId("item/basic_bucket_model").toString())
        );

        generatedItem(FWItems.FERTILIZER);
        generatedItem(FWItems.ALMANAC);
        generatedItem(FWItems.SILVER_COIN);
        generatedItem(FWItems.GOLD_COIN);

        plantSeedPackets();
        zombieGravePackets();
    }

    void plantSeedPackets() {
        seedPacket(PEASHOOTER_SEED_PACKET);
        seedPacket(SUNFLOWER_SEED_PACKET);
        seedPacket(CHERRY_BOMB_SEED_PACKET);
        seedPacket(WALL_NUT_SEED_PACKET);
        seedPacket(POTATO_MINE_SEED_PACKET);
        seedPacket(SNOW_PEA_SEED_PACKET);
        seedPacket(CHOMPER_SEED_PACKET);
        seedPacket(REPEATER_SEED_PACKET);

        seedPacket(PUFF_SHROOM_SEED_PACKET);
        seedPacket(SUN_SHROOM_SEED_PACKET);
        seedPacket(FUME_SHROOM_SEED_PACKET);
//        seedPacket(GRAVE_BUSTER_SEED_PACKET);
//        seedPacket(HYPNO_SHROOM_SEED_PACKET);
        seedPacket(SCAREDY_SHROOM_SEED_PACKET);
        seedPacket(ICE_SHROOM_SEED_PACKET);
        seedPacket(DOOM_SHROOM_SEED_PACKET);

//        seedPacket(LILY_PAD_SEED_PACKET);
//        seedPacket(SQUASH_SEED_PACKET);
        seedPacket(THREEPEATER_SEED_PACKET);
//        seedPacket(TANGLE_KELP_SEED_PACKET);
//        seedPacket(JALAPENO_SEED_PACKET);
//        seedPacket(SPIKEWEED_SEED_PACKET);
//        seedPacket(TORCHWOOD_SEED_PACKET);
        seedPacket(TALL_NUT_SEED_PACKET);

//        seedPacket(SEA_SHROOM_SEED_PACKET);
        seedPacket(PLANTERN_SEED_PACKET);
        seedPacket(CACTUS_SEED_PACKET);
//        seedPacket(BLOVER_SEED_PACKET);
        seedPacket(SPLIT_PEA_SEED_PACKET);
//        seedPacket(STARFRUIT_SEED_PACKET);
        seedPacket(PUMPKIN_SEED_PACKET);
//        seedPacket(MAGNET_SHROOM_SEED_PACKET);

        seedPacket(CABBAGE_PULT_SEED_PACKET);
//        seedPacket(FLOWER_POT_SEED_PACKET);
        seedPacket(KERNEL_PULT_SEED_PACKET);
//        seedPacket(COFFEE_BEAN_SEED_PACKET);
//        seedPacket(GARLIC_SEED_PACKET);
//        seedPacket(UMBRELLA_SEED_PACKET);
        seedPacket(MARIGOLD_SEED_PACKET);
        seedPacket(MELON_PULT_SEED_PACKET);

        upgradePacket(GATLING_PEA_SEED_PACKET);
        upgradePacket(TWIN_SUNFLOWER_SEED_PACKET);
        upgradePacket(GLOOM_SHROOM_SEED_PACKET);
        upgradePacket(CATTAIL_SEED_PACKET);
        upgradePacket(WINTER_MELON_SEED_PACKET);
//        upgradePacket(GOLD_MAGNET_SEED_PACKET);
//        upgradePacket(SPIKEROCK_SEED_PACKET);
//        upgradePacket(COB_CANNON_SEED_PACKET);

        seedPacket(EXPLODE_O_NUT_SEED_PACKET);

        seedPacket(FIRE_PEA_SEED_PACKET);
        seedPacket(ELECTRO_PEA_SEED_PACKET);

        seedPacket(SCATTER_TAIL_SEED_PACKET);

        seedPacket(CURENDULA_SEED_PACKET);

        upgradePacket(FROST_PEA_SEED_PACKET);

        seedPacket(AMPLIFLOWER_SEED_PACKET);

        seedPacket(SOLAR_PEA_SEED_PACKET);

        seedPacket(GHOST_PEPPER_SEED_PACKET);
        seedPacket(SNAPDRAGON_SEED_PACKET);
        seedPacket(SHADOW_PEA_SEED_PACKET);
        seedPacket(LIGHTNING_REED_SEED_PACKET);
        upgradePacket(COLD_SNAPDRAGON_SEED_PACKET);

        builtinModel(FWItems.TEST_FLOWER_HEAD_COSMETIC);
        builtinModel(FWItems.GIFT_RIBBON_COSMETIC);
        builtinModel(FWItems.RED_SHADES_COSMETIC);
        builtinModel(FWItems.BLUE_SHADES_COSMETIC);
    }

    void zombieGravePackets() {
        gravePacket(FWItems.ZombiePackets.BROWNCOAT_GRAVE_PACKET);
        gravePacket(FWItems.ZombiePackets.CONEHEAD_GRAVE_PACKET);
        gravePacket(FWItems.ZombiePackets.BUCKETHEAD_GRAVE_PACKET);
    }

    public String name(Supplier<? extends Item> item) { return "item/" + justPath(item); }
    public String justPath(Supplier<? extends Item> item) { return ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }
    public String name(Supplier<? extends Item> item, String loc) { return "item/" + loc + "/" + justPath(item); }
    public String name(String item, String loc) { return "item/" + loc + "/" + item; }

    public void builtinModel(Supplier<? extends Item> item) {
        getBuilder(name(item)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }

    public void plantMegaphone(Supplier<? extends Item> item) {
        withExistingParent(name(item), FloralWarfare.fwId("plant_megaphone_model"))
                .texture("layer0", name(item))
        /*        .override().predicate(FWItemPredicate.COMMAND, 1)
                .model(withExistingParent(name(item) + "use", id("plant_megaphone_use"))
                        .texture("layer0", name(item)))
        */;
    }

    public void wateringCan(Supplier<? extends Item> item) {
        generatedItem(item, "_gui");
//        getBuilder(name(item) + "watering")
//                .parent(new ModelFile.UncheckedModelFile("builtin/entity"))
//                .override();
        withExistingParent(name(item) + "_watering", genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(withExistingParent(name(item) + "_watering_base", FloralWarfare.fwId("watering_can_watering_model")))

                .perspective(ItemDisplayContext.GUI, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.GROUND, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.FIXED, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
        ;

        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(withExistingParent(name(item) + "_in_hand", FloralWarfare.fwId("watering_can_in_hand_model")))

                .perspective(ItemDisplayContext.GUI, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.GROUND, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.FIXED, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .end()
                .override().predicate(FWItemPredicate.WATERING, 1)
                .model(getExistingFile(FloralWarfare.fwId(name(item) + "_watering")))
        ;
    }

    public void itemWithBuiltinModel(Supplier<? extends Item> item) {
        generatedItem(item, "_gui");

        withExistingParent(name(item), "item/handheld").customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(new ModelFile.UncheckedModelFile("builtin/entity")))

                .perspective(ItemDisplayContext.GUI, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.GROUND, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.FIXED, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
        ;
    }

    public void itemWithCustomModel(Supplier<Item> item, ResourceLocation customModel) {
        itemWithCustomModel(item, customModel.toString());
    }

    public void itemWithCustomModel(Supplier<Item> item, String customModel) {
        generatedItem(item, "_gui");

        withExistingParent(name(item), "item/handheld").customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_handheld", customModel)
                        .texture("layer0", modLoc(name(item) + "_handheld"))))

                .perspective(ItemDisplayContext.GUI, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.GROUND, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.FIXED, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_gui"))))
        ;
//        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
//        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
//                .base(nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_gui"))))
//                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(new ResourceLocation(FWID, name(item) + "_model"))));
    }

    public void zombieArmor(Supplier<Item> item, String customModel, zombieArmor stuff) {
        boolean m1 = stuff.firstModel;
        boolean m2 = stuff.secondModel;
        boolean m3 = stuff.thirdModel;
        if (m1) zombieArmorWhole(item, "_1", "_1", stuff.firstModelM);
        if (m2) zombieArmorWhole(item, "_2", "_2", stuff.secondModelM);
        if (m3) zombieArmorWhole(item, "_3", "_3", stuff.thirdModelM);

        //Base
        if (m3) {
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc(name(item) + "_1"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.secondModelP)
                    .model(getExistingFile(modLoc(name(item) + "_2"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.thirdModelP)
                    .model(getExistingFile(modLoc(name(item) + "_3"))).end();
        } else if (m2) {
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc(name(item) + "_1"))).end()
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.secondModelP)
                    .model(getExistingFile(modLoc(name(item) + "_2"))).end();
        } else if (m1) {
            zombieArmorWhole(item, "", "", customModel)
                    .override().predicate(FWItemPredicate.DEGRADATION, stuff.firstModelP)
                    .model(getExistingFile(modLoc(name(item) + "_1"))).end();
        }
    }

//    public void zombieArmor(Supplier<Item> item, zombieArmor stuff) {
//        zombieArmorWhole(item, "_1", "_1", stuff.firstModelM);
//        zombieArmorWhole(item, "_2", "_2", stuff.secondModelM);
//        zombieArmorWhole(item, "_3", "_3", stuff.thirdModelM);
//    }

    public ItemModelBuilder zombieArmorWhole(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1 + "_head", customModel).texture("layer0", modLoc(name(item) + suffix1 + "_head"));

        return withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + suffix1 + "_head")))).end();
    }

    public void zombieArmorHead(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_head"))));
    }
    public void zombieArmorGui(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1, customModel).texture("layer0", modLoc(name(item) + suffix1));
    }

    public void zombieArmor(Supplier<Item> item, String suffix1, String suffix2, String customModel) {
        withExistingParent(name(item) + suffix1 + "_head", customModel).texture("layer0", modLoc(name(item) + suffix1 + "_head"));

        withExistingParent(name(item) + suffix2, genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(withExistingParent(name(item) + "_gui", genModel)
                        .texture("layer0", modLoc(name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(FloralWarfare.fwId(name(item) + "_head"))));
    }

    public void peaItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(fwId(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(fwId(FWID, name(item) + "_model"))));
    }

    public void sunItem(Supplier<Item> item) {
        generatedItem(item, "_gui");
        customModel(item, "_model", FWID + ":item/orb_cube_model", name(item) + "_model");
        withExistingParent(name(item), genModel).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(getExistingFile(fwId(FWID, name(item) + "_gui"))))
                .perspective(ItemDisplayContext.HEAD, nested().parent(getExistingFile(fwId(FWID, name(item) + "_model")))).end()
                .customLoader(ItemLayerModelBuilder::begin).emissive(15, 15, 0);
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item, String suffix) {
        return customModel(item, suffix, genModel, name(item) + suffix);
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item) {
        return customModel(item, "", genModel, name(item));
    }

    public ItemModelBuilder handheldItem(Supplier<? extends Item> item) {
        return customModel(item, "", handheldModel, name(item));
    }

    public void seedPacket(Supplier<? extends Item> item) {
        customModel(item, "", genModel, name(item, "packet/plants"));
    }

    public void upgradePacket(Supplier<? extends Item> item) {
        customModel(item, "_modified", genModel, name(item, "packet/plants"));

        customModel(item, "", genModel, name(justPath(item).replace("seed_packet", "upgrade_packet"), "packet/plants"))
                .override().predicate(FloralWarfare.fwId("modified_packet"), 1)
                .model(getExistingFile(FloralWarfare.fwId(name(item) + "_modified")));
    }

    public void gravePacket(Supplier<? extends Item> item) {
        customModel(item, "", genModel, name(item, "packet/zombies"));
    }

    public ItemModelBuilder customModel(Supplier<? extends Item> item, String suffix, String modelLoc, String layer0) {
        return withExistingParent(name(item) + suffix, modelLoc)
                .texture("layer0", layer0);
    }

    public ItemModelBuilder customModel(Supplier<? extends Item> item, String modelLoc, String layer0) {
        return withExistingParent(name(item), modelLoc)
                .texture("layer0", layer0);
    }

    public static class zombieArmor {
        boolean firstModel = false;
        float firstModelP = 0.3F;
        String firstModelM;
        boolean secondModel = false;
        float secondModelP = 0.6F;
        String secondModelM;
        boolean thirdModel = false;
        float thirdModelP = 0.9F;
        String thirdModelM;

        public zombieArmor degradation1(String string) { return degradation1(0.3F, string); }
        public zombieArmor degradation1(double value, String string) {
            firstModel = true;
            firstModelP = (float) value;
            firstModelM = string;
            return this;
        }
        public zombieArmor degradation2(String string) { return degradation2(0.6F, string); }
        public zombieArmor degradation2(double value, String string) {
            secondModel = true;
            secondModelP = (float) value;
            secondModelM = string;
            return this;
        }
        public zombieArmor degradation3(String string) { return degradation3(0.9F, string); }
        public zombieArmor degradation3(double value, String string) {
            thirdModel = true;
            thirdModelP = (float) value;
            thirdModelM = string;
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
