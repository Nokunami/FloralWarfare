package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWBiomeTags {

    public static final TagKey<Biome> COLD_BIOMES = FWBiome("cold_biomes");
    public static final TagKey<Biome> HOT_BIOMES = FWBiome("hot_biomes");

    static TagKey<Biome> FWBiome(String path) { return baseBiomeTag(FWID, path); }

    static TagKey<Biome> baseBiomeTag(String id, String path) { return TagKey.create(Registries.BIOME, fwId(id, path)); }
}