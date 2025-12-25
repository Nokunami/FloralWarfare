package nokunami.floral_warfare.data.loot;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import nokunami.floral_warfare.common.registries.FWItems;

public class FWGlobalLootModifier extends GlobalLootModifierProvider {

    public FWGlobalLootModifier(PackOutput output, String modid) {
        super(output, modid);
    }

    @Override
    protected void start() {
//        add("wheat_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/wheat")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SPROUT.get()));
//        add("carrots_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/carrots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SPROUT.get()));
//        add("potatoes_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/potatoes")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SPROUT.get()));
//        add("beetroots_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/beetroots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SPROUT.get()));
//        add("cocoa_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/cocoa")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SPROUT.get()));
//
//        add("wheat_pea_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/wheat")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.PEA_SPROUT.get()));
//        add("carrots_pea_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/carrots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.PEA_SPROUT.get()));
//        add("potatoes_pea_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/potatoes")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.PEA_SPROUT.get()));
//        add("beetroots_pea_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/beetroots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.PEA_SPROUT.get()));
//        add("cocoa_pea_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/cocoa")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.PEA_SPROUT.get()));
//
//        add("wheat_sun_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/wheat")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SUN_SPROUT.get()));
//        add("carrots_sun_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/carrots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SUN_SPROUT.get()));
//        add("potatoes_sun_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/potatoes")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SUN_SPROUT.get()));
//        add("beetroots_sun_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/beetroots")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SUN_SPROUT.get()));
//        add("cocoa_sun_sprout", new FWLoot(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(new ResourceLocation("blocks/cocoa")).build(),
//                LootItemRandomChanceCondition.randomChance(0.25F).build()}, FWItems.SUN_SPROUT.get()));

        abandonedMineshaft();
        desertPyramidLoot();
        iglooChest();
        jungleTemple();
        ruinedPortal();
        shipwreckTreasure();
        simpleDungeon();
    }

    void abandonedMineshaft() {
        String id = "abandoned_mineshaft";
        sproutLootPool(id, 0.3F, 0.2F, 0.2F, 0.25F, 0.1F);
        add(id + "_peashooter", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.15F).build()}, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get()));
        add(id + "_sunflower", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.15F).build()}, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET.get()));
        add(id + "_puff_shroom", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.PUFF_SHROOM_SEED_PACKET.get()));
        add(id + "_sun_shroom", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.SUN_SHROOM_SEED_PACKET.get()));
    }
    void desertPyramidLoot() {
        String id = "desert_pyramid";
        sproutLootPool(id, 0, 0.25F, 0, 0.3F, 0.1F);
        add(id + "_sun", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.5F).build()}, FWItems.SUN.get()));
        add(id + "_peashooter", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get()));
        add(id + "_repeater", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.05F).build()}, FWItems.PlantSeedPackets.REPEATER_SEED_PACKET.get()));
        add(id + "_sun", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.4F).build()}, FWItems.SUN.get()));
    }
    void iglooChest() {
        String id = "igloo_chest";
        sproutLootPool(id, 0, 0.15F, 0.25F, 0.3F, 0.1F);
        add(id + "_snow_pea", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.05F).build()}, FWItems.PlantSeedPackets.SNOWPEA_SEED_PACKET.get()));
        add(id + "_ice_shroom", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.025F).build()}, FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET.get()));
        add(id + "_frost_pea", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.025F).build()}, FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET.get()));
    }
    void jungleTemple() {
        String id = "jungle_temple";
        sproutLootPool(id, 0.25F, 0.25F, 0.25F, 0.2F, 0.1F);
        add(id + "_sun", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.45F).build()}, FWItems.SUN.get()));
        add(id + "_peashooter", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get()));
        add(id + "_sunflower", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET.get()));
    }
    void ruinedPortal() {
        String id = "ruined_portal";
        sproutLootPool(id, 0.2F, 0.2F, 0.2F, 0, 0.08F);
        add(id + "_sun", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.5F).build()}, FWItems.SUN.get()));
        add(id + "_peashooter", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get()));
        add(id + "_sunflower", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET.get()));
    }
    void shipwreckTreasure() {
        String id = "shipwreck_treasure";
        sproutLootPool(id, 0.2F, 0.2F, 0.2F, 0, 0.1F);
        add(id + "_sun", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.5F).build()}, FWItems.SUN.get()));
        add(id + "_peashooter", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get()));
        add(id + "_sunflower", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(0.2F).build()}, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET.get()));
    }
    void simpleDungeon() {
        String id = "simple_dungeon";
        sproutLootPool(id, 0.25F, 0.25F, 0.25F, 0.25F, 0.1F);
    }

    void sproutLootPool(String id, float sproutChance, float peaSproutChance, float sunSproutChance, float shroomSproutChance, float latentSproutChance) {
        sproutLootPool("chest", id, sproutChance, peaSproutChance, sunSproutChance, shroomSproutChance, latentSproutChance);
    }
    void sproutLootPool(String suffix, String id, float sproutChance, float peaSproutChance, float sunSproutChance, float shroomSproutChance, float latentSproutChance) {
        if (sproutChance > 0)
            add(id + "_sprout", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(sproutChance).build()}, FWItems.SPROUT.get()));
        if (peaSproutChance > 0)
            add(id + "_pea_sprout", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(peaSproutChance).build()}, FWItems.PEA_SPROUT.get()));
        if (sunSproutChance > 0)
            add(id + "_sun_sprout", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(sunSproutChance).build()}, FWItems.SUN_SPROUT.get()));
        if (shroomSproutChance > 0)
            add(id + "_shroom_sprout", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(shroomSproutChance).build()}, FWItems.SHROOM_SPROUT.get()));
        if (latentSproutChance > 0)
            add(id + "_latent_sprout", new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(latentSproutChance).build()}, FWItems.LATENT_SPROUT.get()));
    }
}
