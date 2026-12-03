package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.common.data.LanguageProvider;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.registries.*;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;
import nokunami.floral_warfare.ids.FWId;
import nokunami.floral_warfare.ids.Jade;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.*;
import static nokunami.floral_warfare.common.registries.FWItems.PlantSeedPackets.*;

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

//        add(TabIds.plantItemsLang, "Floral Warfare: Plant Items");
//        add(TabIds.plantsLang, "Floral Warfare: Plants");
//        add(TabIds.zombieItemsLang, "Floral Warfare: Zombie Items");
//        add(TabIds.zombiesLang, "Floral Warfare: Zombies");

        add("item.floral_warfare.insufficient_sun", "Not enough sun");
        add("item.floral_warfare.invalid_planting", "Can't plant here");
        add("item.floral_warfare.upgrade_plant_failed", "Plant on %s");
        add("item.floral_warfare.gardening_shovel_desc_1", "Lets you dig up a plant to make room for another plant.");
        add("item.floral_warfare.gardening_shovel_desc_2", "Does not work on busy or tamed plants.");
        add("item.floral_warafre.zombie_armo_desc", "When zombies wear this, they think it protects them... probably won't work on you though.");
        add("item.floral_warfare.sun_pouch.sun_count_desc", "Sun: %s");

//        add("entity.floral_warfare.plant_sit_desc", "Waiting");
//        add("entity.floral_warfare.plant_unsit_desc", "Following");
//        add("entity.floral_warfare.plant_sleep_interact", "%s is asleep.");
//        add("entity.floral_warfare.plant_fallen", "%s has Fallen");
//        add(EntityInteractIds.plantSwooned, "%s has Fallen. (%s)");
//        add("entity.floral_warfare.plant_aggro_true_desc", "Aggressive");
//        add("entity.floral_warfare.plant_aggro_false_desc", "Neutral");
//        add("entity.floral_warfare.bombard_mint_cooldown", "%s is on cooldown.");
//        add(EntityInteractIds.bombardMintCooldown, "%s is on cooldown.");

        add("particle.floral_warfare.potato_mine_spudow", "SPUDOW!");

        attribute(FWAttributes.SOLAR_BANK, "Solar Bank");
        attribute(FWAttributes.ACCUMULATION_TIME, "Accumulation Time");
        attribute(FWAttributes.PACKET_COOLDOWN, "Packet Cooldown");

        jade();
        almanacTooltip();
        sound();
        tagNames();
        itemNames();
        blockNames();
        gardenRaid();
        mobEffects();
        damageTypes();
        buffStatuses();
        plantEntities();
        zombieEntities();
        personalityNames();
        blockInteraction();
        families();
        FWId.langGen(this);
    }

    private void gardenRaid() {
        add("event.floral_warfare.garden_raid", "Garden Raid Test");
        add("event.floral_warfare.garden_raid.victory", "Victory");
        add("event.floral_warfare.garden_raid.defeat", "Defeat");
        add("event.floral_warfare.garden_raid.zombies_remaining", "Zombies Remaining: %s");
    }

    private void jade() {
        add("config.jade.plugin_" + Jade.FW_PLANT_MORAL.toLanguageKey(), "Plant Info");
        add("config.jade.plugin_" + Jade.FW_PLANT_FAMILY.toLanguageKey(), "Plant Family");
        add("config.jade.plugin_" + Jade.FW_PLANT_INFO.toLanguageKey(), "Sun Info");
        add("config.jade.plugin_" + Jade.FW_PLANT_GARDENER.toLanguageKey(), "Gardener Info");
        add("config.jade.plugin_" + Jade.FW_SUN_PRODUCER_INFO.toLanguageKey(), "Sun Producer");
        add("config.jade.plugin_" + Jade.FW_PLANT_PERSONALITY_DEBUG.toLanguageKey(), "Personality Debug Info");
        add("config.jade.plugin_" + Jade.FW_STATUS_BUFFS.toLanguageKey(), "Status Buff Info");
        add(Jade.Tooltip.morale, "Plant Morale: %s");
        add(Jade.Tooltip.moraleTemp, "+%s");
        add(Jade.Tooltip.age, "Age: %s");
        add(Jade.Tooltip.exp, "Exp: %s");
        add(Jade.Tooltip.expMaxed, "Exp: MAX");
        add(Jade.Tooltip.gardenerName, "Gardener: %s");
        add(Jade.Tooltip.solarBank, "Solar Bank: %s / %s");
        add(Jade.Tooltip.accumulationTime, ": %s / %s");

        add("jade.floral_warfare.action_time", "Action Time: %s");
        add("jade.floral_warfare.sun_cooldown", "Sun Cooldown: %s");
        add(Jade.Tooltip.sunProductionPaused, "Sun Production Paused");
        add("jade.floral_warfare.fuse_time", "Fuse: %s");
        add("jade.floral_warfare.explosion_cooldown", "Explosion Cooldown: %s");
        add("jade.floral_warfare.primed", "Primed");
        add("jade.floral_warfare.heal_cooldown", "Heal Cooldown: %s");

        add("jade.floral_warfare.personality", "%s");
        add("jade.floral_warfare.personality_shift", "%s | pId: %s");
        add("jade.floral_warfare.personality_pos", "Positive In: %s Ex: %s | Combat In: %s Ex: %s");
        add("jade.floral_warfare.personality_neg", "Negative In: %s Ex: %s | Combat In: %s Ex: %s");
    }
    private void almanacTooltip() {
//        add(AlmanacTooltip.health, "%s/%s");
//        add(AlmanacTooltip.healthDev, "%s/%s");
//        add(AlmanacTooltip.absorption, "(%s)");
//        add(AlmanacTooltip.experience, "Exp: %s");
//        add(AlmanacTooltip.maxLevel, "Exp: (MAX)");
//        add(AlmanacTooltip.actDelay, "Action time: %s (%s)");
    }

    private void sound() {
        add(getSub(FWSounds.FERTILIZE), "Fertilized");
        add(getSub(FWSounds.GROWTH), "Plant Growth");
        add(getSub(FWSounds.SPEED_UP_AGE), "Age sped up");

        add(getSub(FWSounds.PLANTING), "Planting");
        add(getSub(FWSounds.SHOVELING), "Plant shoveled");
        add(getSub(FWSounds.BUZZER), "Buzzer");
        add(getSub(FWSounds.GENERIC_SPLAT), "Splat");
        add(getSub(FWSounds.PEA_SPLAT), "Pea Splat");
        add(getSub(FWSounds.PEA_SPLAT_FREEZE), "Pea Splat");
        add(getSub(FWSounds.COLLECT_SUN_OLD), "Sun Collected");
        add(getSub(FWSounds.COLLECT_SUN), "Sun Collected");
        add(getSub(FWSounds.THROW), "Throw");
        add(getSub(FWSounds.PRODUCE_SUN), "Sun Produced");
        add(getSub(FWSounds.LIMBS_POP), "Limb Pop");

//        addSoundSubtitles("dirt_rise", "Rising Dirt");
//        addSoundSubtitles("spudow", "SPUDOW!");
//        addSoundSubtitles("snow_pea", "Snowpea Shoots");
//        addSoundSubtitles("frozen", "Something Froze");
//        addSoundSubtitles("explosion_fuse", "I think you should run");
//        addSoundSubtitles("cherry_bomb_explosion", "POWIE!");
        add(getSub(FWSounds.DIRT_RISE), "Rising Dirt");
        add(getSub(FWSounds.SPUDOW), "SPUDOW!");
        add(getSub(FWSounds.SNOW_PEA_SHOOT), "Snow Pea Shoots");
        add(getSub(FWSounds.FROZEN), "Something Froze");
        add(getSub(FWSounds.EXPLOSION_FUSE), "I think you should run");
        add(getSub(FWSounds.CHERRY_BOMB_EXPLOSION), "POWIE!");

//        addSoundSubtitles("puff_shoot", "Shroom Shoots");
//        addSoundSubtitles("fume_shoot", "Fume Shroom Shoots");
//        addSoundSubtitles("gravestone_rumble", "Gravestone Rumbles");
//        addSoundSubtitles("grave_munch", "Stone Munching");
//        addSoundSubtitles("hypnotized", "Hypnotized");
//        addSoundSubtitles("doom", "DOOOOOOM");
        add(getSub(FWSounds.PUFF_SHOOT), "Shroom Shoots");
        add(getSub(FWSounds.FUME_SHOOT), "Fume Shroom Shoots");
        add(getSub(FWSounds.GRAVESTONE_RUMBLE), "Gravestone Rumbles");
        add(getSub(FWSounds.GRAVE_MUNCH), "Stone Munching");
        add(getSub(FWSounds.HYPNOTIZED), "Hypnotized");
        add(getSub(FWSounds.DOOM), "DOOOOOOM!");

//        addSoundSubtitles("planting_aquatic", "Planting");
//        addSoundSubtitles("planting_aquatic_alt", "Plant shoveled");
//        addSoundSubtitles("explosion", "Explosion");
//        addSoundSubtitles("fire_pea", "Fire Pea Shoots");
//        addSoundSubtitles("fire_pea_ignite", "Fire Pea Impact");
        add(getSub(FWSounds.PLANTING_AQUATIC), "Planting");
        add(getSub(FWSounds.PLANTING_AQUATIC_ALT), "Plant shoveled");
        add(getSub(FWSounds.EXPLOSION), "Explosion");
        add(getSub(FWSounds.FIRE_PEA_SHOOT), "Fire Pea Shoots");
        add(getSub(FWSounds.FIRE_PEA_IGNITE), "Pea Ignites");

//        addSoundSubtitles("plantern", "God");
//        addSoundSubtitles("magnetize", "Magnetized");
        add(getSub(FWSounds.PLANTERN), "God");
        add(getSub(FWSounds.MAGNETIZE), "Magnetized");;

//        addSoundSubtitles("kernel_impact", "Kernel Impact");
//        addSoundSubtitles("melon_impact", "Melon Impact");
        add(getSub(FWSounds.KERNEL_IMPACT), "Kernel Impact");
        add(getSub(FWSounds.MELON_IMPACT_OLD), "Melon Impact");
        add(getSub(FWSounds.MELON_IMPACT), "Melon Impact");
        add(getSub(FWSounds.MELON_IMPACT_FREEZE), "Melon Impact");

        add(getSub(FWSounds.GATLING_PEA_SHOT), "Gatling Pea Shoots");

        add(getSub(FWSounds.WATERING_CAN_USE), "Watering Can Waters");
        add(getSub(FWSounds.WATER_DROPLET_SPLASH), "Splash");

        add(getSub(FWSounds.ZAP), "Zap!");
    }

    private void damageTypes() {
//        addDamage(FWDamageTypes.FILA, "%1$s was electrocuted", "%1$s was electrocuted by %2$s", "");
//        addDamage(FWDamageTypes.REINFORCE, "%1$s was killed", "%1$s was killed by %2$s", "");
//        addDamage(FWDamageTypes.BOMBARD, "%1$s blew up", "%1$s was in the blast radius of %2$s", "");
//        addDamage(FWDamageTypes.ARMA, "%1$s was killed", "%1$s was killed by %2$s", "");
//        addDamage(FWDamageTypes.CONTAIN, "%1$s was contained", "%1$s was contained by %2$s", "");
//        addDamage(FWDamageTypes.SPEAR, "%1$s was impaled", "%1$s was impaled by %2$s", "");
//        addDamage(FWDamageTypes.PEPPER, "%1$s couldn't handle the heat", "%1$s was burnt to a crisp by %2$s", "");
//        addDamage(FWDamageTypes.ENCHANT, "%1$s was killed with magic", "%1$s was killed by %2$s using magic", "");
//        addDamage(FWDamageTypes.WINTER, "%1$s froze up", "%1$s was frozen by %2$s", "");
//        addDamage(FWDamageTypes.APPEASE, "%1$s could not handle peas", "%1$s shot to death with peas by %2$s", "");
//        addDamage(FWDamageTypes.SPORE, "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
//        addDamage(FWDamageTypes.FUME, "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
//        addDamage(FWDamageTypes.AIL, "%1$s poisoned to death", "%1$s was electrocuted by %2$s", "");
//        addDamage(FWDamageTypes.ENFORCE, "%1$s was killed", "%1$s was killed by %2$s", "");
//        addDamage(FWDamageTypes.CONCEAL, "%1$s was consumed by darkness", "%1$s was killed by %2$s using darkness", "");
//        addDamage(FWDamageTypes.ENLIGHTEN, "%1$s was enlightened", "%1$s was enlightened by %2$s", "");

//        addDamage(FWDamageTypes.PLANT_NORMAL, "%1$s was vanquished", "%1$s was vanquished by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_BLAST, "%1$s was blasted to smithereens", "%1$s was blasted to smithereens by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_SMITE, "%1$s was smited", "%1$s was smited by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_FREEZE, "%1$s frozen up", "%1$s was frozen by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_BURN, "%1$s burnt to a crisp", "%1$s was burnt by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_PIERCE, "%1$s turn into a pin cushion", "%1$s was impaled by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_MAGIC, "%1$s was vanquished with magic!", "%1$s was dusted with magic by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_FUME, "%1$s was vanquished", "%1$s was vanquished by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_ELECTRIC, "%1$s was electrocuted", "%1$s was electrocuted by %2$s", "");
//        addDamage(FWDamageTypes.PLANT_POISON, "%1$s was dealt with AIL-intent", "%1$s was vanquished by %2$s with ailments", "");
//        addDamage(FWDamageTypes.PLANT_SHADOW, "%1$s was consumed by darkness", "%1$s was pushed into the shadow realm by %2$s", "");
        addDamage(FWDamageTypes.PLANT_NORMAL, "%1$s was vanquished by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_CHOMP, "%1$s became %2$s's delectable snack", "", "");
        addDamage(FWDamageTypes.PLANT_BLAST, "%1$s was blown to smithereens by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_SMITE, "%1$s was smited by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_FREEZE, "%1$s was frozen and shattered in a million pieces by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_BURN, "%1$s was burnt by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_PIERCE, "%1$s was turn into a pin cushion by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_MAGIC, "%1$s was nullified with magic! by %2$s!", "", "");
        addDamage(FWDamageTypes.PLANT_FUME, "%1$s was vanquished by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_ELECTRIC, "%1$s was electrocuted by %2$s", "", "");
        addDamage(FWDamageTypes.PLANT_POISON, "%1$s was dealt with by %2$s, with AIL-intent", "", "");
        addDamage(FWDamageTypes.PLANT_SHADOW, "%1$s was shoved into the shadow realm by %2$s", "", "");

//        addDamage(FWDamageTypes.ZOMBIE_EAT, "%1$s was eaten", "%1$s was eaten by %2$s", "");
//        addDamage(FWDamageTypes.ZOMBIE_CRASH, "%1$s was crushed", "%1$s was crushed by %2$s", "");
//        addDamage(FWDamageTypes.ZOMBIE_SMASH, "%1$s was smashed", "%1$s was smashed by %2$s", "");
        addDamage(FWDamageTypes.ZOMBIE_EAT, "%1$s was eaten by %2$s", "", "");
        addDamage(FWDamageTypes.ZOMBIE_CRASH, "%1$s was crushed by %2$s", "", "");
        addDamage(FWDamageTypes.ZOMBIE_SMASH, "%1$s was smashed by %2$s", "", "");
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
        add(FWItems.MALLET_ITEM.get(), "Mallet");
        add(FWItems.ALMANAC.get(), "Almanac");
        add(FWItems.SILVER_COIN.get(), "Silver Coin");
        add(FWItems.GOLD_COIN.get(), "Gold Coin");

        add(FWItems.MITO_FLORA.get(), "Mito Flora");
        add(FWItems.MITO_SEED.get(), "Mito Seed");
        add(FWItems.INV_TP.get(), "Inv TP");

        add(FWItems.ZombieItems.BRAIN_FLAG.get(), "Brain Flag");
        add(FWItems.ZombieItems.SAFETY_CONE.get(), "Safety Cone");
        add(FWItems.ZombieItems.STAINED_BUCKET.get(), "Stained Bucket");
//        add(FWItems.ZombieItems.MONUMENTAL_CONE.get(), "Monumental Cone");
//        add(FWItems.ZombieItems.SACRED_BUCKET.get(), "Sacred Bucket");
//        add(FWItems.ZombieItems.PIRATE_CONE.get(), "Pirate Cone");
//        add(FWItems.ZombieItems.PIRATE_BUCKET.get(), "Pirate Bucket");
//        add(FWItems.ZombieItems.ROWDY_CONE.get(), "Rowdy Cone");
//        add(FWItems.ZombieItems.TOUGH_BUCKET.get(), "Tough Bucket");

//        add(FWItems.SEED_PACKET.get(), "Empty Seed Packet");

        add(FWItems.SPROUT.get(), "Sprout");
        add(FWItems.PEA_SPROUT.get(), "Pea Sprout");
        add(FWItems.SHROOM_SPROUT.get(), "Shroom Sprout");

        add(FWItems.SUN_BOMB.get(), "Sun Bomb");
        add(FWItems.ICY_SUN_BOMB.get(), "Icy Sun Bomb");
        add(FWItems.ZAPPY_SUN_BOMB.get(), "Zappy Sun Bomb");

        add(FWItems.PLANT_MEGAPHONE.get(), "Plant Megaphone");

        add(FWItems.SUNFLOWER_SEED_COOKIE.get(), "Sunflower Seed Cookie");
        add(FWItems.PEA_SOUP.get(), "Pea Soup");
        add(FWItems.POP_OTATO_CHIP.get(), "Pop-Otato Chip");

        add(FWItems.FERTILIZER.get(), "Fertilizer");

        add(PEASHOOTER_SEED_PACKET.get(), "Peashooter Seed Packet");
        add(SUNFLOWER_SEED_PACKET.get(), "Sunflower Seed Packet");
        add(CHERRY_BOMB_SEED_PACKET.get(), "Cherry Bomb Seed Packet");
        add(WALL_NUT_SEED_PACKET.get(), "Wall-nut Seed Packet");
        add(POTATO_MINE_SEED_PACKET.get(), "Potato Mine Seed Packet");
        add(SNOW_PEA_SEED_PACKET.get(), "Snow Pea Seed Packet");
        add(CHOMPER_SEED_PACKET.get(), "Chomper Seed Packet");
        add(REPEATER_SEED_PACKET.get(), "Repeater Seed Packet");

        add(PUFF_SHROOM_SEED_PACKET.get(), "Puff Shroom Seed Packet");
        add(SUN_SHROOM_SEED_PACKET.get(), "Sun Shroom Seed Packet");
        add(FUME_SHROOM_SEED_PACKET.get(), "Fume Shroom Seed Packet");
//        add(GRAVE_BUSTER_SEED_PACKET.get(), "Grave Buster Seed Packet");
//        add(HYPNO_SHROOM_SEED_PACKET.get(), "Hypno Shroom Seed Packet");
        add(SCAREDY_SHROOM_SEED_PACKET.get(), "Scaredy Shroom Seed Packet");
        add(ICE_SHROOM_SEED_PACKET.get(), "Ice Shroom Seed Packet");
        add(DOOM_SHROOM_SEED_PACKET.get(), "Doom Shroom Seed Packet");

        add(LILY_PAD_SEED_PACKET.get(), "Lily Pad Seed Packet");
//        add(FWItems.SQUASH_SEED_PACKET.get(), "Squash Seed Packet");
        add(THREEPEATER_SEED_PACKET.get(), "Threepeater Seed Packet");
//        add(FWItems.TANGLE_KELP_SEED_PACKET.get(), "Tangle Kelp Seed Packet");
//        add(FWItems.JALAPENO_SEED_PACKET.get(), "Jalapeno Seed Packet");
//        add(FWItems.SPIKEWEED_SEED_PACKET.get(), "Spikeweed Seed Packet");
//        add(FWItems.TORCHWOOD_SEED_PACKET.get(), "Torchwood Seed Packet");
        add(TALL_NUT_SEED_PACKET.get(), "Tall-nut Seed Packet");

//        add(FWItems.SEA_SHROOM_SEED_PACKET.get(), "Sea Shroom Packet");
        add(PLANTERN_SEED_PACKET.get(), "Plantern Seed Packet");
        add(CACTUS_SEED_PACKET.get(), "Cactus Seed Packet");
//        add(FWItems.BLOVER_SEED_PACKET.get(), "Blover Seed Packet");
        add(SPLIT_PEA_SEED_PACKET.get(), "Split Pea Seed Packet");
//        add(FWItems.STARFRUIT_SEED_PACKET.get(), "Starfruit Seed Packet");
        add(PUMPKIN_SEED_PACKET.get(), "Pumpkin Seed Packet");
//        add(FWItems.MAGNET_SHROOM_SEED_PACKET.get(), "Magnet Shroom Seed Packet");

        add(CABBAGE_PULT_SEED_PACKET.get(), "Cabbage-pult Seed Packet");
//        add(FWItems.FLOWER_POT_SEED_PACKET.get(), "Flower Pot Seed Packet");
        add(KERNEL_PULT_SEED_PACKET.get(), "Kernel-pult Seed Packet");
//        add(FWItems.COFFEE_BEAN_SEED_PACKET.get(), "Coffee Bean Seed Packet");
//        add(FWItems.GARLIC_SEED_PACKET.get(), "Garlic Seed Packet");
//        add(FWItems.UMBRELLA_SEED_PACKET.get(), "Umbrella Seed Packet");
        add(MARIGOLD_SEED_PACKET.get(), "Marigold Seed Packet");
        add(MELON_PULT_SEED_PACKET.get(), "Melon-pult Seed Packet");

        add(GATLING_PEA_SEED_PACKET.get(), "Gatling Pea Seed Packet");
        add(TWIN_SUNFLOWER_SEED_PACKET.get(), "Twin Sunflower Seed Packet");
        add(GLOOM_SHROOM_SEED_PACKET.get(), "Gloom Shroom Seed Packet");
        add(CATTAIL_SEED_PACKET.get(), "Cattail Seed Packet");
        add(WINTER_MELON_SEED_PACKET.get(), "Winter Melon Seed Packet");
//        add(FWItems.GOLD_MAGNET_SEED_PACKET.get(), "Gold Magnet Seed Packet");
//        add(FWItems.SPIKEROCK_SEED_PACKET.get(), "Spikerock Seed Packet");
//        add(FWItems.COB_CANNON_SEED_PACKET.get(), "Cob Cannon Seed Packet");

        add(EXPLODE_O_NUT_SEED_PACKET.get(), "Explode-O-Nut Seed Packet");

        add(FIRE_PEA_SEED_PACKET.get(), "Fire Pea Seed Packet");
        add(ELECTRO_PEA_SEED_PACKET.get(), "Electro Pea Seed Packet");

        add(SCATTER_TAIL_SEED_PACKET.get(), "Scatter-Tail Seed Packet");
        add(CURENDULA_SEED_PACKET.get(), "Curendula Seed Packet");

        add(FROST_PEA_SEED_PACKET.get(), "Frost Pea Seed Packet");

        add(GHOST_PEPPER_SEED_PACKET.get(), "Ghost Pepper Seed Packet");
        add(SNAPDRAGON_SEED_PACKET.get(), "Snapdragon Seed Packet");
        add(SHADOW_PEA_SEED_PACKET.get(), "Shadow Pea Seed Packet");
        add(LIGHTNING_REED_SEED_PACKET.get(), "Lightning Reed Seed Packet");
        add(COLD_SNAPDRAGON_SEED_PACKET.get(), "Cold Snapdragon Seed Packet");
        add(MOONFLOWER_SEED_PACKET.get(), "Moonflower Seed Packet");

        // DLC
        add(AMPLIFLOWER_SEED_PACKET.get(), "Ampliflower Seed Packet");

        add(SOLAR_PEA_SEED_PACKET.get(), "Solar Pea Seed Packet");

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
        add(FWBlocks.AGED_BRICKS.get(), "Aged Bricks");
        add(FWBlocks.AGED_BRICK_STAIRS.get(), "Aged Brick Stairs");
        add(FWBlocks.AGED_BRICK_SLAB.get(), "Aged Brick Slab");
        add(FWBlocks.MITO_FLORA.get(), "Mito Flora");
    }
    void blockInteraction() {
//        add(InteractionIds.occupiedPot, "Pot is occupied");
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
    private void buffStatuses() {
        buff(FWBuffStatuses.CHILLED, "Chilled");
        buff(FWBuffStatuses.FROZEN, "Frozen");
        buff(FWBuffStatuses.HYPNOTIZED, "Hypnotized");
//        buff(FWBuffStatuses.AILMENT, "Ailment");
//        buff(FWBuffStatuses.FLORAL_CHEER, "Floral Cheer");
//        buff(FWBuffStatuses.CURENDULAS_BLESSINGS, "Curendula's Blessings");
//        buff(FWBuffStatuses.Z_SIGNAL, "Z-Signal");
        buff(FWBuffStatuses.BUTTERED, "Buttered");
    }
    private void plantEntities() {
        add(FWEntityTypes.Projectiles.PEA.get(), "Pea");
        add(FWEntityTypes.Projectiles.FROZEN_PEA.get(), "Frozen Pea");
        add(FWEntityTypes.Projectiles.FLAMED_PEA.get(), "Flamed Pea");
        add(FWEntityTypes.Projectiles.SPORE.get(), "Spore");
//        add(FWEntityTypes.Projectiles.FUME.get(), "Fume");
        add(FWEntityTypes.Projectiles.ELECTRIC_PEA_PROJECTILE.get(), "Electric Pea");
        add(FWEntityTypes.Projectiles.NEEDLE.get(), "Needle");
        add(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), "Smithing Pea");
        add(FWEntityTypes.Projectiles.CABBAGE_PROJECTILE.get(), "Cabbage");
        add(FWEntityTypes.Projectiles.KERNEL_PROJECTILE.get(), "Kernel");
        add(FWEntityTypes.Projectiles.MELON_PROJECTILE.get(), "Melon");
        add(FWEntityTypes.Projectiles.BOMBKIN.get(), "Bombkin");
        add(FWEntityTypes.Projectiles.BOMBKIN_SEED.get(), "Bombkin Seed");
        add(FWEntityTypes.Projectiles.SUN_BOMB.get(), "Sun Bomb");
        add(FWEntityTypes.Projectiles.ICY_SUN_BOMB.get(), "Icy Sun Bomb");
        add(FWEntityTypes.Projectiles.ZAPPY_SUN_BOMB.get(), "Zappy Sun Bomb");
        add(FWEntityTypes.Misc.SUN_ORB.get(), "Sun");
        add(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), "Healing Sun");
        add(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), "Plant Sun");
        add(FWEntityTypes.Misc.WATER_DROPLET.get(), "Water Droplet");
        add(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), "Electric Chain");

        add(SPROUT.get(), "Sprout");
        add(PEA_SPROUT.get(), "Pea Sprout");
        add(SUN_SPROUT.get(), "Sun Sprout");
        add(LATENT_SPROUT.get(), "Latent Sprout");
        add(SHROOM_SPROUT.get(), "Shroom Sprout");

        add(PEASHOOTER.get(), "Peashooter");
        add(SUNFLOWER.get(), "Sunflower");
        add(CHERRY_BOMB.get(), "Cherry Bomb");
        add(WALL_NUT.get(), "Wall-nut");
        add(POTATO_MINE.get(), "Potato Mine");
        add(SNOW_PEA.get(), "Snow Pea");
        add(CHOMPER.get(), "Chomper");
        add(REPEATER.get(), "Repeater");

        add(PUFF_SHROOM.get(), "Puff Shroom");
        add(SUN_SHROOM.get(), "Sun Shroom");
        add(FUME_SHROOM.get(), "Fume Shroom");
//        add(GRAVE_BUTSTER.get(), "Grave Buster");
//        add(HYPNO_SHROOM.get(), "Hypno Shroom");
        add(SCAREDY_SHROOM.get(), "Scaredy Shroom");
        add(ICE_SHROOM.get(), "Ice Shroom");
        add(DOOM_SHROOM.get(), "Doom Shroom");

        add(LILY_PAD.get(), "Lily Pad");
//        add(SQUASH.get(), "Squash");
        add(THREEPEATER.get(), "Threepeater");
        add("entity.floral_warfare.threepeater_left", "Left Head");
        add("entity.floral_warfare.threepeater_right", "Right Head");
//        add(TANGLE_KELP.get(), "Tangle Kelp");
//        add(JALAPENO.get(), "Jalapeno");
//        add(TORCHWOOD.get(), "Torchwood");
        add(TALL_NUT.get(), "Tall-nut");
//        add(SPIKEWEED.get(), "Spikeweed");

//        add(SEA_SHROOM.get(), "Sea Shroom");
        add(PLANTERN.get(), "Plantern");
        add(CACTUS.get(), "Cactus");
//        add(BLOVER.get(), "Blover");
        add(SPLIT_PEA.get(), "Split Pea");
        add("entity.floral_warfare.split_pea_head", "Back Head");
//        add(STARFRUIT.get(), "Starfruit");
        add(PUMPKIN.get(), "Pumpkin");
//        add(MAGNET_SHROOM.get(), "Magnet Shroom");

        add(CABBAGE_PULT.get(), "Cabbage-pult");
//        add(FLOWER_POT.get(), "Flower Pot");
        add(KERNEL_PULT.get(), "Kernel-pult");
//        add(FWEntityType.Plants.COFFEE_BEAN.get(), "Coffee Bean");
//        add(FWEntityType.Plants.GARLIC.get(), "Garlic");
//        add(FWEntityType.Plants.UMBRELLA.get(), "Umbrella");
        add(MARIGOLD.get(), "Marigold");
        add(MELON_PULT.get(), "Melon-pult");

        add(GATLING_PEA.get(), "Gatling Pea");
        add(TWIN_SUNFLOWER.get(), "Twin Sunflower");
        add(GLOOM_SHROOM.get(), "Gloom Shroom");
        add(CATTAIL.get(), "Cattail");
        add(WINTER_MELON.get(), "Winter Melon");
//        add(FWEntityType.GOLD_MAGNET.get(), "Gold Magnet");
//        add(FWEntityType.SPIKEROCK.get(), "Spikerock");
//        add(FWEntityType.COB_CANNON.get(), "Cob Cannon");

        add(EXPLODE_O_NUT.get(), "Explode-O-Nut");

        add(FIRE_PEA.get(), "Fire Pea");
        add(ELECTRO_PEA.get(), "Electro Pea");
        add(GHOST_PEPPER.get(), "Ghost Pepper");
        add(SNAPDRAGON.get(), "Snapdragon");
        add(SHADOW_PEA.get(), "Shadow Pea");
        add(LIGHTNING_REED.get(), "Lightning Reed");
        add(COLD_SNAPDRAGON.get(), "Cold Snapdragon");
        add(MOONFLOWER.get(), "Moonflower");

        add(SCATTER_TAIL.get(), "Scatter-Tail");
        add(CURENDULA.get(), "Curendula");

        add(FROST_PEA.get(), "Frost Pea");

        // DLC
        add(AMPLIFLOWER.get(), "Ampliflower");

        add(SOLAR_PEA.get(), "Solar Pea");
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
    public void addDamage(ResourceKey<DamageType> type, String type1, String type2, String type3) {
        addDamage(type.location().toLanguageKey(), type1, type2, type3);
    }
    public void addDamage(String sub, String type1, String type2, String type3) {
        if (!type1.isEmpty())
            add("death.attack." + sub, type1);
        if (!type2.isEmpty())
            add("death.attack." + sub + ".player", type2);
        if (!type3.isEmpty())
            add("death.attack." + sub + ".player.item", type3);
    }
    public void attribute(Supplier<Attribute> attribute, String name) { add(attribute.get().getDescriptionId(), name); }
    public void addFamily(Supplier<PlantFamily> familySupplier, String name) { add(familySupplier.get().getDescriptionId(), name); }
    public void buff(Supplier<? extends BuffStatus> key, String name) { add(key.get().getDescriptionId(), name); }
    public void config(String path, String name) { add("config." + FWID + "." + path, name); }
}
