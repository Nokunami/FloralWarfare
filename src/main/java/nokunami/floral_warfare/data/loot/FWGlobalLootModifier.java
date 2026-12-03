package nokunami.floral_warfare.data.loot;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWItems.PlantSeedPackets;

import java.util.Locale;
import java.util.function.Supplier;

public class FWGlobalLootModifier extends GlobalLootModifierProvider {

    public FWGlobalLootModifier(PackOutput output, String modid) { super(output, modid); }

    @Override
    protected void start() {
        village();
        villageGardening();
        abandonedMineshaft();
        ancientCity();
        ancientCityIceBox();
        bastionOther();
        bastionTreasure();
        buriedTreasure();
        desertPyramidLoot();
        iglooChest();
        jungleTemple();
        ruinedPortal();
        shipwreckTreasure();
        simpleDungeon();
        woodlandMansion();
    }

    void village() {
        String plains = "village/village_plains_house";
        seedPacketChest(plains, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(plains, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(plains, 0.5F, PlantSeedPackets.WALL_NUT_SEED_PACKET);
        seedPacketChest(plains, 0.5F, PlantSeedPackets.WALL_NUT_SEED_PACKET);

        String desert = "village/village_desert_house";
        seedPacketChest(desert, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(desert, 0.4F, PlantSeedPackets.REPEATER_SEED_PACKET);
        seedPacketChest(desert, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(desert, 0.3F, PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
        seedPacketChest(desert, 0.4F, PlantSeedPackets.WALL_NUT_SEED_PACKET);
        seedPacketChest(desert, 0.4F, PlantSeedPackets.CABBAGE_PULT_SEED_PACKET);
        seedPacketChest(desert, 0.4F, PlantSeedPackets.CACTUS_SEED_PACKET);

        String savanna = "village/village_savanna_house";
        seedPacketChest(savanna, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(savanna, 0.4F, PlantSeedPackets.REPEATER_SEED_PACKET);
        seedPacketChest(savanna, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(savanna, 0.4F, PlantSeedPackets.MELON_PULT_SEED_PACKET);
        seedPacketChest(savanna, 0.4F, PlantSeedPackets.TALL_NUT_SEED_PACKET);
        seedPacketChest(savanna, 0.4F, PlantSeedPackets.CACTUS_SEED_PACKET);

        String snowy = "village/village_swony_house";
        seedPacketChest(snowy, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(snowy, 0.4F, PlantSeedPackets.REPEATER_SEED_PACKET);
        seedPacketChest(snowy, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(snowy, 0.4F, PlantSeedPackets.MELON_PULT_SEED_PACKET);

        String taiga = "village/village_taiga_house";
        seedPacketChest(taiga, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(taiga, 0.4F, PlantSeedPackets.REPEATER_SEED_PACKET);
        seedPacketChest(taiga, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(taiga, 0.4F, PlantSeedPackets.KERNEL_PULT_SEED_PACKET);
        seedPacketChest(taiga, 0.4F, PlantSeedPackets.TALL_NUT_SEED_PACKET);
    }

    void villageGardening() {
        randomChance("village/village_desert_house", "watering_can", 0.3F, FWItems.WATERING_CAN);
        randomChance("village/village_plains_house", "watering_can", 0.3F, FWItems.WATERING_CAN);
        randomChance("village/village_savanna_house", "watering_can", 0.3F, FWItems.WATERING_CAN);
        randomChance("village/village_snowy_house", "watering_can", 0.3F, FWItems.WATERING_CAN);
        randomChance("village/village_taiga_house", "watering_can", 0.3F, FWItems.WATERING_CAN);

        randomChance("village/village_desert_house", "fertilizer", 0.25F, FWItems.FERTILIZER);
        randomChance("village/village_plains_house", "fertilizer", 0.25F, FWItems.FERTILIZER);
        randomChance("village/village_savanna_house", "fertilizer", 0.25F, FWItems.FERTILIZER);
        randomChance("village/village_snowy_house", "fertilizer", 0.25F, FWItems.FERTILIZER);
        randomChance("village/village_taiga_house", "fertilizer", 0.25F, FWItems.FERTILIZER);
    }

    void abandonedMineshaft() {
        String id = "abandoned_mineshaft";
        sproutLootPool(id, 0.7F, 0.5F, 0.6F);
        seedPacketChest(id, 0.4F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.4F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.5F, PlantSeedPackets.PUFF_SHROOM_SEED_PACKET);
        seedPacketChest(id, 0.5F, PlantSeedPackets.SUN_SHROOM_SEED_PACKET);
        seedPacketChest(id, 0.5F, PlantSeedPackets.TALL_NUT_SEED_PACKET);
        mitoFlora(id, 0.25F, 0.3F);
    }
    void ancientCity() {
        String id = "ancient_city";
        sproutLootPool(id, 0.3F, 0.3F, 0.8F);
        sun(id, 0.5, 0.6);
        seedPacketChest(id, 0.25F, PlantSeedPackets.GATLING_PEA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.FROST_PEA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.AMPLIFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.CURENDULA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.CATTAIL_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.ELECTRO_PEA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.PLANTERN_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.SOLAR_PEA_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.WINTER_MELON_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.COLD_SNAPDRAGON_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.GLOOM_SHROOM_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.GHOST_PEPPER_SEED_PACKET);
        randomChance(id, "golden_watering_can", 0.2F, FWItems.GOLDEN_WATERING_CAN);
        mitoFlora(id, 0.2F, 0.25F);
    }
    void ancientCityIceBox() {
        String id = "ancient_city_ice_box";
        seedPacketChest(id, 0.6F, PlantSeedPackets.SNOW_PEA_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
        seedPacketChest(id, 0.15F, PlantSeedPackets.FROST_PEA_SEED_PACKET);
        seedPacketChest(id, 0.15F, PlantSeedPackets.COLD_SNAPDRAGON_SEED_PACKET);
    }
    void bastionOther() {
        String id = "bastion_other";
        sun(id, 0.5, 0);
        seedPacketChest(id, 0.2F, PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        seedPacketChest(id, 0.2F, PlantSeedPackets.SNAPDRAGON_SEED_PACKET);
    }
    void bastionTreasure() {
        String id = "bastion_treasure";
        sun(id, 0.5, 0.8);
        seedPacketChest(id, 0.35F, PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        seedPacketChest(id, 0.35F, PlantSeedPackets.SNAPDRAGON_SEED_PACKET);
        seedPacketChest(id, 0.35F, PlantSeedPackets.GHOST_PEPPER_SEED_PACKET);
    }
    void buriedTreasure() {
        String id = "buried_treasure";
        sun(id, 0.75, 0.8);
        seedPacketChest(id, 0.3F, PlantSeedPackets.GATLING_PEA_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.CATTAIL_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.WINTER_MELON_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.EXPLODE_O_NUT_SEED_PACKET);
        seedPacketChest(id, 0.35F, PlantSeedPackets.GHOST_PEPPER_SEED_PACKET);
    }
    void desertPyramidLoot() {
        String id = "desert_pyramid";
        sproutLootPool(id, 0, 0.6F, 0.7F);
        sun(id, 0.9, 0.5);
        seedPacketChest(id, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.3F, PlantSeedPackets.REPEATER_SEED_PACKET);
        seedPacketChest(id, 0.4F, PlantSeedPackets.CACTUS_SEED_PACKET);
    }
    void iglooChest() {
        String id = "igloo_chest";
        sproutLootPool(id, 0, 0.4F, 0.7F);
        sun(id, 0, 0.5);
        seedPacketChest(id, 0.5F, PlantSeedPackets.SNOW_PEA_SEED_PACKET);
        seedPacketChest(id, 0.4F, PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
        seedPacketChest(id, 0.2F, PlantSeedPackets.FROST_PEA_SEED_PACKET);
        seedPacketChest(id, 0.2F, PlantSeedPackets.WINTER_MELON_SEED_PACKET);
        seedPacketChest(id, 0.2F, PlantSeedPackets.COLD_SNAPDRAGON_SEED_PACKET);
    }
    void jungleTemple() {
        String id = "jungle_temple";
        sproutLootPool(id, 0.8F, 0.7F, 0.5F);
        sun(id, 0.9, 0.45);
        seedPacketChest(id, 0.7F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.6F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.25F, PlantSeedPackets.GLOOM_SHROOM_SEED_PACKET);
    }
    void ruinedPortal() {
        String id = "ruined_portal";
        sproutLootPool(id, 0.7F, 0.6F, 0.7F);
        sun(id, 0.9, 0);
        seedPacketChest(id, 0.5F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.5F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        seedPacketChest(id, 0.4F, PlantSeedPackets.POTATO_MINE_SEED_PACKET);
    }
    void shipwreckTreasure() {
        String id = "shipwreck_treasure";
        sproutLootPool(id, 0.6F, 0.6F, 0);
        sun(id, 0.9, 0);
        seedPacketChest(id, 0.6F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.6F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
    }
    void simpleDungeon() {
        String id = "simple_dungeon";
        sproutLootPool(id, 0.9F, 0.9F, 0.9F);
        mitoFlora(id, 0.35F, 0.5F);
    }
    void woodlandMansion() {
        String id = "woodland_mansion";
        sproutLootPool(id, 0.6F, 0.6F, 0);
        sun(id, 0.9, 0.3);
        seedPacketChest(id, 0.6F, PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        seedPacketChest(id, 0.6F, PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        mitoFlora(id, 0.35F, 0.5F);
    }

    // short-cut loot functions

    void sun(String id, double seed, double fruit) { sun("chests", id, seed, fruit); }
    void sun(String suffix, String id, double normal, double radiant) {
        if (normal > 0) randomChance(suffix, id, "_sun", (float) normal, FWItems.SUN);
        if (radiant > 0) randomChance(suffix, id, "_radiant_sun", (float) radiant, FWItems.RADIANT_SUN);
    }

    void mitoFlora(String id, double seed, double fruit) { mitoFlora("chests", id, seed, fruit); }
    void mitoFlora(String suffix, String id, double seed, double fruit) {
        if (seed > 0) randomChance(suffix, id, "_mito_seed", (float) seed, FWItems.MITO_SEED);
        if (fruit > 0) randomChance(suffix, id, "_mito_flora", (float) fruit, FWItems.MITO_FLORA);
    }

    void sproutLootPool(String id, float sproutChance, float peaSproutChance, float shroomSproutChance) {
        sproutLootPool("chests", id, sproutChance, peaSproutChance, shroomSproutChance);
    }
    void sproutLootPool(String suffix, String id, float sproutChance, float peaSproutChance, float shroomSproutChance) {
        if (sproutChance > 0)
            randomChance(suffix, id, "_sprout", sproutChance, FWItems.SPROUT);
        if (peaSproutChance > 0)
            randomChance(suffix, id, "_pea_sprout", peaSproutChance, FWItems.PEA_SPROUT);
        if (shroomSproutChance > 0)
            randomChance(suffix, id, "_shroom_sprout", shroomSproutChance, FWItems.SHROOM_SPROUT);
    }

    void seedPacketChest(String id, float chance, Supplier<Item> item) {
        randomChance(id, item.get().toString().toLowerCase(Locale.ROOT), chance, item);
    }
    void randomChance(String id, String lootName, float chance, Supplier<Item> item) {
        randomChance("chests", id, lootName, chance, item);
    }

    void randomChance(String suffix, String id, String lootName, float chance, Supplier<Item> item) {
        add(id + "_" + lootName, new FWLoot(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.parse(suffix + "/" + id)).build(),
                LootItemRandomChanceCondition.randomChance(chance).build()}, item.get()));
    }

    void randomFarm(String lootName, Item matchTool, Block block, int amountNeeded, Item item, Item rewardItem) {
        randomFarm(lootName, () -> matchTool, () -> block, amountNeeded, () -> item, () -> rewardItem);
    }
    void randomFarm(String lootName, Supplier<Item> matchTool, Supplier<Block> block, int amountNeeded, Supplier<Item> item, Supplier<Item> rewardItem) {
        add(lootName, new WheatSeedsConverterModifier(
                new LootItemCondition[] {
                        MatchTool.toolMatches(ItemPredicate.Builder.item().of(matchTool.get())).build(),
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).build()
                },
                amountNeeded, item.get(), rewardItem.get())
        );
    }

}
