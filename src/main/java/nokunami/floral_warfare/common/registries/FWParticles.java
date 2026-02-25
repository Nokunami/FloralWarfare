package nokunami.floral_warfare.common.registries;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, FWID);

    public static final RegistryObject<SimpleParticleType> SLEEPING = PARTICLE.register("sleeping", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SPORE_TRAIL_0 = PARTICLE.register("spore_trail0", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SPORE_TRAIL_1 = PARTICLE.register("spore_trail1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_AIL_TRAIL_0 = PARTICLE.register("spore_ail_trail0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_AIL_TRAIL_1 = PARTICLE.register("spore_ail_trail1", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SPORE_FUME = PARTICLE.register("spore_fume", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_FUME_AIL = PARTICLE.register("spore_fume_ail", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PEA_BIG_SPLAT = PARTICLE.register("pea_big_splat", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PEA_SMALL_SPLAT0 = PARTICLE.register("pea_small_splat0", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PEA_SMALL_SPLAT1 = PARTICLE.register("pea_small_splat1", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PEA_IMPACT = PARTICLE.register("pea_impact", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_BIG_SPLAT = PARTICLE.register("snow_pea_big_splat", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SMALL_SPLAT0 = PARTICLE.register("snow_pea_small_splat0", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SMALL_SPLAT1 = PARTICLE.register("snow_pea_small_splat1", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_IMPACT = PARTICLE.register("snow_pea_impact", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> FIRE_PEA_BIG_SPLAT = PARTICLE.register("fire_pea_big_splat", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> FIRE_PEA_SMALL_SPLAT0 = PARTICLE.register("fire_pea_small_splat0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> FIRE_PEA_SMALL_SPLAT1 = PARTICLE.register("fire_pea_small_splat1", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> FIRE_PEA_IMPACT = PARTICLE.register("fire_pea_impact", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD1 = PARTICLE.register("doom_cloud1", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DOOM_SHROOM_EXPLOSION = PARTICLE.register("doom_shroom_explosion", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD = PARTICLE.register("doom_cloud", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD_RING = PARTICLE.register("doom_cloud_ring", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD_BASE = PARTICLE.register("doom_cloud_base", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> NUT_CHUNK_BIG = PARTICLE.register("nut_chunk_big", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_CHUNK = PARTICLE.register("nut_chunk", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_CHIP = PARTICLE.register("nut_chip", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_SHELL_PARTICLE = PARTICLE.register("nut_shell_particle", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> SPUDOW = PARTICLE.register("spudow", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SOLAR_SPARK = PARTICLE.register("solar_spark", () -> new SimpleParticleType(true));

    public static void register(IEventBus eventBus) {
        PARTICLE.register(eventBus);
    }
}
