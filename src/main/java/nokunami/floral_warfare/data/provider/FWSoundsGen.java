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
        add(FWSounds.FERTILIZE, plant("fertilize"));
        add(FWSounds.GROWTH, plant("growth"));
        add(FWSounds.SPEED_UP_AGE, generic("sun_collect"));

        add(FWSounds.PLANTING, plant("plant1"), plant("plant2"));
        add(FWSounds.SHOVELING, plant("plant2"));
        add(FWSounds.BUZZER, item("seed_packet/buzzer"));
        add(FWSounds.GENERIC_SPLAT, plant("splat1"), plant("splat2"), plant("splat3"));
        add(FWSounds.PEA_SPLAT, plant("pea/pea_splat1"), plant("pea/pea_splat2"), plant("pea/pea_splat3"));
        add(FWSounds.PEA_SPLAT_FREEZE, plant("pea/pea_splat_freeze1"), plant("pea/pea_splat_freeze2"), plant("pea/pea_splat_freeze3"));
        add(FWSounds.COLLECT_SUN_OLD, plant("collect_sun"));
        add(FWSounds.COLLECT_SUN, generic("sun_collect"));
        add(FWSounds.THROW, plant("throw1"), plant("throw2"));
        add(FWSounds.PRODUCE_SUN, plant("produce_sun"));
        add(FWSounds.LIMBS_POP, zombie("limb_pop"));

        add(FWSounds.RAID_SIREN, event("garden_raid/siren"));
        add(FWSounds.ZOMBIE_GROAN, zombie("zombie_groan1"), zombie("zombie_groan2"), zombie("zombie_groan3"), zombie("zombie_groan4"), zombie("zombie_groan5"), zombie("zombie_groan6"));
        add(FWSounds.ZOMBIE_BRAINS, zombie("zombie_brains1"), zombie("zombie_brains2"), zombie("zombie_brains3"));
        add(FWSounds.ZOMBIE_GULP, zombie("zombie_gulp"));

        add(FWSounds.PLASTIC_HIT, item("zombie_item/plastic_hit1"), item("zombie_item/plastic_hit2"));
        add(FWSounds.METAL_HIT, item("zombie_item/metal_hit1"), item("zombie_item/metal_hit2"));
        add(FWSounds.DIRT_RISE, plant("dirt_rise"));
        add(FWSounds.SPUDOW, plant("spudow"));
        add(FWSounds.SNOW_PEA_SHOOT, plant("pea/snow_pea"));
        add(FWSounds.FROZEN, plant("frozen"));
        add(FWSounds.EXPLOSION_FUSE, plant("explosion_fuse"));
        add(FWSounds.CHERRY_BOMB_EXPLOSION, plant("cherry_bomb_explosion"));
        add(FWSounds.CHOMPER_CHOMP, plant("chomper_chomp"));

        add(FWSounds.PUFF_SHOOT, plant("puff"));
        add(FWSounds.FUME_SHOOT, plant("fume"));
        add(FWSounds.GRAVESTONE_RUMBLE, plant("gravestone_rumble"));
        add(FWSounds.GRAVE_MUNCH, plant("grave_munch"));
        add(FWSounds.HYPNOTIZED, plant("hypnotized"));
        add(FWSounds.DOOM, plant("doom"));

        add(FWSounds.PLANTING_AQUATIC, plant("planting_aquatic"));
        add(FWSounds.PLANTING_AQUATIC_ALT, plant("planting_aquatic"));
        add(FWSounds.EXPLOSION, plant("explosion"));
        add(FWSounds.FIRE_PEA_SHOOT, plant("pea/fire_pea"));
        add(FWSounds.FIRE_PEA_IGNITE, plant("pea/fire_pea_ignite1"), plant("pea/fire_pea_ignite2"));

        add(FWSounds.PLANTERN, plant("plantern"));
        add(FWSounds.MAGNETIZE, plant("magnetize"));

        add(FWSounds.KERNEL_IMPACT, plant("pult/kernel_impact1"), plant("pult/kernel_impact2"));
        add(FWSounds.BUTTER_IMPACT, plant("pult/butter_impact"));
        add(FWSounds.LANCER_IMPACT, plant("pult/lancer_splat"));
        add(FWSounds.MELON_IMPACT_OLD, plant("pult/melon_impact_old1"), plant("pult/melon_impact_old2"));
        add(FWSounds.MELON_IMPACT, plant("pult/melon_impact1"), plant("pult/melon_impact2"));
        add(FWSounds.MELON_IMPACT_FREEZE, plant("pult/melon_impact_freeze1"), plant("pult/melon_impact_freeze2"));

        add(FWSounds.GATLING_PEA_SHOT, plant("pea/gatling_pea_shot"));
        add(FWSounds.WATERING_CAN_USE, sound(fwId("minecraft", "liquid/swim1")),
                sound(fwId("minecraft", "liquid/swim2")),
                sound(fwId("minecraft", "liquid/swim3")),
                sound(fwId("minecraft", "liquid/swim4")),
                sound(fwId("minecraft", "liquid/swim5"))
        );
        add(FWSounds.WATER_DROPLET_SPLASH, modSound("water_droplet/water_droplet_splash1"),
                modSound("water_droplet/water_droplet_splash2"),
                modSound("water_droplet/water_droplet_splash3"));
        add(FWSounds.ZAP, generic("zap1"), generic("zap2"));
    }

    protected void add(Supplier<SoundEvent> soundEvent, SoundDefinition.Sound... soundLoc) {
        if (soundLoc != null) add(soundEvent, definition().subtitle(getSub(soundEvent)).with(soundLoc));
        else add(soundEvent, definition().subtitle(getSub(soundEvent)));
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
