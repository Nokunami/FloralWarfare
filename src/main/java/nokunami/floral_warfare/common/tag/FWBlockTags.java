package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlockTags {
    public static final TagKey<Block> BLOCK_PLANT_TELEPORT_BLACKLIST = FWBlock("plant_block_teleport_blacklist");

    public static TagKey<Block> FWBlock(String path) {
        return baseBlockTag(FWID, path);
    }

    public static TagKey<Block> baseBlockTag(String id, String path) {
        return TagKey.create(Registries.BLOCK, new ResourceLocation(id, path));
    }
}
