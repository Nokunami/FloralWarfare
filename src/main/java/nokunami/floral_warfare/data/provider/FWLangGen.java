package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import nokunami.floral_warfare.common.registries.*;
import nokunami.floral_warfare.compat.jade.FWJadeIdentifier;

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

        add("itemGroup.floral_warfare.items", "Floral Warfare: Items");
        add("itemGroup.floral_warfare.plants", "Floral Warfare: Plants");
        add("itemGroup.floral_warfare.zombies", "Floral Warfare: Zombies");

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
        add("entity.floral_warfare.plant_fallen", "%s has Fallen");
        add("entity.floral_warfare.plant_aggro_true_desc", "Aggressive");
        add("entity.floral_warfare.plant_aggro_false_desc", "Neutral");
        add("entity.floral_warfare.bombard_mint_cooldown", "%s is on cooldown.");

        add("particle.floral_warfare.potato_mine_spudow", "SPUDOW!");

        jade();
        sound();
        tagNames();
        itemNames();
        blockNames();
        gardenRaid();
        mobEffects();
        damageTypes();
        plantEntities();
        personalityNames();
    }

    private void gardenRaid() {
        add("event.floral_warfare.garden_raid", "Garden Raid Test");
        add("event.floral_warfare.garden_raid.victory", "Victory");
        add("event.floral_warfare.garden_raid.defeat", "Defeat");
        add("event.floral_warfare.garden_raid.zombies_remaining", "Zombies Remaining: %s");
    }

    private void jade() {
        add("config.jade.plugin_" + FWJadeIdentifier.FW_PLANT_MORAL.toLanguageKey(), "Plant Info");
        add("config.jade.plugin_" + FWJadeIdentifier.FW_PLANT_FAMILY.toLanguageKey(), "Plant Family");
        add("config.jade.plugin_" + FWJadeIdentifier.FW_PLANT_INFO.toLanguageKey(), "Sun Info");
        add("config.jade.plugin_" + FWJadeIdentifier.FW_PLANT_GARDENER.toLanguageKey(), "Gardener Info");
        add("jade.floral_warfare.gardenr", "Gardener: %s");
        add("config.jade.plugin_" + FWJadeIdentifier.FW_PLANT_PERSONALITY_DEBUG.toLanguageKey(), "Personality Debug Info");
        add("jade.floral_warfare.plant_exp_maxed", "Exp: MAX");
        add("jade.floral_warfare.plant_exp", "Exp: %s");
        add("jade.floral_warfare.age", "Age: %s");
        add("jade.floral_warfare.plant_morale", "Plant Morale: %s");
        add("jade.floral_warfare.temp_morale", "+%s");

        add("jade.floral_warfare.solar_bank", "Solar Bank: %s / %s");
        add("jade.floral_warfare.action_time", "Action Time: %s");
        add("jade.floral_warfare.sun_cooldown", "Sun Cooldown: %s");
        add("jade.floral_warfare.sun_production_paused", "Sun Production Paused");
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
        addSoundSubtitles("fertilize", "Fertilized Plant");
        addSoundSubtitles("growth", "Plant Growth");

        addSoundSubtitles("planting", "Planting");
        addSoundSubtitles("planting_alt", "Shoveling Plant");
        addSoundSubtitles("buzzer", "Buzzer");
        addSoundSubtitles("generic_splat", "Splat");
        addSoundSubtitles("collect_sun", "Sun Collected");
        addSoundSubtitles("throw", "Throw");
        addSoundSubtitles("produce_sun", "Sun Produced");
        addSoundSubtitles("limb_pop", "Limb Pop");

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
        addSoundSubtitles("planting_aquatic_alt", "Shoveling Plant");
        addSoundSubtitles("explosion", "Explosion");
        addSoundSubtitles("fire_pea", "Fire Pea Shoots");
        addSoundSubtitles("fire_pea_ignite", "Fire Pea Impact");

        addSoundSubtitles("plantern", "God");
        addSoundSubtitles("magnetize", "Magnetized");

        addSoundSubtitles("kernel_impact", "Kernel Impact");
        addSoundSubtitles("melon_impact", "Melon Impact");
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

        add(FWItems.ZombieItems.BRAIN_FLAG.get(), "Brain Flag");
        add(FWItems.ZombieItems.SAFETY_CONE.get(), "Safety Cone");
        add(FWItems.ZombieItems.STAINED_BUCKET.get(), "Stained Bucket");
        add(FWItems.ZombieItems.MONUMENTAL_CONE.get(), "Monumental Cone");
        add(FWItems.ZombieItems.SACRED_BUCKET.get(), "Sacred Bucket");
        add(FWItems.ZombieItems.PIRATE_CONE.get(), "Pirate Cone");
        add(FWItems.ZombieItems.PIRATE_BUCKET.get(), "Pirate Bucket");
        add(FWItems.ZombieItems.ROWDY_CONE.get(), "Rowdy Cone");
        add(FWItems.ZombieItems.TOUGH_BUCKET.get(), "Tough Bucket");

        add(FWItems.SEED_PACKET.get(), "Empty Seed Packet");

        add(FWItems.SPROUT.get(), "Sprout");
        add(FWItems.PEA_SPROUT.get(), "Pea Sprout");
        add(FWItems.SUN_SPROUT.get(), "Sun Sprout");
        add(FWItems.LATENT_SPROUT.get(), "Latent Sprout");
        add(FWItems.SHROOM_SPROUT.get(), "Shroom Sprout");

        add(FWItems.SPROUTENTIAL.get(), "Sproutential");

        add(FWItems.SUN_BOMB.get(), "Sun Bomb");
        add(FWItems.ICY_SUN_BOMB.get(), "Icy Sun Bomb");

        add(FWItems.PLANT_COMMAND_ITEM.get(), "Plant Megaphone");

        add(FWItems.SUNFLOWER_SEED_COOKIE.get(), "Sunflower Seed Cookie");
        add(FWItems.PEA_SOUP.get(), "Pea Soup");
        add(FWItems.POP_OTATO_CHIP.get(), "Pop-Otato Chip");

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
//        add(FWItems.CACTUS_SEED_PACKET.get(), "Cactus Seed Packet");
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

        // DLC
        add(FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET.get(), "Ampliflower Seed Packet");

        add(FWItems.PlantSeedPackets.SOLAR_PEA_SEED_PACKET.get(), "Solar Pea Seed Packet");
    }
    private void blockNames() {
//        add(FWBlocks.GARDEN_POT.get(), "Garden Pot");
//        add(FWBlocks.ZEN_BEACON.get(), "Zen Beacon");
    }
    private void mobEffects() {
        addEffect(FWEffects.CHILLED_EFFECT, "Chilled");
        addEffect(FWEffects.FREEZE_EFFECT, "Frozen");
        addEffect(FWEffects.HYPNOTIZED, "Hypnotized");
        addEffect(FWEffects.AILMENT, "Ailment");
        addEffect(FWEffects.FLORAL_CHEER, "Floral Cheer");
        addEffect(FWEffects.CURENDULAS_BLESSINGS, "Curendula's Blessings");
    }
    private void plantEntities() {
        add(FWEntityTypes.PEA.get(), "Pea");
        add(FWEntityTypes.SPORE.get(), "Spore");
        add(FWEntityTypes.FUME.get(), "Fume");
        add(FWEntityTypes.SUN.get(), "Sun");
        add(FWEntityTypes.PLANT_HEALING_SUN.get(), "Healing Sun");
        add(FWEntityTypes.PLANT_SUN.get(), "Sun");

        add(FWEntityTypes.SPROUT.get(), "Sprout");
        add(FWEntityTypes.PEA_SPROUT.get(), "Pea Sprout");
        add(FWEntityTypes.SUN_SPROUT.get(), "Sun Sprout");
        add(FWEntityTypes.LATENT_SPROUT.get(), "Latent Sprout");
        add(FWEntityTypes.SHROOM_SPROUT.get(), "Shroom Sprout");

        add(FWEntityTypes.PEASHOOTER.get(), "Peashooter");
        add(FWEntityTypes.SUNFLOWER.get(), "Sunflower");
        add(FWEntityTypes.CHERRY_BOMB.get(), "Cherry Bomb");
        add(FWEntityTypes.WALL_NUT.get(), "Wall-nut");
        add(FWEntityTypes.POTATO_MINE.get(), "Potato Mine");
        add(FWEntityTypes.SNOW_PEA.get(), "Snow Pea");
        add(FWEntityTypes.CHOMPER.get(), "Chomper");
        add(FWEntityTypes.REPEATER.get(), "Repeater");

        add(FWEntityTypes.PUFF_SHROOM.get(), "Puff Shroom");
        add(FWEntityTypes.SUN_SHROOM.get(), "Sun Shroom");
        add(FWEntityTypes.FUME_SHROOM.get(), "Fume Shroom");
//        add(FWEntityTypes.GRAVE_BUTSTER.get(), "Grave Buster");
//        add(FWEntityTypes.HYPNO_SHROOM.get(), "Hypno Shroom");
        add(FWEntityTypes.SCAREDY_SHROOM.get(), "Scaredy Shroom");
        add(FWEntityTypes.ICE_SHROOM.get(), "Ice Shroom");
        add(FWEntityTypes.DOOM_SHROOM.get(), "Doom Shroom");

        add(FWEntityTypes.LILY_PAD.get(), "Lily Pad");
//        add(FWEntityTypes.SQUASH.get(), "Squash");
//        add(FWEntityTypes.THREEPEATER.get(), "Threepeater");
//        add(FWEntityTypes.TANGLE_KELP.get(), "Tangle Kelp");
//        add(FWEntityTypes.JALAPENO.get(), "Jalapeno");
//        add(FWEntityTypes.SPIKEWEED.get(), "Spikeweed");
//        add(FWEntityTypes.TORCHWOOD.get(), "Torchwood");
//        add(FWEntityTypes.TALL_NUT.get(), "Tall-nut");

//        add(FWEntityTypes.SEA_SHROOM.get(), "Sea Shroom");
        add(FWEntityTypes.PLANTERN.get(), "Plantern");
//        add(FWEntityTypes.CACTUS.get(), "Cactus");
//        add(FWEntityTypes.BLOVER.get(), "Blover");
//        add(FWEntityTypes.SPLIT_PEA.get(), "Split Pea");
//        add(FWEntityTypes.STARFRUIT.get(), "Starfruit");
        add(FWEntityTypes.PUMPKIN.get(), "Pumpkin");
//        add(FWEntityTypes.MAGNET_SHROOM.get(), "Magnet Shroom");

        add(FWEntityTypes.CABBAGE_PULT.get(), "Cabbage-pult");
//        add(FWEntityTypes.FLOWER_POT.get(), "Flower Pot");
        add(FWEntityTypes.KERNEL_PULT.get(), "Kernel-pult");
//        add(FWEntityType.COFFEE_BEAN.get(), "Coffee Bean");
//        add(FWEntityType.GARLIC.get(), "Garlic");
//        add(FWEntityType.UMBRELLA.get(), "Umbrella");
//        add(FWEntityType.MARIGOLD.get(), "Marigold");
        add(FWEntityTypes.MELON_PULT.get(), "Melon-pult");

        add(FWEntityTypes.GATLING_PEA.get(), "Gatling Pea");
        add(FWEntityTypes.TWIN_SUNFLOWER.get(), "Twin Sunflower");
//        add(FWEntityType.GLOOM_SHROOM.get(), "Gloom Shroom");
        add(FWEntityTypes.CATTAIL.get(), "Cattail");
        add(FWEntityTypes.WINTER_MELON.get(), "Winter Melon");
//        add(FWEntityType.GOLD_MAGNET.get(), "Gold Magnet");
//        add(FWEntityType.SPIKEROCK.get(), "Spikerock");
//        add(FWEntityType.COB_CANNON.get(), "Cob Cannon");

        add(FWEntityTypes.EXPLODE_O_NUT.get(), "Explode-O-Nut");

        add(FWEntityTypes.FIRE_PEA.get(), "Fire Pea");
        add(FWEntityTypes.ELECTRO_PEA.get(), "Electro Pea");

        add(FWEntityTypes.SCATTER_TAIL.get(), "Scatter-Tail");
        add(FWEntityTypes.CURENDULA.get(), "Curendula");

        add(FWEntityTypes.FROST_PEA.get(), "Frost Pea");

        // DLC
        add(FWEntityTypes.AMPLIFLOWER.get(), "Ampliflower");

        add(FWEntityTypes.SOLAR_PEA.get(), "Solar Pea");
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
}
