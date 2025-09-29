package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.jade.JadeIdentifier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWLangGen extends LanguageProvider {
    public FWLangGen(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add("desc.floral_warfare.seed_packet_sun_cost", "Sun Cost: %s");
        add("itemGroup.floral_warfare", "Floral Warfare");

        add("item.floral_warfare.insufficient_sun", "Not enough sun");
        add("item.floral_warfare.invalid_planting", "Can't plant here");
        add("item.floral_warfare.upgrade_plant_failed", "Plant on %s");
        add("item.floral_warfare.gardening_shovel_desc_1", "Lets you dig up a plant to make room for another plant.");
        add("item.floral_warfare.gardening_shovel_desc_2", "Does not work on busy or tamed plants.");
        add("item.floral_warafre.zombie_armo_desc", "When zombies wear this, they think it protects them... probably won't work on you though.");

        jade();
        sound();
        tagNames();
        itemNames();
        mobEffects();
        plantEntities();
        personalityNames();
    }

    private void jade() {
        add("config.jade.plugin_" + JadeIdentifier.FW_PLANT_MORAL.toLanguageKey(), "Plant Info");
        add("config.jade.plugin_" + JadeIdentifier.FW_PLANT_FAMILY.toLanguageKey(), "Plant Family");
        add("config.jade.plugin_" + JadeIdentifier.FW_SUN_INFO.toLanguageKey(), "Sun Info");
        add("jade.floral_warfare.plant_morale", "Plant Morale: %s");
        add("jade.floral_warfare.temp_morale", "+%s");
        add("jade.floral_warfare.solar_bank", "Solar Bank: %s");
        add("jade.floral_warfare.sun_delay", "Next Sun: %s");
        add("jade.floral_warfare.sun_delay_can_produce_sun", "Next Sun: %s (Paused)");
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

    private void tagNames() {
        add("tag.entity_type." + FWID + ".fila_mint_plants", "Fila-mint");
        add("tag.entity_type." + FWID + ".reinforce_mint_plants", "Reinforce-mint");
        add("tag.entity_type." + FWID + ".bombard_mint_plants", "Bombard-mint");
        add("tag.entity_type." + FWID + ".arma_mint_plants", "Arma-mint");
        add("tag.entity_type." + FWID + ".contain_mint_plants", "Contain-mint");
        add("tag.entity_type." + FWID + ".spear_mint_plants", "Spear-mint");
        add("tag.entity_type." + FWID + ".pepper_mint_plants", "Pepper-mint");
        add("tag.entity_type." + FWID + ".enchant_mint_plants", "Enchant-mint");
        add("tag.entity_type." + FWID + ".winter_mint_plants", "Winter-mint");
        add("tag.entity_type." + FWID + ".appease_mint_plants", "Appease-mint");
        add("tag.entity_type." + FWID + ".ail_mint_plants", "Ail-mint");
        add("tag.entity_type." + FWID + ".enforce_mint_plants", "Enforce-mint");
        add("tag.entity_type." + FWID + ".conceal_mint_plants", "Conceal-mint");
        add("tag.entity_type." + FWID + ".enlighten_mint_plants", "Enlighten-mint");
    }
    private void itemNames() {
        add(FWItems.PEA_SEED.get(), "Pea Seed");
        add(FWItems.SPORE.get(), "Spore");
        add(FWItems.FROSTED_PEA_SEED.get(), "Frosted Pea Seed");
        add(FWItems.BLAZING_PEA_SEED.get(), "Blazing Pea Seed");
        add(FWItems.CHARRED_PEA_SEED.get(), "Charred Pea Seed");
        add(FWItems.SUN.get(), "Sun");
        add(FWItems.RADIANT_SUN.get(), "Radiant Sun");
        add(FWItems.GARDENING_SHOVEL.get(), "Gardening Shovel");

        add(FWItems.ZombieItems.SAFETY_CONE.get(), "Safety Cone");
        add(FWItems.ZombieItems.STAINED_BUCKET.get(), "Stained Bucket");

        add(FWItems.SEED_PACKET.get(), "Empty Seed Packet");
        add(FWItems.PEASHOOTER_SEED_PACKET.get(), "Peashooter Seed Packet");
        add(FWItems.SUNFLOWER_SEED_PACKET.get(), "Sunflower Seed Packet");
        add(FWItems.CHERRY_BOMB_SEED_PACKET.get(), "Cherry Bomb Seed Packet");
        add(FWItems.WALL_NUT_SEED_PACKET.get(), "Wall-nut Seed Packet");
        add(FWItems.POTATO_MINE_SEED_PACKET.get(), "Potato Mine Seed Packet");
        add(FWItems.SNOWPEA_SEED_PACKET.get(), "Snowpea Seed Packet");
        add(FWItems.CHOMPER_SEED_PACKET.get(), "Chomper Seed Packet");
        add(FWItems.REPEATER_SEED_PACKET.get(), "Repeater Seed Packet");

        add(FWItems.PUFF_SHROOM_SEED_PACKET.get(), "Puff Shroom Seed Packet");
        add(FWItems.SUN_SHROOM_SEED_PACKET.get(), "Sun Shroom Seed Packet");
        add(FWItems.FUME_SHROOM_SEED_PACKET.get(), "Fume Shroom Seed Packet");
        add(FWItems.GRAVE_BUSTER_SEED_PACKET.get(), "Grave Buster Seed Packet");
        add(FWItems.HYPNO_SHROOM_SEED_PACKET.get(), "Hypno Shroom Seed Packet");
        add(FWItems.SCAREDY_SHROOM_SEED_PACKET.get(), "Scaredy Shroom Seed Packet");
        add(FWItems.ICE_SHROOM_SEED_PACKET.get(), "Ice Shroom Seed Packet");
        add(FWItems.DOOM_SHROOM_SEED_PACKET.get(), "Doom Shroom Seed Packet");

        add(FWItems.LILY_PAD_SEED_PACKET.get(), "Lily Pad Seed Packet");
        add(FWItems.SQUASH_SEED_PACKET.get(), "Squash Seed Packet");
        add(FWItems.THREEPEATER_SEED_PACKET.get(), "Threepeater Seed Packet");
        add(FWItems.TANGLE_KELP_SEED_PACKET.get(), "Tangle Kelp Seed Packet");
        add(FWItems.JALAPENO_SEED_PACKET.get(), "Jalapeno Seed Packet");
        add(FWItems.SPIKEWEED_SEED_PACKET.get(), "Spikeweed Seed Packet");
        add(FWItems.TORCHWOOD_SEED_PACKET.get(), "Torchwood Seed Packet");
        add(FWItems.TALL_NUT_SEED_PACKET.get(), "Tall-nut Seed Packet");

        add(FWItems.SEA_SHROOM_SEED_PACKET.get(), "Sea Shroom Packet");
        add(FWItems.PLANTERN_SEED_PACKET.get(), "Planter Seed Packet");
        add(FWItems.CACTUS_SEED_PACKET.get(), "Cactus Seed Packet");
        add(FWItems.BLOVER_SEED_PACKET.get(), "Blover Seed Packet");
        add(FWItems.SPLIT_PEA_SEED_PACKET.get(), "Split Pea Seed Packet");
        add(FWItems.STARFRUIT_SEED_PACKET.get(), "Starfruit Seed Packet");
        add(FWItems.PUMPKIN_SEED_PACKET.get(), "Pumpkin Seed Packet");
        add(FWItems.MAGNET_SHROOM_SEED_PACKET.get(), "Magnet Shroom Seed Packet");

        add(FWItems.CABBAGE_PULT_SEED_PACKET.get(), "Cabbage Pult Seed Packet");
        add(FWItems.FLOWER_POT_SEED_PACKET.get(), "Flower Pot Seed Packet");
        add(FWItems.KERNEL_PULT_SEED_PACKET.get(), "Kernel Pult Seed Packet");
//        add(FWItems.COFFEE_BEAN_SEED_PACKET.get(), "Coffee Bean Seed Packet");
//        add(FWItems.GARLIC_SEED_PACKET.get(), "Garlic Seed Packet");
//        add(FWItems.UMBRELLA_SEED_PACKET.get(), "Umbrella Seed Packet");
//        add(FWItems.MARIGOLD_SEED_PACKET.get(), "Marigold Seed Packet");
        add(FWItems.MELON_PULT_SEED_PACKET.get(), "Melon Pult Seed Packet");

        add(FWItems.GATLING_PEA_SEED_PACKET.get(), "Gatling Pea Seed Packet");
//        add(FWItems.TWIN_SUNFLOWER_SEED_PACKET.get(), "Twin Sunflower Seed Packet");
//        add(FWItems.GLOOM_SHROOM_SEED_PACKET.get(), "Gloom Shroom Seed Packet");
        add(FWItems.CATTAIL_SEED_PACKET.get(), "Cattail Seed Packet");
//        add(FWItems.WINTER_MELON_SEED_PACKET.get(), "Winter Melon Seed Packet");
//        add(FWItems.GOLD_MAGNET_SEED_PACKET.get(), "Gold Magnet Seed Packet");
//        add(FWItems.SPIKEROCK_SEED_PACKET.get(), "Spikerock Seed Packet");
//        add(FWItems.COB_CANNON_SEED_PACKET.get(), "Cob Cannon Seed Packet");

        add(FWItems.EXPLODE_O_NUT_SEED_PACKET.get(), "Explode-O-Nut Seed Packet");

        add(FWItems.FIRE_PEA_SEED_PACKET.get(), "Firepea Seed Packet");
        add(FWItems.ELECTRO_PEA_SEED_PACKET.get(), "Electro Pea Seed Packet");
    }
    private void mobEffects() {
        addEffect(FWEffects.CHILLED_EFFECT, "Chilled");
        addEffect(FWEffects.FREEZE_EFFECT, "Frozen");
    }
    private void plantEntities() {
        add(FWEntityTypes.PEA.get(), "Pea");
        add(FWEntityTypes.SPORE.get(), "Spore");
        add(FWEntityTypes.FUME.get(), "Fume");
        add(FWEntityTypes.SUN.get(), "Sun");

        add(FWEntityTypes.PEASHOOTER.get(), "Peashooter");
        add(FWEntityTypes.SUNFLOWER.get(), "Sunflower");
        add(FWEntityTypes.CHERRY_BOMB.get(), "Cherry Bomb");
        add(FWEntityTypes.WALL_NUT.get(), "Wall-nut");
        add(FWEntityTypes.POTATO_MINE.get(), "Potato Mine");
        add(FWEntityTypes.SNOWPEA.get(), "Snowpea");
        add(FWEntityTypes.CHOMPER.get(), "Chomper");
        add(FWEntityTypes.REPEATER.get(), "Repeater");

        add(FWEntityTypes.PUFF_SHROOM.get(), "Puff Shroom");
        add(FWEntityTypes.SUN_SHROOM.get(), "Sun Shroom");
        add(FWEntityTypes.FUME_SHROOM.get(), "Fume Shroom");
        add(FWEntityTypes.GRAVE_BUTSTER.get(), "Grave Buster");
        add(FWEntityTypes.HYPNO_SHROOM.get(), "Hypno Shroom");
        add(FWEntityTypes.SCAREDY_SHROOM.get(), "Scaredy Shroom");
        add(FWEntityTypes.ICE_SHROOM.get(), "Ice Shroom");
        add(FWEntityTypes.DOOM_SHROOM.get(), "Doom Shroom");

        add(FWEntityTypes.LILY_PAD.get(), "Lily Pad");
        add(FWEntityTypes.SQUASH.get(), "Squash");
        add(FWEntityTypes.THREEPEATER.get(), "Threepeater");
        add(FWEntityTypes.TANGLE_KELP.get(), "Tangle Kelp");
        add(FWEntityTypes.JALAPENO.get(), "Jalapeno");
        add(FWEntityTypes.SPIKEWEED.get(), "Spikeweed");
        add(FWEntityTypes.TORCHWOOD.get(), "Torchwood");
        add(FWEntityTypes.TALL_NUT.get(), "Tall-nut");

        add(FWEntityTypes.SEA_SHROOM.get(), "Sea Shroom Packet");
        add(FWEntityTypes.PLANTERN.get(), "Planter");
        add(FWEntityTypes.CACTUS.get(), "Cactus");
        add(FWEntityTypes.BLOVER.get(), "Blover");
        add(FWEntityTypes.SPLIT_PEA.get(), "Split Pea");
        add(FWEntityTypes.STARFRUIT.get(), "Starfruit");
        add(FWEntityTypes.PUMPKIN.get(), "Pumpkin");
        add(FWEntityTypes.MAGNET_SHROOM.get(), "Magnet Shroom");

        add(FWEntityTypes.CABBAGE_PULT.get(), "Cabbage Pult");
        add(FWEntityTypes.FLOWER_POT.get(), "Flower Pot");
        add(FWEntityTypes.KERNEL_PULT.get(), "Kernel Pult");
//        add(FWEntityType.COFFEE_BEAN.get(), "Coffee Bean");
//        add(FWEntityType.GARLIC.get(), "Garlic");
//        add(FWEntityType.UMBRELLA.get(), "Umbrella");
//        add(FWEntityType.MARIGOLD.get(), "Marigold");
        add(FWEntityTypes.MELON_PULT.get(), "Melon Pult");

        add(FWEntityTypes.GATLING_PEA.get(), "Gatling Pea");
//        add(FWEntityType.TWIN_SUNFLOWER.get(), "Twin Sunflower");
//        add(FWEntityType.GLOOM_SHROOM.get(), "Gloom Shroom");
        add(FWEntityTypes.CATTAIL.get(), "Cattail");
//        add(FWEntityType.WINTER_MELON.get(), "Winter Melon");
//        add(FWEntityType.GOLD_MAGNET.get(), "Gold Magnet");
//        add(FWEntityType.SPIKEROCK.get(), "Spikerock");
//        add(FWEntityType.COB_CANNON.get(), "Cob Cannon");

        add(FWEntityTypes.EXPLODE_O_NUT.get(), "Explode-O-Nut");

        add(FWEntityTypes.FIRE_PEA.get(), "Fire Pea");
        add(FWEntityTypes.ELECTRO_PEA.get(), "Electro Pea");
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
    }

    public void addSoundSubtitles(String sub, String name) {
        add("subtitle.entity." + FWID + "." + sub, name);
    }
}
