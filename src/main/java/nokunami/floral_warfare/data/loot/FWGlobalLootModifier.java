package nokunami.floral_warfare.data.loot;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

public class FWGlobalLootModifier extends GlobalLootModifierProvider {

    public FWGlobalLootModifier(PackOutput output, String modid) {
        super(output, modid);
    }

    @Override
    protected void start() {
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

//        randomFarm("sproutential_wheat_harvest", Items.SHEARS, Blocks.WHEAT, 2, Items.WHEAT_SEEDS, FWItems.SPROUTENTIAL.get());
//        randomFarm("sproutential_carrot_harvest", Items.SHEARS, Blocks.CARROTS, 2, Items.CARROT, FWItems.SPROUTENTIAL.get());
//        randomFarm("sproutential_potato_harvest", Items.SHEARS, Blocks.POTATOES, 2, Items.POTATO, FWItems.SPROUTENTIAL.get());
//        randomFarm("sproutential_beetroot_harvest", Items.SHEARS, Blocks.BEETROOTS, 2, Items.BEETROOT, FWItems.SPROUTENTIAL.get());
//        randomFarm("sproutential_netherwart_harvest", Items.SHEARS, Blocks.NETHER_WART, 2, Items.NETHER_WART, FWItems.SPROUTENTIAL.get());
    }

    void abandonedMineshaft() {
        String id = "abandoned_mineshaft";
        sproutLootPool(id, 0.7F, 0.5F, 0.5F, 0.6F, 0.3F);
        randomChance(id, "peashooter", 0.4F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.4F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        randomChance(id, "puff_shroom", 0.5F, FWItems.PlantSeedPackets.PUFF_SHROOM_SEED_PACKET);
        randomChance(id, "sun_shroom", 0.5F, FWItems.PlantSeedPackets.SUN_SHROOM_SEED_PACKET);
    }
    void ancientCity() {
        String id = "ancient_city";
        sproutLootPool(id, 0.3F, 0.3F, 0.3F, 0.8F, 0.55F);
        randomChance(id, "sun", 1F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.25F, FWItems.RADIANT_SUN);
//        randomChance(id, "sproutential", 0.6F, FWItems.SPROUTENTIAL);
        randomChance(id, "gatling_pea", 0.18F, FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET);
        randomChance(id, "frost_pea", 0.18F, FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);
        randomChance(id, "ampliflower", 0.18F, FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET);
        randomChance(id, "curendula", 0.18F, FWItems.PlantSeedPackets.CURENDULA_SEED_PACKET);
        randomChance(id, "cattail", 0.18F, FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET);
        randomChance(id, "scatter_tail", 0.18F, FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);
        randomChance(id, "electro_pea", 0.18F, FWItems.PlantSeedPackets.ELECTRO_PEA_SEED_PACKET);
        randomChance(id, "fire_pea", 0.18F, FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
        randomChance(id, "plantern", 0.18F, FWItems.PlantSeedPackets.PLANTERN_SEED_PACKET);
        randomChance(id, "solar_pea", 0.18F, FWItems.PlantSeedPackets.SOLAR_PEA_SEED_PACKET);
    }
    void ancientCityIceBox() {
        String id = "ancient_city_ice_box";
        randomChance(id, "snow_pea", 0.6F, FWItems.PlantSeedPackets.SNOW_PEA_SEED_PACKET);
        randomChance(id, "ice_shroom", 0.3F, FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
        randomChance(id, "frost_pea", 0.15F, FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);
    }
    void bastionOther() {
        String id = "bastion_other";
        sproutLootPool(id, 0, 0, 0, 0, 0.3F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "fire_pea", 0.15F, FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
    }
    void bastionTreasure() {
        String id = "bastion_treasure";
        sproutLootPool(id, 0, 0, 0, 0, 0.5F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.75F, FWItems.RADIANT_SUN);
        randomChance(id, "fire_pea", 0.35F, FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
    }
    void buriedTreasure() {
        String id = "buried_treasure";
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.75F, FWItems.RADIANT_SUN);
    }
    void desertPyramidLoot() {
        String id = "desert_pyramid";
        sproutLootPool(id, 0, 0.6F, 0, 0.7F, 0.3F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.2F, FWItems.RADIANT_SUN);
        randomChance(id, "peashooter", 0.5F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.5F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
        randomChance(id, "repeater", 0.2F, FWItems.PlantSeedPackets.REPEATER_SEED_PACKET);
    }
    void iglooChest() {
        String id = "igloo_chest";
        sproutLootPool(id, 0, 0.4F, 0.6F, 0.7F, 0.5F);
        randomChance(id, "snow_pea", 0.5F, FWItems.PlantSeedPackets.SNOW_PEA_SEED_PACKET);
        randomChance(id, "ice_shroom", 0.4F, FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
        randomChance(id, "frost_pea", 0.2F, FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);
    }
    void jungleTemple() {
        String id = "jungle_temple";
        sproutLootPool(id, 0.8F, 0.7F, 0.7F, 0.5F, 0.3F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.15F, FWItems.RADIANT_SUN);
        randomChance(id, "peashooter", 0.7F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.6F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
    }
    void ruinedPortal() {
        String id = "ruined_portal";
        sproutLootPool(id, 0.7F, 0.6F, 0.6F, 0.7F, 0.2F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "peashooter", 0.5F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.5F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
    }
    void shipwreckTreasure() {
        String id = "shipwreck_treasure";
        sproutLootPool(id, 0.6F, 0.6F, 0.6F, 0, 0.3F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "peashooter", 0.6F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.6F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
    }
    void simpleDungeon() {
        String id = "simple_dungeon";
        sproutLootPool(id, 0.9F, 0.9F, 0.9F, 0.9F, 0.45F);
    }
    void woodlandMansion() {
        String id = "woodland_mansion";
        sproutLootPool(id, 0.6F, 0.6F, 0.6F, 0, 0.3F);
        randomChance(id, "sun", 0.9F, FWItems.SUN);
        randomChance(id, "radian_sun", 0.15F, FWItems.RADIANT_SUN);
        randomChance(id, "peashooter", 0.6F, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
        randomChance(id, "sunflower", 0.6F, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
    }

    void sproutLootPool(String id, float sproutChance, float peaSproutChance, float sunSproutChance, float shroomSproutChance, float latentSproutChance) {
        sproutLootPool("chests", id, sproutChance, peaSproutChance, sunSproutChance, shroomSproutChance, latentSproutChance);
    }
    void sproutLootPool(String suffix, String id, float sproutChance, float peaSproutChance, float sunSproutChance, float shroomSproutChance, float latentSproutChance) {
        if (sproutChance > 0)
            randomChance(suffix, id, "_sprout", sproutChance, FWItems.SPROUT);
        if (peaSproutChance > 0)
            randomChance(suffix, id, "_pea_sprout", peaSproutChance, FWItems.PEA_SPROUT);
//        if (sunSproutChance > 0)
//            randomChance(suffix, id, "_sun_sprout", sunSproutChance, FWItems.SUN_SPROUT);
        if (shroomSproutChance > 0)
            randomChance(suffix, id, "_shroom_sprout", shroomSproutChance, FWItems.SHROOM_SPROUT);
//        if (latentSproutChance > 0)
//            randomChance(suffix, id, "_latent_sprout", latentSproutChance, FWItems.LATENT_SPROUT);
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
