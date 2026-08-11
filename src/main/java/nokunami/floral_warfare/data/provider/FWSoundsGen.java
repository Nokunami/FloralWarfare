package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWSoundsGen extends SoundDefinitionsProvider {

    public FWSoundsGen(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    public void registerSounds() {
        String entitySub = "subtitle.entity." + FWID;
        String eventSub = "subtitle.event." + FWID;
        String itemSub = "subtitle.item." + FWID;

        add(FWSounds.FERTILIZE, definition().subtitle(getSub(FWSounds.FERTILIZE)).with(plant("fertilize")));
        add(FWSounds.GROWTH, definition().subtitle(getSub(FWSounds.GROWTH)).with(plant("growth")));
        add(FWSounds.SPEED_UP_AGE, definition().subtitle(getSub(FWSounds.SPEED_UP_AGE)).with(generic("sun_collect")));

        add(FWSounds.PLANTING, definition().subtitle(getSub(FWSounds.PLANTING)).with(plant("plant1"), plant("plant2")));
        add(FWSounds.SHOVELING, definition().subtitle(getSub(FWSounds.SHOVELING)).with(plant("plant2")));
        add(FWSounds.BUZZER, definition().subtitle(getSub(FWSounds.BUZZER)).with(item("seed_packet/buzzer")));
        add(FWSounds.GENERIC_SPLAT, definition().subtitle(getSub(FWSounds.GENERIC_SPLAT))
                .with(plant("splat1"), plant("splat2"), plant("splat3")));
        add(FWSounds.PEA_SPLAT, definition().subtitle(getSub(FWSounds.PEA_SPLAT))
                .with(plant("pea/pea_splat1"), plant("pea/pea_splat2"), plant("pea/pea_splat3")));
        add(FWSounds.PEA_SPLAT_FREEZE, definition().subtitle(getSub(FWSounds.PEA_SPLAT_FREEZE))
                .with(plant("pea/pea_splat_freeze1"), plant("pea/pea_splat_freeze2"), plant("pea/pea_splat_freeze3")));
        add(FWSounds.COLLECT_SUN_OLD, definition().subtitle(getSub(FWSounds.COLLECT_SUN_OLD)).with(plant("collect_sun")));
        add(FWSounds.COLLECT_SUN, definition().subtitle(getSub(FWSounds.COLLECT_SUN)).with(generic("sun_collect")));
        add(FWSounds.THROW, definition().subtitle(getSub(FWSounds.THROW)).with(plant("throw1"), plant("throw2")));
        add(FWSounds.PRODUCE_SUN, definition().subtitle(getSub(FWSounds.PRODUCE_SUN))/*.with(plant("throw1")*/.with(plant("produce_sun")));
        add(FWSounds.LIMBS_POP, definition().subtitle(getSub(FWSounds.LIMBS_POP)).with(zombie("limb_pop")));

        add(FWSounds.RAID_SIREN, definition().subtitle(getSub(FWSounds.RAID_SIREN)).with(event("garden_raid/siren")));
        add(FWSounds.ZOMBIE_GROAN, definition().subtitle(getSub(FWSounds.ZOMBIE_GROAN)).with(
                zombie("zombie_groan1"), zombie("zombie_groan2"), zombie("zombie_groan3"), zombie("zombie_groan4"), zombie("zombie_groan5"), zombie("zombie_groan6")));
        add(FWSounds.ZOMBIE_BRAINS, definition().subtitle(getSub(FWSounds.ZOMBIE_BRAINS)).with(
                zombie("zombie_brains1"), zombie("zombie_brains2"), zombie("zombie_brains3")));
        add(FWSounds.ZOMBIE_GULP, definition().subtitle(getSub(FWSounds.ZOMBIE_GULP)).with(zombie("zombie_gulp")));

        add(FWSounds.PLASTIC_HIT, definition().subtitle(itemSub + ".plastic_hit").with(item("zombie_item/plastic_hit1"), item("zombie_item/plastic_hit2")));
        add(FWSounds.METAL_HIT, definition().subtitle(itemSub + ".metal_hit").with(item("zombie_item/metal_hit1"), item("zombie_item/metal_hit2")));
        add(FWSounds.DIRT_RISE, definition().subtitle(entitySub + ".dirt_rise").with(plant("dirt_rise")));
        add(FWSounds.SPUDOW, definition().subtitle(entitySub + ".spudow").with(plant("spudow")));
        add(FWSounds.SHOOT_SNOW_PEA, definition().subtitle(entitySub + ".snow_pea").with(plant("pea/snow_pea")));
        add(FWSounds.FROZEN, definition().subtitle(entitySub + ".frozen").with(plant("frozen")));
        add(FWSounds.EXPLOSION_FUSE, definition().subtitle(entitySub + ".explosion_fuse").with(plant("explosion_fuse")));
        add(FWSounds.CHERRY_BOMB_EXPLOSION, definition().subtitle(entitySub + ".cherry_bomb_explosion").with(plant("cherry_bomb_explosion")));
        add(FWSounds.CHOMPER_CHOMP, definition().subtitle(entitySub + ".chomper_chomp").with(plant("chomper_chomp")));

        add(FWSounds.PUFF_SHOOT, definition().subtitle(entitySub + ".puff_shoot").with(plant("puff")));
        add(FWSounds.FUME_SHOOT, definition().subtitle(entitySub + ".fume_shoot").with(plant("fume")));
        add(FWSounds.GRAVESTONE_RUMBLE, definition().subtitle(entitySub + ".gravestone_rumble").with(plant("gravestone_rumble")));
        add(FWSounds.GRAVE_MUNCH, definition().subtitle(entitySub + ".grave_munch").with(plant("grave_munch")));
        add(FWSounds.HYPNOTIZED, definition().subtitle(entitySub + ".hypnotized").with(plant("hypnotized")));
        add(FWSounds.DOOM, definition().subtitle(entitySub + ".doom").with(plant("doom")));

        add(FWSounds.PLANTING_AQUATIC, definition().subtitle(entitySub + ".planting_aquatic").with(plant("planting_aquatic")));
        add(FWSounds.PLANTING_AQUATIC_ALT, definition().subtitle(entitySub + ".planting_aquatic_alt").with(plant("planting_aquatic")));
        add(FWSounds.EXPLOSION, definition().subtitle(entitySub + ".explosion").with(plant("explosion")));
        add(FWSounds.SHOOT_FIRE_PEA, definition().subtitle(entitySub + ".fire_pea").with(plant("pea/fire_pea")));
        add(FWSounds.FIRE_PEA_IGNITE, definition().subtitle(entitySub + ".fire_pea_ignite")
                .with(plant("pea/fire_pea_ignite1"), plant("pea/fire_pea_ignite2")));

        add(FWSounds.PLANTERN, definition().subtitle(entitySub + ".plantern").with(plant("plantern")));
        add(FWSounds.MAGNETIZE, definition().subtitle(entitySub + ".magnetize").with(plant("magnetize")));

        add(FWSounds.KERNEL_IMPACT, definition().subtitle(entitySub + ".kernel_impact")
                .with(plant("pult/kernel_impact1"), plant("pult/kernel_impact2")));
        add(FWSounds.BUTTER_IMPACT, definition().subtitle(entitySub + ".butter_impact").with(plant("pult/butter_impact")));
        add(FWSounds.LANCER_IMPACT, definition().subtitle(entitySub + ".lancer_splat").with(plant("pult/lancer_splat")));
        add(FWSounds.MELON_IMPACT_OLD, definition().subtitle(getSub(FWSounds.MELON_IMPACT_OLD))
                .with(plant("pult/melon_impact_old1"), plant("pult/melon_impact_old2")));
        add(FWSounds.MELON_IMPACT, definition().subtitle(getSub(FWSounds.MELON_IMPACT))
                .with(plant("pult/melon_impact1"), plant("pult/melon_impact2")));
        add(FWSounds.MELON_IMPACT_FREEZE, definition().subtitle(getSub(FWSounds.MELON_IMPACT_FREEZE))
                .with(plant("pult/melon_impact_freeze1"), plant("pult/melon_impact_freeze2")));

        add(FWSounds.GATLING_PEA_SHOT, definition().subtitle(entitySub + ".gatling_pea_shot").with(plant("pea/gatling_pea_shot")));
        add(FWSounds.WATERING_CAN_USE, definition().subtitle(getSub(FWSounds.WATERING_CAN_USE))
                .with(sound(fwId("minecraft", "liquid/swim1")),
                        sound(fwId("minecraft", "liquid/swim2")),
                        sound(fwId("minecraft", "liquid/swim3")),
                        sound(fwId("minecraft", "liquid/swim4")),
                        sound(fwId("minecraft", "liquid/swim5"))
                ));
        add(FWSounds.WATER_DROPLET_SPLASH, definition().subtitle(getSub(FWSounds.WATER_DROPLET_SPLASH))
                .with(modSound("water_droplet/water_droplet_splash1"),
                        modSound("water_droplet/water_droplet_splash2"),
                        modSound("water_droplet/water_droplet_splash3")
                ));
    }


    public static String getSub(Supplier<SoundEvent> soundEvent) { return getSub(soundEvent.get()); }
    public static String getSub(SoundEvent soundEvent) { return "subtitles." + FWID + "." + soundEvent.getLocation().getPath(); }
    public static SoundDefinition.Sound generic(String name) { return modSound("generic/" + name); }
    public static SoundDefinition.Sound plant(String name) { return modSound("entity/plants/" + name); }
    public static SoundDefinition.Sound zombie(String name) { return modSound("entity/zombies/" + name); }
    public static SoundDefinition.Sound event(String name) { return modSound("event/" + name); }
    public static SoundDefinition.Sound item(String name) { return modSound("item/" + name); }

    public static SoundDefinition.Sound modSound(String name) { return sound(FloralWarfare.fwId(name)); }
}
