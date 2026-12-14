package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, FWID);

    public static final DeferredHolder<SoundEvent, SoundEvent> FERTILIZE = item("fertilize");
    public static final DeferredHolder<SoundEvent, SoundEvent> GROWTH = entity("growth");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPEED_UP_AGE = entity("speed_up_age");

    public static final DeferredHolder<SoundEvent, SoundEvent> PLANTING = entity("planting");
    public static final DeferredHolder<SoundEvent, SoundEvent> SHOVELING = entity("planting_alt");
    public static final DeferredHolder<SoundEvent, SoundEvent> BUZZER = item("buzzer");
    public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_SPLAT = entity("generic_splat");
    public static final DeferredHolder<SoundEvent, SoundEvent> PEA_SPLAT = entity("pea_splat");
    public static final DeferredHolder<SoundEvent, SoundEvent> PEA_SPLAT_FREEZE = entity("pea_splat_freeze");
    public static final DeferredHolder<SoundEvent, SoundEvent> COLLECT_SUN_OLD = entity("collect_sun_old");
    public static final DeferredHolder<SoundEvent, SoundEvent> COLLECT_SUN = entity("collect_sun");
    public static final DeferredHolder<SoundEvent, SoundEvent> THROW = entity("throw");
    public static final DeferredHolder<SoundEvent, SoundEvent> PRODUCE_SUN = entity("produce_sun");
    public static final DeferredHolder<SoundEvent, SoundEvent> LIMBS_POP = entity("limb_pop");

    public static final DeferredHolder<SoundEvent, SoundEvent> RAID_SIREN = entity("raid_siren");
    public static final DeferredHolder<SoundEvent, SoundEvent> ZOMBIE_GROAN = entity("zombie_groan");
    public static final DeferredHolder<SoundEvent, SoundEvent> ZOMBIE_BRAINS = entity("zombie_brains");
    public static final DeferredHolder<SoundEvent, SoundEvent> ZOMBIE_GULP = entity("zombie_gulp");

    public static final DeferredHolder<SoundEvent, SoundEvent> PLASTIC_HIT = item("plastic_hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> METAL_HIT = item("metal_hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> DIRT_RISE = entity("dirt_rise");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPUDOW = entity("spudow");
    public static final DeferredHolder<SoundEvent, SoundEvent> SNOW_PEA_SHOOT = entity("snow_pea");
    public static final DeferredHolder<SoundEvent, SoundEvent> FROZEN = entity("frozen");
    public static final DeferredHolder<SoundEvent, SoundEvent> EXPLOSION_FUSE = entity("explosion_fuse");
    public static final DeferredHolder<SoundEvent, SoundEvent> CHERRY_BOMB_EXPLOSION = entity("cherry_bomb_explosion");
    public static final DeferredHolder<SoundEvent, SoundEvent> CHOMPER_CHOMP = entity("chomper_chomp");

    public static final DeferredHolder<SoundEvent, SoundEvent> PUFF_SHOOT = entity("puff_shoot");
    public static final DeferredHolder<SoundEvent, SoundEvent> FUME_SHOOT = entity("fume_shoot");
    public static final DeferredHolder<SoundEvent, SoundEvent> GRAVESTONE_RUMBLE = entity("gravestone_rumble");
    public static final DeferredHolder<SoundEvent, SoundEvent> GRAVE_MUNCH = entity("grave_munch");
    public static final DeferredHolder<SoundEvent, SoundEvent> HYPNOTIZED = entity("hypnotized");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOOM = entity("doom");

    public static final DeferredHolder<SoundEvent, SoundEvent> PLANTING_AQUATIC = entity("planting_aquatic");
    public static final DeferredHolder<SoundEvent, SoundEvent> PLANTING_AQUATIC_ALT = entity("planting_aquatic_alt");
    public static final DeferredHolder<SoundEvent, SoundEvent> EXPLOSION = entity("explosion");
    public static final DeferredHolder<SoundEvent, SoundEvent> FIRE_PEA_SHOOT = entity("fire_pea_shoots");
    public static final DeferredHolder<SoundEvent, SoundEvent> FIRE_PEA_IGNITE = entity("fire_pea_ignite");

    public static final DeferredHolder<SoundEvent, SoundEvent> PLANTERN = entity("plantern");
    public static final DeferredHolder<SoundEvent, SoundEvent> MAGNETIZE = entity("magnetize");

    public static final DeferredHolder<SoundEvent, SoundEvent> KERNEL_IMPACT = entity("kernel_impact");
    public static final DeferredHolder<SoundEvent, SoundEvent> BUTTER_IMPACT = entity("butter_impact");
    public static final DeferredHolder<SoundEvent, SoundEvent> LANCER_IMPACT = entity("lancer_impact");
    public static final DeferredHolder<SoundEvent, SoundEvent> MELON_IMPACT_OLD = entity("melon_impact_old");
    public static final DeferredHolder<SoundEvent, SoundEvent> MELON_IMPACT = entity("melon_impact");
    public static final DeferredHolder<SoundEvent, SoundEvent> MELON_IMPACT_FREEZE = entity("melon_impact_freeze");

    public static final DeferredHolder<SoundEvent, SoundEvent> GATLING_PEA_SHOT = entity("gatling_pea_shot");

    public static final DeferredHolder<SoundEvent, SoundEvent> WATERING_CAN_USE = item("watering_can_use");
    public static final DeferredHolder<SoundEvent, SoundEvent> WATER_DROPLET_SPLASH = entity("water_droplet_splash");

    public static final DeferredHolder<SoundEvent, SoundEvent> ZAP = generic("zap");

    private static DeferredHolder<SoundEvent, SoundEvent> generic(String name) { return generic(name, 16); }
    private static DeferredHolder<SoundEvent, SoundEvent> generic(String name, float range) { return register(name, "generic." + name, range); }
    private static DeferredHolder<SoundEvent, SoundEvent> entity(String name) { return entity(name, 16); }
    private static DeferredHolder<SoundEvent, SoundEvent> entity(String name, float range) { return register(name, "entity." + name, range); }
    private static DeferredHolder<SoundEvent, SoundEvent> item(String name) { return item(name, 16); }
    private static DeferredHolder<SoundEvent, SoundEvent> item(String name, float range) { return register(name, "item." + name, range); }

    private static DeferredHolder<SoundEvent, SoundEvent> register(String id, String name, float range) {
        return SOUNDS.register(id, () -> SoundEvent.createFixedRangeEvent(FloralWarfare.fwId(name), range));
    }

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}
