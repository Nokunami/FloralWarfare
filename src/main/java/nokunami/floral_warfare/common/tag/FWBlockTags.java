package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWBlockTags {

    public static final TagKey<Block> BLOCK_PLANT_TELEPORT_BLACKLIST = FWBlock("plant_block_teleport_blacklist");

    public static final TagKey<Block> LAND_PLANTABLE = FWBlock("plant_block_teleport_blacklist");
    public static final TagKey<Block> WATER_PLANTABLE = FWBlock("plant_block_teleport_blacklist");

    public static final TagKey<Block> REPRODUCIBLE_POT = FWBlock("reproducible_pot");

    public static final TagKey<Block> POTS = FWBlock("pots");

    public static TagKey<Block> FWBlock(String path) { return baseBlockTag(FWID, path); }

    public static TagKey<Block> baseBlockTag(String id, String path) {
        return TagKey.create(Registries.BLOCK, fwId(id, path));
    }
}
