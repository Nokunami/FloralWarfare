package nokunami.floral_warfare.common.registries;

import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, FWID);

    public static final RegistryObject<SoundEvent> FERTILIZE = item("fertilize");
    public static final RegistryObject<SoundEvent> GROWTH = entity("growth");
    public static final RegistryObject<SoundEvent> SPEED_UP_AGE = entity("speed_up_age");

    public static final RegistryObject<SoundEvent> PLANTING = entity("planting");
    public static final RegistryObject<SoundEvent> SHOVELING = entity("planting_alt");
    public static final RegistryObject<SoundEvent> BUZZER = item("buzzer");
    public static final RegistryObject<SoundEvent> GENERIC_SPLAT = entity("generic_splat");
    public static final RegistryObject<SoundEvent> PEA_SPLAT = entity("pea_splat");
    public static final RegistryObject<SoundEvent> PEA_SPLAT_FREEZE = entity("pea_splat_freeze");
    public static final RegistryObject<SoundEvent> COLLECT_SUN_OLD = entity("collect_sun_old");
    public static final RegistryObject<SoundEvent> COLLECT_SUN = entity("collect_sun");
    public static final RegistryObject<SoundEvent> THROW = entity("throw");
    public static final RegistryObject<SoundEvent> PRODUCE_SUN = entity("produce_sun");
    public static final RegistryObject<SoundEvent> LIMBS_POP = entity("limb_pop");

    public static final RegistryObject<SoundEvent> RAID_SIREN = entity("raid_siren");
    public static final RegistryObject<SoundEvent> ZOMBIE_GROAN = entity("zombie_groan");
    public static final RegistryObject<SoundEvent> ZOMBIE_BRAINS = entity("zombie_brains");
    public static final RegistryObject<SoundEvent> ZOMBIE_GULP = entity("zombie_gulp");

    public static final RegistryObject<SoundEvent> PLASTIC_HIT = item("plastic_hit");
    public static final RegistryObject<SoundEvent> METAL_HIT = item("metal_hit");
    public static final RegistryObject<SoundEvent> DIRT_RISE = entity("dirt_rise");
    public static final RegistryObject<SoundEvent> SPUDOW = entity("spudow");
    public static final RegistryObject<SoundEvent> SNOW_PEA_SHOOT = entity("snow_pea");
    public static final RegistryObject<SoundEvent> FROZEN = entity("frozen");
    public static final RegistryObject<SoundEvent> EXPLOSION_FUSE = entity("explosion_fuse");
    public static final RegistryObject<SoundEvent> CHERRY_BOMB_EXPLOSION = entity("cherry_bomb_explosion");
    public static final RegistryObject<SoundEvent> CHOMPER_CHOMP = entity("chomper_chomp");

    public static final RegistryObject<SoundEvent> PUFF_SHOOT = entity("puff_shoot");
    public static final RegistryObject<SoundEvent> FUME_SHOOT = entity("fume_shoot");
    public static final RegistryObject<SoundEvent> GRAVESTONE_RUMBLE = entity("gravestone_rumble");
    public static final RegistryObject<SoundEvent> GRAVE_MUNCH = entity("grave_munch");
    public static final RegistryObject<SoundEvent> HYPNOTIZED = entity("hypnotized");
    public static final RegistryObject<SoundEvent> DOOM = entity("doom");

    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC = entity("planting_aquatic");
    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC_ALT = entity("planting_aquatic_alt");
    public static final RegistryObject<SoundEvent> EXPLOSION = entity("explosion");
    public static final RegistryObject<SoundEvent> FIRE_PEA_SHOOT = entity("fire_pea_shoots");
    public static final RegistryObject<SoundEvent> FIRE_PEA_IGNITE = entity("fire_pea_ignite");

    public static final RegistryObject<SoundEvent> PLANTERN = entity("plantern");
    public static final RegistryObject<SoundEvent> MAGNETIZE = entity("magnetize");

    public static final RegistryObject<SoundEvent> KERNEL_IMPACT = entity("kernel_impact");
    public static final RegistryObject<SoundEvent> BUTTER_IMPACT = entity("butter_impact");
    public static final RegistryObject<SoundEvent> LANCER_IMPACT = entity("lancer_impact");
    public static final RegistryObject<SoundEvent> MELON_IMPACT_OLD = entity("melon_impact_old");
    public static final RegistryObject<SoundEvent> MELON_IMPACT = entity("melon_impact");
    public static final RegistryObject<SoundEvent> MELON_IMPACT_FREEZE = entity("melon_impact_freeze");

    public static final RegistryObject<SoundEvent> GATLING_PEA_SHOT = entity("gatling_pea_shot");

    public static final RegistryObject<SoundEvent> WATERING_CAN_USE = item("watering_can_use");
    public static final RegistryObject<SoundEvent> WATER_DROPLET_SPLASH = entity("water_droplet_splash");

    public static final RegistryObject<SoundEvent> ZAP = generic("zap");

    private static RegistryObject<SoundEvent> generic(String name) { return generic(name, 16); }
    private static RegistryObject<SoundEvent> generic(String name, float range) { return register(name, "generic." + name, range); }
    private static RegistryObject<SoundEvent> entity(String name) { return entity(name, 16); }
    private static RegistryObject<SoundEvent> entity(String name, float range) { return register(name, "entity." + name, range); }
    private static RegistryObject<SoundEvent> item(String name) { return item(name, 16); }
    private static RegistryObject<SoundEvent> item(String name, float range) { return register(name, "item." + name, range); }

    private static RegistryObject<SoundEvent> register(String id, String name, float range) {
        return SOUNDS.register(id, () -> SoundEvent.createFixedRangeEvent(FloralWarfare.fwId(name), range));
    }

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}
