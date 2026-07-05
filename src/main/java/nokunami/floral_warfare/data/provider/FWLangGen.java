package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.common.data.LanguageProvider;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.registries.*;

import java.util.function.Supplier;

import static nokunami.floral_warfare.data.provider.FWSoundsGen.getSub;

public class FWLangGen extends LanguageProvider {
    public FWLangGen(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add("desc.floral_warfare.packet.sun_cost", "Sun Cost: %s");
        add("desc.floral_warfare.packet.gardener", "Grown by %s");
        add("desc.floral_warfare.packet.gardener_uuid", "GardenerUUID: %s");
        add("desc.floral_warfare.packet.owner", "Owner: %s");
        add("desc.floral_warfare.packet.owner_uuid", "OwnerUUID: %s");
        add("desc.floral_warfare.packet.plant_exp", "Exp: %s");
        add("desc.floral_warfare.packet.caffeinated", "Caffeinated");
        add("desc.floral_warfare.packet.morale", "Morale: %s");
        add("desc.floral_warfare.packet.personality", "Personality: %s");

        add(FWIdentifiers.Tab.plantItemsLang, "Floral Warfare: Plant Items");
        add(FWIdentifiers.Tab.plantsLang, "Floral Warfare: Plants");
        add(FWIdentifiers.Tab.zombieItemsLang, "Floral Warfare: Zombie Items");
        add(FWIdentifiers.Tab.zombiesLang, "Floral Warfare: Zombies");

        add("item.floral_warfare.insufficient_sun", "Not enough sun");
        add("item.floral_warfare.invalid_planting", "Can't plant here");
        add("item.floral_warfare.upgrade_plant_failed", "Plant on %s");
        add("item.floral_warfare.gardening_shovel_desc_1", "Lets you dig up a plant to make room for another plant.");
        add("item.floral_warfare.gardening_shovel_desc_2", "Does not work on busy or tamed plants.");
        add("item.floral_warafre.zombie_armo_desc", "When zombies wear this, they think it protects them... probably won't work on you though.");
        add("item.floral_warfare.sun_pouch.sun_count_desc", "Sun: %s");

        add("entity.floral_warfare.plant_sit_desc", "Waiting");
        add("entity.floral_warfare.plant_unsit_desc", "Following");
        add("entity.floral_warfare.plant_sleep_interact", "%s is asleep.");
//        add("entity.floral_warfare.plant_fallen", "%s has Fallen");
        add(FWIdentifiers.Entity.plantSwooned, "%s has Fallen. (%s)");
        add("entity.floral_warfare.plant_aggro_true_desc", "Aggressive");
        add("entity.floral_warfare.plant_aggro_false_desc", "Neutral");
//        add("entity.floral_warfare.bombard_mint_cooldown", "%s is on cooldown.");
        add(FWIdentifiers.Entity.bombardMintCooldown, "%s is on cooldown.");

        add("particle.floral_warfare.potato_mine_spudow", "SPUDOW!");

        add(FWAttributes.SOLAR_BANK, "Solar Bank");
        add(FWAttributes.ACCUMULATION_TIME, "Accumulation Time");
        add(FWAttributes.PACKET_COOLDOWN, "Packet Cooldown");

        jade();
        sound();
        tagNames();
        itemNames();
        blockNames();
        gardenRaid();
        mobEffects();
        damageTypes();
        plantEntities();
        zombieEntities();
        personalityNames();
        blockInteraction();
        families();
    }

    private void gardenRaid() {
        add("event.floral_warfare.garden_raid", "Garden Raid Test");
        add("event.floral_warfare.garden_raid.victory", "Victory");
        add("event.floral_warfare.garden_raid.defeat", "Defeat");
        add("event.floral_warfare.garden_raid.zombies_remaining", "Zombies Remaining: %s");
    }

    private void jade() {
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_PLANT_MORAL.toLanguageKey(), "Plant Info");
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_PLANT_FAMILY.toLanguageKey(), "Plant Family");
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_PLANT_INFO.toLanguageKey(), "Sun Info");
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_PLANT_GARDENER.toLanguageKey(), "Gardener Info");
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_SUN_PRODUCER_INFO.toLanguageKey(), "Sun Producer");
        add("config.jade.plugin_" + FWIdentifiers.Jade.FW_PLANT_PERSONALITY_DEBUG.toLanguageKey(), "Personality Debug Info");
        add(FWIdentifiers.Jade.Tooltip.morale, "Plant Morale: %s");
        add(FWIdentifiers.Jade.Tooltip.moraleTemp, "+%s");
        add(FWIdentifiers.Jade.Tooltip.age, "Age: %s");
        add(FWIdentifiers.Jade.Tooltip.exp, "Exp: %s");
        add(FWIdentifiers.Jade.Tooltip.expMaxed, "Exp: MAX");
        add(FWIdentifiers.Jade.Tooltip.gardenerName, "Gardener: %s");
        add(FWIdentifiers.Jade.Tooltip.solarBank, "Solar Bank: %s / %s");
        add(FWIdentifiers.Jade.Tooltip.accumulationTime, ": %s / %s");

        add("jade.floral_warfare.action_time", "Action Time: %s");
        add("jade.floral_warfare.sun_cooldown", "Sun Cooldown: %s");
//        add("jade.floral_warfare.sun_production_paused", "Sun Production Paused");
        add(FWIdentifiers.Jade.Tooltip.sunProductionPaused, "Sun Production Paused");
        add("jade.floral_warfare.fuse_time", "Fuse: %s");
        add("jade.floral_warfare.explosion_cooldown", "Explosion Cooldown: %s");
        add("jade.floral_warfare.primed", "Primed");
        add("jade.floral_warfare.heal_cooldown", "Heal Cooldown: %s");

        add("jade.floral_warfare.personality", "%s");
        add("jade.floral_warfare.personality_shift", "%s | pId: %s");
        add("jade.floral_warfare.personality_pos", "Positive In: %s Ex: %s | Combat In: %s Ex: %s");
        add("jade.floral_warfare.personality_neg", "Negative In: %s Ex: %s | Combat In: %s Ex: %s");
    }

    private void sound() {
        add(getSub(FWSounds.FERTILIZE), "Fertilized");
        add(getSub(FWSounds.GROWTH), "Plant Growth");

        add(getSub(FWSounds.PLANTING), "Planting");
        add(getSub(FWSounds.SHOVELING), "Plant shoveled");
        add(getSub(FWSounds.BUZZER), "Buzzer");
        add(getSub(FWSounds.GENERIC_SPLAT), "Splat");
        add(getSub(FWSounds.PEA_SPLAT), "Pea Splat");
        add(getSub(FWSounds.PEA_SPLAT_FREEZE), "Pea Splat");
        add(getSub(FWSounds.COLLECT_SUN), "Sun Collected");
        add(getSub(FWSounds.THROW), "Throw");
        add(getSub(FWSounds.PRODUCE_SUN), "Sun Produced");
        add(getSub(FWSounds.LIMBS_POP), "Limb Pop");

        addSoundSubtitles("dirt_rise", "Rising Dirt");
        addSoundSubtitles("spudow", "SPUDOW!");
        addSoundSubtitles("snow_pea", "Snowpea Shoots");
        addSoundSubtitles("frozen", "Something Froze");
        addSoundSubtitles("explosion_fuse", "I think you should run");
        addSoundSubtitles("cherry_bomb_explosion", "POWIE!");

        addSoundSubtitles("puff_shoot", "Shroom Shoots");
        addSoundSubtitles("fume_shoot", "Fume Shroom Shoots");
        addSoundSubtitles("gravestone_rumble", "Gravestone Rumbles");
        addSoundSubtitles("grave_munch", "Stone Munching");
        addSoundSubtitles("hypnotized", "Hypnotized");
        addSoundSubtitles("doom", "DOOOOOOM");

        addSoundSubtitles("planting_aquatic", "Planting");
        addSoundSubtitles("planting_aquatic_alt", "Plant shoveled");
        addSoundSubtitles("explosion", "Explosion");
        addSoundSubtitles("fire_pea", "Fire Pea Shoots");
        addSoundSubtitles("fire_pea_ignite", "Fire Pea Impact");

        addSoundSubtitles("plantern", "God");
        addSoundSubtitles("magnetize", "Magnetized");

        addSoundSubtitles("kernel_impact", "Kernel Impact");
        addSoundSubtitles("melon_impact", "Melon Impact");
        add(getSub(FWSounds.MELON_IMPACT_OLD), "Melon Impact");
        add(getSub(FWSounds.MELON_IMPACT), "Melon Impact");
        add(getSub(FWSounds.MELON_IMPACT_FREEZE), "Melon Impact");
    }

    private void damageTypes() {
        addDamage(FWDamageTypes.FILA.location().toLanguageKey(), "%1$s was electrocuted", "%1$s was electrocuted by %2$s", "");
        addDamage(FWDamageTypes.REINFORCE.location().toLanguageKey(), "%1$s was killed", "%1$s was killed by %2$s", "");
        addDamage(FWDamageTypes.BOMBARD.location().toLanguageKey(), "%1$s blew up", "%1$s was in the blast radius of %2$s", "");
        addDamage(FWDamageTypes.ARMA.location().toLanguageKey(), "%1$s was killed", "%1$s was killed by %2$s", "");
        addDamage(FWDamageTypes.CONTAIN.location().toLanguageKey(), "%1$s was contained", "%1$s was contained by %2$s", "");
        addDamage(FWDamageTypes.SPEAR.location().toLanguageKey(), "%1$s was impaled", "%1$s was impaled by %2$s", "");
        addDamage(FWDamageTypes.PEPPER.location().toLanguageKey(), "%1$s couldn't handle the heat", "%1$s was burnt to a crisp by %2$s", "");
        addDamage(FWDamageTypes.ENCHANT.location().toLanguageKey(), "%1$s was killed with magic", "%1$s was killed by %2$s using magic", "");
        addDamage(FWDamageTypes.WINTER.location().toLanguageKey(), "%1$s froze up", "%1$s was frozen by %2$s", "");
        addDamage(FWDamageTypes.APPEASE.location().toLanguageKey(), "%1$s could not handle peas", "%1$s shot to death with peas by %2$s", "");
        addDamage(FWDamageTypes.SPORE.location().toLanguageKey(), "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
        addDamage(FWDamageTypes.FUME.location().toLanguageKey(), "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
        addDamage(FWDamageTypes.AIL.location().toLanguageKey(), "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
        addDamage(FWDamageTypes.ENFORCE.location().toLanguageKey(), "%1$s was killed", "%1$s was killed by %2$s", "");
        addDamage(FWDamageTypes.CONCEAL.location().toLanguageKey(), "%1$s was consumed by darkness", "%1$s was killed by %2$s using darkness", "");
        addDamage(FWDamageTypes.ENLIGHTEN.location().toLanguageKey(), "%1$s was enlightened", "%1$s was enlightened by %2$s", "");

        addDamage(FWDamageTypes.EAT.location().toLanguageKey(), "%1$s was eaten", "%1$s was eaten by %2$s", "");
        addDamage(FWDamageTypes.CRASH.location().toLanguageKey(), "%1$s was crushed", "%1$s was crushed by %2$s", "");
        addDamage(FWDamageTypes.SMASH.location().toLanguageKey(), "%1$s was smashed", "%1$s was smashed by %2$s", "");
    }
    private void tagNames() {
        add("tag.entity_type.floral_warfare.fila_mint_plants", "Fila-mint");
        add("tag.entity_type.floral_warfare.reinforce_mint_plants", "Reinforce-mint");
        add("tag.entity_type.floral_warfare.bombard_mint_plants", "Bombard-mint");
        add("tag.entity_type.floral_warfare.arma_mint_plants", "Arma-mint");
        add("tag.entity_type.floral_warfare.contain_mint_plants", "Contain-mint");
        add("tag.entity_type.floral_warfare.spear_mint_plants", "Spear-mint");
        add("tag.entity_type.floral_warfare.pepper_mint_plants", "Pepper-mint");
        add("tag.entity_type.floral_warfare.enchant_mint_plants", "Enchant-mint");
        add("tag.entity_type.floral_warfare.winter_mint_plants", "Winter-mint");
        add("tag.entity_type.floral_warfare.appease_mint_plants", "Appease-mint");
        add("tag.entity_type.floral_warfare.ail_mint_plants", "Ail-mint");
        add("tag.entity_type.floral_warfare.enforce_mint_plants", "Enforce-mint");
        add("tag.entity_type.floral_warfare.conceal_mint_plants", "Conceal-mint");
        add("tag.entity_type.floral_warfare.enlighten_mint_plants", "Enlighten-mint");
    }
    private void itemNames() {
        add(FWItems.GARDEN_POT.get(), "Garden Pot");
        add(FWItems.ZEN_BEACON.get(), "Zen Beacon");

        add(FWItems.PEA_SEED.get(), "Pea Seed");
        add(FWItems.SPORE.get(), "Spore");
        add(FWItems.CHILLED_PEA_SEED.get(), "Chilled Pea Seed");
        add(FWItems.BLAZING_PEA_SEED.get(), "Blazing Pea Seed");
        add(FWItems.CHARRED_PEA_SEED.get(), "Charred Pea Seed");
        add(FWItems.SUN.get(), "Sun");
        add(FWItems.RADIANT_SUN.get(), "Radiant Sun");
        add(FWItems.GARDENING_SHOVEL.get(), "Gardening Shovel");
        add(FWItems.WATERING_CAN.get(), "Watering Can");
        add(FWItems.GOLDEN_WATERING_CAN.get(), "Golden Watering Can");
        add(FWItems.SUN_POUCH.get(), "Sun Pouch");
        add(FWItems.ALMANAC.get(), "Almanac");

        add(FWItems.ZombieItems.BRAIN_FLAG.get(), "Brain Flag");
        add(FWItems.ZombieItems.SAFETY_CONE.get(), "Safety Cone");
        add(FWItems.ZombieItems.STAINED_BUCKET.get(), "Stained Bucket");
        add(FWItems.ZombieItems.MONUMENTAL_CONE.get(), "Monumental Cone");
        add(FWItems.ZombieItems.SACRED_BUCKET.get(), "Sacred Bucket");
        add(FWItems.ZombieItems.PIRATE_CONE.get(), "Pirate Cone");
        add(FWItems.ZombieItems.PIRATE_BUCKET.get(), "Pirate Bucket");
        add(FWItems.ZombieItems.ROWDY_CONE.get(), "Rowdy Cone");
        add(FWItems.ZombieItems.TOUGH_BUCKET.get(), "Tough Bucket");

//        add(FWItems.SEED_PACKET.get(), "Empty Seed Packet");

        add(FWItems.SPROUT.get(), "Sprout");
        add(FWItems.PEA_SPROUT.get(), "Pea Sprout");
//        add(FWItems.SUN_SPROUT.get(), "Sun Sprout");
//        add(FWItems.LATENT_SPROUT.get(), "Latent Sprout");
        add(FWItems.SHROOM_SPROUT.get(), "Shroom Sprout");

//        add(FWItems.SPROUTENTIAL.get(), "Sproutential");

        add(FWItems.SUN_BOMB.get(), "Sun Bomb");
        add(FWItems.ICY_SUN_BOMB.get(), "Icy Sun Bomb");

        add(FWItems.PLANT_MEGAPHONE.get(), "Plant Megaphone");

        add(FWItems.SUNFLOWER_SEED_COOKIE.get(), "Sunflower Seed Cookie");
        add(FWItems.PEA_SOUP.get(), "Pea Soup");
        add(FWItems.POP_OTATO_CHIP.get(), "Pop-Otato Chip");

        add(FWItems.FERTILIZER.get(), "Fertilizer");

        add(FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET.get(), "Peashooter Seed Packet");
        add(FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET.get(), "Sunflower Seed Packet");
        add(FWItems.PlantSeedPackets.CHERRY_BOMB_SEED_PACKET.get(), "Cherry Bomb Seed Packet");
        add(FWItems.PlantSeedPackets.WALL_NUT_SEED_PACKET.get(), "Wall-nut Seed Packet");
        add(FWItems.PlantSeedPackets.POTATO_MINE_SEED_PACKET.get(), "Potato Mine Seed Packet");
        add(FWItems.PlantSeedPackets.SNOW_PEA_SEED_PACKET.get(), "Snow Pea Seed Packet");
        add(FWItems.PlantSeedPackets.CHOMPER_SEED_PACKET.get(), "Chomper Seed Packet");
        add(FWItems.PlantSeedPackets.REPEATER_SEED_PACKET.get(), "Repeater Seed Packet");

        add(FWItems.PlantSeedPackets.PUFF_SHROOM_SEED_PACKET.get(), "Puff Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.SUN_SHROOM_SEED_PACKET.get(), "Sun Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.FUME_SHROOM_SEED_PACKET.get(), "Fume Shroom Seed Packet");
//        add(FWItems.PlantSeedPackets.GRAVE_BUSTER_SEED_PACKET.get(), "Grave Buster Seed Packet");
//        add(FWItems.PlantSeedPackets.HYPNO_SHROOM_SEED_PACKET.get(), "Hypno Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.SCAREDY_SHROOM_SEED_PACKET.get(), "Scaredy Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET.get(), "Ice Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.DOOM_SHROOM_SEED_PACKET.get(), "Doom Shroom Seed Packet");

        add(FWItems.PlantSeedPackets.LILY_PAD_SEED_PACKET.get(), "Lily Pad Seed Packet");
//        add(FWItems.SQUASH_SEED_PACKET.get(), "Squash Seed Packet");
        add(FWItems.PlantSeedPackets.THREEPEATER_SEED_PACKET.get(), "Threepeater Seed Packet");
//        add(FWItems.TANGLE_KELP_SEED_PACKET.get(), "Tangle Kelp Seed Packet");
//        add(FWItems.JALAPENO_SEED_PACKET.get(), "Jalapeno Seed Packet");
//        add(FWItems.SPIKEWEED_SEED_PACKET.get(), "Spikeweed Seed Packet");
//        add(FWItems.TORCHWOOD_SEED_PACKET.get(), "Torchwood Seed Packet");
        add(FWItems.PlantSeedPackets.TALL_NUT_SEED_PACKET.get(), "Tall-nut Seed Packet");

//        add(FWItems.SEA_SHROOM_SEED_PACKET.get(), "Sea Shroom Packet");
        add(FWItems.PlantSeedPackets.PLANTERN_SEED_PACKET.get(), "Planter Seed Packet");
        add(FWItems.PlantSeedPackets.CACTUS_SEED_PACKET.get(), "Cactus Seed Packet");
//        add(FWItems.BLOVER_SEED_PACKET.get(), "Blover Seed Packet");
        add(FWItems.PlantSeedPackets.SPLIT_PEA_SEED_PACKET.get(), "Split Pea Seed Packet");
//        add(FWItems.STARFRUIT_SEED_PACKET.get(), "Starfruit Seed Packet");
        add(FWItems.PlantSeedPackets.PUMPKIN_SEED_PACKET.get(), "Pumpkin Seed Packet");
//        add(FWItems.MAGNET_SHROOM_SEED_PACKET.get(), "Magnet Shroom Seed Packet");

        add(FWItems.PlantSeedPackets.CABBAGE_PULT_SEED_PACKET.get(), "Cabbage-pult Seed Packet");
//        add(FWItems.FLOWER_POT_SEED_PACKET.get(), "Flower Pot Seed Packet");
        add(FWItems.PlantSeedPackets.KERNEL_PULT_SEED_PACKET.get(), "Kernel-pult Seed Packet");
//        add(FWItems.COFFEE_BEAN_SEED_PACKET.get(), "Coffee Bean Seed Packet");
//        add(FWItems.GARLIC_SEED_PACKET.get(), "Garlic Seed Packet");
//        add(FWItems.UMBRELLA_SEED_PACKET.get(), "Umbrella Seed Packet");
//        add(FWItems.MARIGOLD_SEED_PACKET.get(), "Marigold Seed Packet");
        add(FWItems.PlantSeedPackets.MELON_PULT_SEED_PACKET.get(), "Melon-pult Seed Packet");

        add(FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET.get(), "Gatling Pea Seed Packet");
        add(FWItems.PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET.get(), "Twin Sunflower Seed Packet");
//        add(FWItems.GLOOM_SHROOM_SEED_PACKET.get(), "Gloom Shroom Seed Packet");
        add(FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET.get(), "Cattail Seed Packet");
        add(FWItems.PlantSeedPackets.WINTER_MELON_SEED_PACKET.get(), "Winter Melon Seed Packet");
//        add(FWItems.GOLD_MAGNET_SEED_PACKET.get(), "Gold Magnet Seed Packet");
//        add(FWItems.SPIKEROCK_SEED_PACKET.get(), "Spikerock Seed Packet");
//        add(FWItems.COB_CANNON_SEED_PACKET.get(), "Cob Cannon Seed Packet");

        add(FWItems.PlantSeedPackets.EXPLODE_O_NUT_SEED_PACKET.get(), "Explode-O-Nut Seed Packet");

        add(FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET.get(), "Fire Pea Seed Packet");
        add(FWItems.PlantSeedPackets.ELECTRO_PEA_SEED_PACKET.get(), "Electro Pea Seed Packet");

        add(FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET.get(), "Scatter-Tail Seed Packet");
        add(FWItems.PlantSeedPackets.CURENDULA_SEED_PACKET.get(), "Curendula Seed Packet");

        add(FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET.get(), "Frost Pea Seed Packet");

        add(FWItems.PlantSeedPackets.GHOST_PEPPER_SEED_PACKET.get(), "Ghost Pepper Seed Packet");
        add(FWItems.PlantSeedPackets.SNAPDRAGON_SEED_PACKET.get(), "Snapdragon Seed Packet");
        add(FWItems.PlantSeedPackets.SHADOW_PEA_SEED_PACKET.get(), "Shadow Pea Seed Packet");

        // DLC
        add(FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET.get(), "Ampliflower Seed Packet");

        add(FWItems.PlantSeedPackets.SOLAR_PEA_SEED_PACKET.get(), "Solar Pea Seed Packet");

        // ZOMBIES
        add(FWItems.ZombiePackets.BROWNCOAT_GRAVE_PACKET.get(), "Browncoat Grave Packet");
        add(FWItems.ZombiePackets.CONEHEAD_GRAVE_PACKET.get(), "Conehead Grave Packet");
        add(FWItems.ZombiePackets.BUCKETHEAD_GRAVE_PACKET.get(), "Buckethead Grave Packet");
    }
    private void blockNames() {
//        add(FWBlocks.GARDEN_POT.get(), "Garden Pot");
//        add(FWBlocks.ZEN_BEACON.get(), "Zen Beacon");
        add(FWBlocks.DIRT_GARDEN_POT.get(), "Dirt Garden Pot");
        add(FWBlocks.WATER_GARDEN_POT.get(), "Water Garden Pot");
    }
    void blockInteraction() {
        add(FWIdentifiers.Interaction.occupiedPot, "Pot is occupied");
    }
    private void mobEffects() {
        addEffect(FWEffects.CHILLED_EFFECT, "Chilled");
        addEffect(FWEffects.FREEZE_EFFECT, "Frozen");
        addEffect(FWEffects.HYPNOTIZED, "Hypnotized");
        addEffect(FWEffects.AILMENT, "Ailment");
        addEffect(FWEffects.FLORAL_CHEER, "Floral Cheer");
        addEffect(FWEffects.CURENDULAS_BLESSINGS, "Curendula's Blessings");
        addEffect(FWEffects.Z_SIGNAL, "Z-Signal");
        addEffect(FWEffects.BUTTERED, "Buttered");
    }
    private void plantEntities() {
        add(FWEntityTypes.Projectiles.PEA.get(), "Pea");
        add(FWEntityTypes.Projectiles.FROZEN_PEA.get(), "Frozen Pea");
        add(FWEntityTypes.Projectiles.FLAMED_PEA.get(), "Flamed Pea");
        add(FWEntityTypes.Projectiles.SPORE.get(), "Spore");
        add(FWEntityTypes.Projectiles.FUME.get(), "Fume");
        add(FWEntityTypes.Misc.SUN_ORB.get(), "Sun");
        add(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), "Healing Sun");
        add(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), "Sun");

        add(FWEntityTypes.Plants.SPROUT.get(), "Sprout");
        add(FWEntityTypes.Plants.PEA_SPROUT.get(), "Pea Sprout");
        add(FWEntityTypes.Plants.SUN_SPROUT.get(), "Sun Sprout");
        add(FWEntityTypes.Plants.LATENT_SPROUT.get(), "Latent Sprout");
        add(FWEntityTypes.Plants.SHROOM_SPROUT.get(), "Shroom Sprout");

        add(FWEntityTypes.Plants.PEASHOOTER.get(), "Peashooter");
        add(FWEntityTypes.Plants.SUNFLOWER.get(), "Sunflower");
        add(FWEntityTypes.Plants.CHERRY_BOMB.get(), "Cherry Bomb");
        add(FWEntityTypes.Plants.WALL_NUT.get(), "Wall-nut");
        add(FWEntityTypes.Plants.POTATO_MINE.get(), "Potato Mine");
        add(FWEntityTypes.Plants.SNOW_PEA.get(), "Snow Pea");
        add(FWEntityTypes.Plants.CHOMPER.get(), "Chomper");
        add(FWEntityTypes.Plants.REPEATER.get(), "Repeater");

        add(FWEntityTypes.Plants.PUFF_SHROOM.get(), "Puff Shroom");
        add(FWEntityTypes.Plants.SUN_SHROOM.get(), "Sun Shroom");
        add(FWEntityTypes.Plants.FUME_SHROOM.get(), "Fume Shroom");
//        add(FWEntityTypes.Plants.GRAVE_BUTSTER.get(), "Grave Buster");
//        add(FWEntityTypes.Plants.HYPNO_SHROOM.get(), "Hypno Shroom");
        add(FWEntityTypes.Plants.SCAREDY_SHROOM.get(), "Scaredy Shroom");
        add(FWEntityTypes.Plants.ICE_SHROOM.get(), "Ice Shroom");
        add(FWEntityTypes.Plants.DOOM_SHROOM.get(), "Doom Shroom");

        add(FWEntityTypes.Plants.LILY_PAD.get(), "Lily Pad");
//        add(FWEntityTypes.Plants.SQUASH.get(), "Squash");
//        add(FWEntityTypes.Plants.THREEPEATER.get(), "Threepeater");
//        add(FWEntityTypes.Plants.TANGLE_KELP.get(), "Tangle Kelp");
//        add(FWEntityTypes.Plants.JALAPENO.get(), "Jalapeno");
//        add(FWEntityTypes.Plants.TORCHWOOD.get(), "Torchwood");
        add(FWEntityTypes.Plants.TALL_NUT.get(), "Tall-nut");
//        add(FWEntityTypes.Plants.SPIKEWEED.get(), "Spikeweed");

//        add(FWEntityTypes.Plants.SEA_SHROOM.get(), "Sea Shroom");
        add(FWEntityTypes.Plants.PLANTERN.get(), "Plantern");
        add(FWEntityTypes.Plants.CACTUS.get(), "Cactus");
//        add(FWEntityTypes.Plants.BLOVER.get(), "Blover");
//        add(FWEntityTypes.Plants.SPLIT_PEA.get(), "Split Pea");
//        add(FWEntityTypes.Plants.STARFRUIT.get(), "Starfruit");
        add(FWEntityTypes.Plants.PUMPKIN.get(), "Pumpkin");
//        add(FWEntityTypes.Plants.MAGNET_SHROOM.get(), "Magnet Shroom");

        add(FWEntityTypes.Plants.CABBAGE_PULT.get(), "Cabbage-pult");
//        add(FWEntityTypes.Plants.FLOWER_POT.get(), "Flower Pot");
        add(FWEntityTypes.Plants.KERNEL_PULT.get(), "Kernel-pult");
//        add(FWEntityType.Plants.COFFEE_BEAN.get(), "Coffee Bean");
//        add(FWEntityType.Plants.GARLIC.get(), "Garlic");
//        add(FWEntityType.Plants.UMBRELLA.get(), "Umbrella");
//        add(FWEntityType.Plants.MARIGOLD.get(), "Marigold");
        add(FWEntityTypes.Plants.MELON_PULT.get(), "Melon-pult");

        add(FWEntityTypes.Plants.GATLING_PEA.get(), "Gatling Pea");
        add(FWEntityTypes.Plants.TWIN_SUNFLOWER.get(), "Twin Sunflower");
//        add(FWEntityType.Plants.GLOOM_SHROOM.get(), "Gloom Shroom");
        add(FWEntityTypes.Plants.CATTAIL.get(), "Cattail");
        add(FWEntityTypes.Plants.WINTER_MELON.get(), "Winter Melon");
//        add(FWEntityType.GOLD_MAGNET.get(), "Gold Magnet");
//        add(FWEntityType.SPIKEROCK.get(), "Spikerock");
//        add(FWEntityType.COB_CANNON.get(), "Cob Cannon");

        add(FWEntityTypes.Plants.EXPLODE_O_NUT.get(), "Explode-O-Nut");

        add(FWEntityTypes.Plants.FIRE_PEA.get(), "Fire Pea");
        add(FWEntityTypes.Plants.ELECTRO_PEA.get(), "Electro Pea");
        add(FWEntityTypes.Plants.GHOST_PEPPER.get(), "Ghost Pepper");
        add(FWEntityTypes.Plants.SNAPDRAGON.get(), "Snapdragon");
        add(FWEntityTypes.Plants.SHADOW_PEA.get(), "Shadow Pea");

        add(FWEntityTypes.Plants.SCATTER_TAIL.get(), "Scatter-Tail");
        add(FWEntityTypes.Plants.CURENDULA.get(), "Curendula");

        add(FWEntityTypes.Plants.FROST_PEA.get(), "Frost Pea");

        // DLC
        add(FWEntityTypes.Plants.AMPLIFLOWER.get(), "Ampliflower");

        add(FWEntityTypes.Plants.SOLAR_PEA.get(), "Solar Pea");
    }
    private void zombieEntities() {
        add(FWEntityTypes.Zombies.BROWN_COAT.get(), "Browncoat");
    }
    private void personalityNames() {
        add("jade.floral_warfare.plant_personality.mood", "Mood");
        add("jade.floral_warfare.plant_personality.cheerful", "Cheerful");
        add("jade.floral_warfare.plant_personality.courageous", "Courageous");
        add("jade.floral_warfare.plant_personality.determined", "Determined");
        add("jade.floral_warfare.plant_personality.insecure", "Insecure");
        add("jade.floral_warfare.plant_personality.narcissistic", "Narcissistic");
        add("jade.floral_warfare.plant_personality.neurotic", "Neurotic");
        add("jade.floral_warfare.plant_personality.sage", "Sage");

        add("personality.floral_warfare.mood", "Mood");
        add("personality.floral_warfare.cheerful", "Cheerful");
        add("personality.floral_warfare.courageous", "Courageous");
        add("personality.floral_warfare.determined", "Determined");
        add("personality.floral_warfare.insecure", "Insecure");
        add("personality.floral_warfare.narcissistic", "Narcissistic");
        add("personality.floral_warfare.neurotic", "Neurotic");
    }
    private void families() {
        addFamily(FWPlantFamilies.FILA_MINT, "Fila-mint");
        addFamily(FWPlantFamilies.REINFORCE_MINT, "Reinforce-mint");
        addFamily(FWPlantFamilies.BOMBARD_MINT, "Bombard-mint");
        addFamily(FWPlantFamilies.ARMA_MINT, "Arma-mint");
        addFamily(FWPlantFamilies.CONTAIN_MINT, "Contain-mint");
        addFamily(FWPlantFamilies.SPEAR_MINT, "Spear-mint");
        addFamily(FWPlantFamilies.PEPPER_MINT, "Pepper-mint");
        addFamily(FWPlantFamilies.ENCHANT_MINT, "Enchant-mint");
        addFamily(FWPlantFamilies.WINTER_MINT, "Winter-mint");
        addFamily(FWPlantFamilies.APPEASE_MINT, "Appease-mint");
        addFamily(FWPlantFamilies.AIL_MINT, "Ail-mint");
        addFamily(FWPlantFamilies.ENFORCE_MINT, "Enforce-mint");
        addFamily(FWPlantFamilies.CONCEAL_MINT, "Conceal-mint");
        addFamily(FWPlantFamilies.ENLIGHTEN_MINT, "Enlighten-mint");
    }

    public void addSoundSubtitles(String sub, String name) {
        add("subtitle.entity.floral_warfare." + sub, name);
    }
    public void addDamage(String sub, String type1, String type2, String type3) {
        if (!type1.isEmpty())
            add("death.attack." + sub, type1);
        if (!type2.isEmpty())
            add("death.attack." + sub + ".player", type2);
        if (!type3.isEmpty())
            add("death.attack." + sub + ".player.item", type3);
    }
    public void add(Supplier<Attribute> attribute, String name) {
        add(attribute.get().getDescriptionId(), name);
    }
    public void addFamily(Supplier<PlantFamily> familySupplier, String name) { add(familySupplier.get().getDescriptionId(), name); }
}
