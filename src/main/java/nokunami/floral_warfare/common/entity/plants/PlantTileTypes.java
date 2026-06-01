package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.level.block.Blocks;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.tag.FWBlockTags;

public enum PlantTileTypes {
    LAND(new PlantTileType(PotInteraction.DIRT, (level, spawnPos, plant, state, shape) -> {
        // copied from plants-and-zombies SeedPacketItem.kt
        var spawnBlockCollision = !shape.isEmpty() ? shape.bounds() : null;
        var bb = plant.getBoundingBox().move(spawnPos.multiply(-1));
//        return  (!state.isAir() || state.is(FWBlockTags.LAND_PLANTABLE)) && !shape.isEmpty();
        return !(!state.isAir() || state.is(FWBlockTags.LAND_PLANTABLE))
                || !(spawnBlockCollision==null || !bb.intersects(spawnBlockCollision));
    })),
    WATER(new PlantTileType(PotInteraction.WATER, (level, spawnPos, plant, state, shape) -> state.is(Blocks.WATER) || state.is(FWBlockTags.WATER_PLANTABLE))),
//    WATER(new PlantTileType(PotInteraction.WATER, state -> state.is(Blocks.WATER))
//            .shoveledSound(FWSounds.PLANTING_AQUATIC_ALT)
//            .blockParticle(() -> Blocks.WATER))
    ;

    private final PlantTileType tileType;
    PlantTileTypes(PlantTileType type) { tileType = type; }

    public PlantTileType getType() { return tileType; }
}