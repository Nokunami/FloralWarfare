package nokunami.floral_warfare.common.registries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, FWID);

    public static final RegistryObject<SoundEvent> FERTILIZE = registerSound("fertilize");
    public static final RegistryObject<SoundEvent> GROWTH = registerSound("growth");

    public static final RegistryObject<SoundEvent> PLANTING = registerSound("planting");
    public static final RegistryObject<SoundEvent> PLANTING_ALT = registerSound("planting_alt");
    public static final RegistryObject<SoundEvent> BUZZER = registerSound("buzzer");
    public static final RegistryObject<SoundEvent> GENERIC_SPLAT = registerSound("generic_splat");
    public static final RegistryObject<SoundEvent> COLLECT_SUN = registerSound("collect_sun");
    public static final RegistryObject<SoundEvent> THROW = registerSound("throw");
    public static final RegistryObject<SoundEvent> PRODUCE_SUN = registerSound("produce_sun");
    public static final RegistryObject<SoundEvent> LIMBS_POP = registerSound("limb_pop");

    public static final RegistryObject<SoundEvent> DIRT_RISE = registerSound("dirt_rise");
    public static final RegistryObject<SoundEvent> SPUDOW = registerSound("spudow");
    public static final RegistryObject<SoundEvent> SHOOT_SNOW_PEA = registerSound("snow_pea");
    public static final RegistryObject<SoundEvent> FROZEN = registerSound("frozen");
    public static final RegistryObject<SoundEvent> EXPLOSION_FUSE = registerSound("explosion_fuse");
    public static final RegistryObject<SoundEvent> CHERRY_BOMB_EXPLOSION = registerSound("cherry_bomb_explosion");
    public static final RegistryObject<SoundEvent> CHOMPER_CHOMP = registerSound("chomper_chomp");

    public static final RegistryObject<SoundEvent> PUFF_SHOOT = registerSound("puff_shoot");
    public static final RegistryObject<SoundEvent> FUME_SHOOT = registerSound("fume_shoot");
    public static final RegistryObject<SoundEvent> GRAVESTONE_RUMBLE = registerSound("gravestone_rumble");
    public static final RegistryObject<SoundEvent> GRAVE_MUNCH = registerSound("grave_munch");
    public static final RegistryObject<SoundEvent> HYPNOTIZED = registerSound("hypnotized");
    public static final RegistryObject<SoundEvent> DOOM = registerSound("doom");

    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC = registerSound("planting_aquatic");
    public static final RegistryObject<SoundEvent> PLANTING_AQUATIC_ALT = registerSound("planting_aquatic_alt");
    public static final RegistryObject<SoundEvent> EXPLOSION = registerSound("explosion");
    public static final RegistryObject<SoundEvent> SHOOT_FIRE_PEA = registerSound("fire_pea");
    public static final RegistryObject<SoundEvent> FIRE_PEA_IGNITE = registerSound("fire_pea_ignite");

    public static final RegistryObject<SoundEvent> PLANTERN = registerSound("plantern");
    public static final RegistryObject<SoundEvent> MAGNETIZE = registerSound("magnetize");

    public static final RegistryObject<SoundEvent> KERNEL_IMPACT = registerSound("kernel_impact");
    public static final RegistryObject<SoundEvent> MELON_IMPACT = registerSound("melon_impact");

    public static final RegistryObject<SoundEvent> GATLING_PEA_SHOT = registerSound("gatling_pea_shot");

    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(FWID, "entity." + FWID + "." + name)));
    }

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}
