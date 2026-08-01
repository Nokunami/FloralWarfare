package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantTileType;
import nokunami.floral_warfare.common.tag.FWBlockTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPlantTileTypes {

    public static final DeferredRegister<PlantTileType> TILE_TYPE = DeferredRegister.create(FWRegistries.Keys.TILE_TYPE, FWID);

    public static final RegistryObject<PlantTileType> LAND = TILE_TYPE.register("land", () -> PlantTileType.FALL_BACK_TILE_TYPE);

    public static final RegistryObject<PlantTileType> WATER = TILE_TYPE.register("water",
            () -> new PlantTileType((level, spawnPos, plant, state, shape) -> {
                var groundState = level.getBlockState(spawnPos.below());
                var waterlogged = groundState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false);
                return (state.is(Blocks.WATER) || waterlogged || state.is(FWBlockTags.WATER_PLANTABLE));
            }, FWEntityTypeTags.AQUATIC_PLANT)
                    .addPotType(PotInteraction.WATER)
                    .shoveledSound(FWSounds.PLANTING_AQUATIC_ALT)
                    .blockParticle(() -> Blocks.WATER)
                    .setFloatsInLiquid(true)
                    .setPathfinding(plant -> plant.setPathfindingMalus(BlockPathTypes.WATER, 0)));

    public static final RegistryObject<PlantTileType> WATER_TAMED_LAND = TILE_TYPE.register("water_tamed_land",
            () -> new PlantTileType((level, spawnPos, plant, state, shape) -> {
                var groundState = level.getBlockState(spawnPos.below());
                var waterlogged = groundState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false);
                return plant.isTamed() || (state.is(Blocks.WATER) || waterlogged || state.is(FWBlockTags.WATER_PLANTABLE));
            }, FWEntityTypeTags.AQUATIC_TAMED_LAND_PLANT)
                    .addPotType(PotInteraction.DIRT, AbstractPlant::isTamed)
                    .addPotType(PotInteraction.WATER)
                    .shoveledSound(FWSounds.PLANTING_AQUATIC_ALT)
                    .blockParticle(() -> Blocks.WATER)
                    .setFloatsInLiquid(true)
                    .setPathfinding(plant -> plant.setPathfindingMalus(BlockPathTypes.WATER, 0)));

    public static void register(IEventBus eventBus) { TILE_TYPE.register(eventBus); }
}
