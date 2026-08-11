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

    public static final RegistryObject<SoundEvent> FERTILIZE = itemSound("fertilize");
    public static final RegistryObject<SoundEvent> GROWTH = entitySound("growth");
    public static final RegistryObject<SoundEvent> SPEED_UP_AGE = entitySound("speed_up_age");

    public static final RegistryObject<SoundEvent> PLANTING = entitySound("planting");
    public static final RegistryObject<SoundEvent> SHOVELING = entitySound("planting_alt");
    public static final RegistryObject<SoundEvent> BUZZER = entitySound("buzzer");
    public static final RegistryObject<SoundEvent> GENERIC_SPLAT = entitySound("generic_splat");
    public static final RegistryObject<SoundEvent> PEA_SPLAT = entitySound("pea_splat");
    public static final RegistryObject<SoundEvent> PEA_SPLAT_FREEZE = entitySound("pea_splat_freeze");
    public static final RegistryObject<SoundEvent> COLLECT_SUN_OLD = entitySound("collect_sun_old");
    public static final RegistryObject<SoundEvent> COLLECT_SUN = entitySound("collect_sun");
    public static final RegistryObject<SoundEvent> THROW = entitySound("throw");
    public static final RegistryObject<SoundEvent> PRODUCE_SUN = entitySound("produce_sun");
    public static final RegistryObject<SoundEvent> LIMBS_POP = entitySound("limb_pop");

    public static final RegistryObject<SoundEvent> RAID_SIREN = entitySound("raid_siren");
    public static final RegistryObject<SoundEvent> ZOMBIE_GROAN = entitySound("zombie_groan");
    public static final RegistryObject<SoundEvent> ZOMBIE_BRAINS = entitySound("zombie_brains");
    public static final RegistryObject<SoundEvent> ZOMBIE_GULP = entitySound("zombie_gulp");

    public static final RegistryObject<SoundEvent> PLASTIC_HIT = itemSound("plastic_hit");
    public static final RegistryObject<SoundEvent> METAL_HIT = itemSound("metal_hit");
    public static final RegistryObject<SoundEvent> DIRT_RISE = entitySound("dirt_rise");
    public static final RegistryObject<SoundEvent> SPUDOW = entitySound("spudow");
    public static final RegistryObject<SoundEvent> SHOOT_SNOW_PEA = entitySound("snow_pea");
    public static final RegistryObject<SoundEvent> FROZEN = entitySound("frozen");
    public static final RegistryObject<SoundEvent> EXPLOSION_FUSE = entitySound("explosion_fuse");
    public static final RegistryObject<SoundEvent> CHERRY_BOMB_EXPLOSION = entitySound("cherry_bomb_explosion");
    public static final RegistryObject<SoundEvent> CHOMPER_CHOMP = entitySound("chomper_chomp");

    public static final RegistryObject<SoundEvent> PUFF_SHOOT = entitySound("puff_shoot");
    public static final RegistryObject<SoundEvent> FUME_SHOOT = entitySound("fume_shoot");
    public static final RegistryObject<SoundEvent> GRAVESTONE_RUMBLE = entitySound("gravestone_rumble");
    public static final RegistryObject<SoundEvent> GRAVE_MUNCH = entitySound("grave_munch");
    public static final RegistryObject<SoundEvent> HYPNOTIZED = entitySound("hypnotized");
    public static final RegistryObject<SoundEvent> DOOM = entitySound("doom");

    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC = entitySound("planting_aquatic");
    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC_ALT = entitySound("planting_aquatic_alt");
    public static final RegistryObject<SoundEvent> EXPLOSION = entitySound("explosion");
    public static final RegistryObject<SoundEvent> SHOOT_FIRE_PEA = entitySound("fire_pea");
    public static final RegistryObject<SoundEvent> FIRE_PEA_IGNITE = entitySound("fire_pea_ignite");

    public static final RegistryObject<SoundEvent> PLANTERN = entitySound("plantern");
    public static final RegistryObject<SoundEvent> MAGNETIZE = entitySound("magnetize");

    public static final RegistryObject<SoundEvent> KERNEL_IMPACT = entitySound("kernel_impact");
    public static final RegistryObject<SoundEvent> BUTTER_IMPACT = entitySound("butter_impact");
    public static final RegistryObject<SoundEvent> LANCER_IMPACT = entitySound("lancer_impact");
    public static final RegistryObject<SoundEvent> MELON_IMPACT_OLD = entitySound("melon_impact_old");
    public static final RegistryObject<SoundEvent> MELON_IMPACT = entitySound("melon_impact");
    public static final RegistryObject<SoundEvent> MELON_IMPACT_FREEZE = entitySound("melon_impact_freeze");

    public static final RegistryObject<SoundEvent> GATLING_PEA_SHOT = entitySound("gatling_pea_shot");

    public static final RegistryObject<SoundEvent> WATERING_CAN_USE = itemSound("watering_can_use");
    public static final RegistryObject<SoundEvent> WATER_DROPLET_SPLASH = entitySound("water_droplet_splash");

    private static RegistryObject<SoundEvent> entitySound(String name) {
        return entitySound(name, 16);
    }
    private static RegistryObject<SoundEvent> entitySound(String name, float range) {
        return register(name, "entity." + name, range);
    }
    private static RegistryObject<SoundEvent> itemSound(String name) {
        return itemSound(name, 16);
    }
    private static RegistryObject<SoundEvent> itemSound(String name, float range) {
        return register(name, "item." + name, range);
    }

    private static RegistryObject<SoundEvent> register(String id, String name, float range) {
        return SOUNDS.register(id, () -> SoundEvent.createFixedRangeEvent(FloralWarfare.fwId(name), range));
    }

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}
