package nokunami.floral_warfare.common.registries;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.client.particles.DropletEffectParticleOption;
import nokunami.floral_warfare.client.particles.DropletSpellParticleOption;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, FWID);

//    public static final RegistryObject<SimpleParticleType> SPORE_TRAIL_0 = PARTICLE.register("spore_trail0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_TRAIL_1 = PARTICLE.register("spore_trail1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_AIL_TRAIL_0 = PARTICLE.register("spore_ail_trail0", () -> new SimpleParticleType(true));
    //    public static final RegistryObject<SimpleParticleType> SPORE_AIL_TRAIL_1 = PARTICLE.register("spore_ail_trail1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SPORE_FUME = PARTICLE.register("spore_fume", () -> new SimpleParticleType(true));
    //    public static final RegistryObject<SimpleParticleType> SPORE_FUME_AIL = PARTICLE.register("spore_fume_ail", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> PEA_BIG_SPLAT = PARTICLE.register("pea_big_splat", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> PEA_SMALL_SPLAT0 = PARTICLE.register("pea_small_splat0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> PEA_SMALL_SPLAT1 = PARTICLE.register("pea_small_splat1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SNOW_PEA_BIG_SPLAT = PARTICLE.register("snow_pea_big_splat", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SMALL_SPLAT0 = PARTICLE.register("snow_pea_small_splat0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SMALL_SPLAT1 = PARTICLE.register("snow_pea_small_splat1", () -> new SimpleParticleType(true));
    //    public static final RegistryObject<SimpleParticleType> FIRE_PEA_BIG_SPLAT = PARTICLE.register("fire_pea_big_splat", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> FIRE_PEA_SMALL_SPLAT0 = PARTICLE.register("fire_pea_small_splat0", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> FIRE_PEA_SMALL_SPLAT1 = PARTICLE.register("fire_pea_small_splat1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD1 = PARTICLE.register("doom_cloud1", () -> new SimpleParticleType(true));
//    public static final RegistryObject<SimpleParticleType> DOOM_SHROOM_EXPLOSION = PARTICLE.register("doom_shroom_explosion", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> NUT_CHUNK_BIG = PARTICLE.register("nut_chunk_big", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_CHUNK = PARTICLE.register("nut_chunk", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_CHIP = PARTICLE.register("nut_chip", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NUT_SHELL_PARTICLE = PARTICLE.register("nut_shell_particle", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> SOLAR_SPARK = PARTICLE.register("solar_spark", () -> new SimpleParticleType(true));


    //SpriteSet
    public static final RegistryObject<SimpleParticleType> SLEEPING = register("sleeping");
    public static final RegistryObject<SimpleParticleType> ACCUMULATE_SUN = register("accumulate_sun");
    public static final RegistryObject<SimpleParticleType> PRODUCE_SUN = register("produce_sun");
//    public static final RegistryObject<SimpleParticleType> PEA_SPLAT_BIG = register("pea_splat_big");
//    public static final RegistryObject<SimpleParticleType> PEA_SPLAT_SMALL = register("pea_splat_small");
//    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SPLAT_BIG = register("snow_pea_splat_big");
//    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SPLAT_SMALL = register("snow_pea_splat_small");
    public static final RegistryObject<SimpleParticleType> SPORE = register("spore");

    public static final RegistryObject<SimpleParticleType> WATER_DROPLET = register("water_droplet");
    public static final RegistryObject<SimpleParticleType> FERTILIZER = register("fertilizer");
    public static final RegistryObject<SimpleParticleType> BONE_MEAL = register("bone_meal");

    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_SMOKE = register("cherry_bomb_smoke");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_SMOKE_DARK = register("cherry_bomb_smoke_dark");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_SMOKE_LIGHT = register("cherry_bomb_smoke_light");

    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD = register("doom_cloud");
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD_RING = register("doom_cloud_ring");
    public static final RegistryObject<SimpleParticleType> DOOM_CLOUD_STEM = register("doom_cloud_stem");

    public static final RegistryObject<SimpleParticleType> FLAME = register("flame");
    public static final RegistryObject<SimpleParticleType> ELECTRIC_SPARK = register("electric_spark");
    public static final RegistryObject<SimpleParticleType> SPOOK_SPIRIT = register("spook_spirit");
    public static final RegistryObject<SimpleParticleType> SPOOK_SHOCKWAVE = register("spook_shockwave");
    public static final RegistryObject<SimpleParticleType> BOMBKIN = register("bombkin_particle");
    public static final RegistryObject<SimpleParticleType> BOMBKIN_SEED_EXPLOSION = register("bombkin_seed_explosion");

    public static final RegistryObject<SimpleParticleType> PEA_BIT = register("pea_bit");
    public static final RegistryObject<SimpleParticleType> PEA_SPLAT = register("pea_splat");
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_BIT = register("snow_pea_bit");
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_SPLAT = register("snow_pea_splat");
    public static final RegistryObject<SimpleParticleType> SNOW_TRAIL = register("snow_trail");
    public static final RegistryObject<SimpleParticleType> ICE_PEA_BIT = register("ice_pea_bit");
    public static final RegistryObject<SimpleParticleType> ICE_PEA_SPLAT = register("ice_pea_splat");
    public static final RegistryObject<SimpleParticleType> FIRE_PEA_SPLAT = register("fire_pea_splat");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_EXPLOSION_BIG = register("cherry_bomb_explosion_big");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_EXPLOSION_SMALL = register("cherry_bomb_explosion_small");
    public static final RegistryObject<SimpleParticleType> MELON_CHUNK = register("melon_chunk");
    public static final RegistryObject<SimpleParticleType> WINTER_MELON_CHUNK = register("winter_melon_chunk");

    //Special
    public static final RegistryObject<SimpleParticleType> PEA_IMPACT = register("pea_impact");
    public static final RegistryObject<SimpleParticleType> SNOW_PEA_IMPACT = register("snow_pea_impact");
    public static final RegistryObject<SimpleParticleType> ICE_PEA_IMPACT = register("ice_pea_impact");
    public static final RegistryObject<SimpleParticleType> FIRE_PEA_IMPACT = register("fire_pea_impact");
    public static final RegistryObject<SimpleParticleType> SPORE_IMPACT = register("spore_impact");
    public static final RegistryObject<SimpleParticleType> MELON_IMPACT = register("melon_impact");
    public static final RegistryObject<SimpleParticleType> WINTER_MELON_IMPACT = register("winter_melon_impact");
    public static final RegistryObject<SimpleParticleType> SPUDOW = register("spudow");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_SMOKE_EMITTER = register("cherry_bomb_smoke_emitter");
    public static final RegistryObject<SimpleParticleType> DOOM_SHROOM_CLOUD = register("doom_shroom_cloud");
    public static final RegistryObject<SimpleParticleType> CHERRY_BOMB_EXPLOSION = register("cherry_bomb_explosion");

    public static final RegistryObject<ParticleType<ElectricChainParticleOption>> ELECTRIC_CHAIN = PARTICLE.register("electric_chain",
            () -> new ParticleType<>(false, ElectricChainParticleOption.DESERIALIZER) {
                @Override public @NotNull Codec<ElectricChainParticleOption> codec() { return ElectricChainParticleOption.CODEC; }
            });
    public static final RegistryObject<ParticleType<DropletEffectParticleOption>> DROPLET_EFFECT = PARTICLE.register("droplet_effect",
            () -> new ParticleType<>(false, DropletEffectParticleOption.DESERIALIZER) {
                @Override public @NotNull Codec<DropletEffectParticleOption> codec() { return DropletEffectParticleOption.CODEC; }
            });
    public static final RegistryObject<ParticleType<DropletSpellParticleOption>> DROPLET_SPELL = PARTICLE.register("droplet_spell",
            () -> new ParticleType<>(false, DropletSpellParticleOption.DESERIALIZER) {
                @Override public @NotNull Codec<DropletSpellParticleOption> codec() { return DropletSpellParticleOption.CODEC; }
            });

    public static RegistryObject<SimpleParticleType> register(String id) { return register(id, true); }
    public static RegistryObject<SimpleParticleType> register(String id, boolean overrideLimiter) {
        return PARTICLE.register(id, () -> new SimpleParticleType(overrideLimiter));
    }

    public static void register(IEventBus eventBus) { PARTICLE.register(eventBus); }
}