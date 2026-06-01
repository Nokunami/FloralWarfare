package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.Map;
import java.util.function.Supplier;

public class PlantTileType {
    private final Map<Item, PotInteraction> potType;
//    private final Predicate<BlockState> statePredicate;
    private final Plantable plantable;
    private boolean plantingParticle = true;
    private Supplier<SoundEvent> shoveledSound = FWSounds.SHOVELING;
    private Supplier<Block> blockParticle = () -> Blocks.DIRT;

//    public PlantTileType(Map<Item, PotInteraction> map, Predicate<BlockState> predicate) {
    public PlantTileType(Map<Item, PotInteraction> map, Plantable plantingRules) {
        potType = map;
//        statePredicate = predicate;
        plantable = plantingRules;
    }

//    public boolean isPlantableOn(BlockState state) { return statePredicate.test(state); }
    public boolean isPlantableOn(Level level, BlockPos spawnPos, BlockState blockState, VoxelShape shape, AbstractPlant plant) { return plantable.isPlantableOn(level, spawnPos, plant, blockState, shape); }
    public boolean isPlantableOn(Map<Item, PotInteraction> map) { return potType.equals(map); }

    public boolean plantingParticle() { return plantingParticle; }
    public PlantTileType hasPlantingParticle(boolean b) { plantingParticle = b; return this; }

    public Supplier<SoundEvent> getShoveledSound() { return shoveledSound; }
    public PlantTileType shoveledSound(Supplier<SoundEvent> sound) { shoveledSound = sound; return this; }

    public BlockState getBlockParticle() { return blockParticle.get().defaultBlockState(); }
    public PlantTileType blockParticle(Supplier<Block> block) { blockParticle = block; return this; }

    public interface Plantable {
        boolean isPlantableOn(Level level, BlockPos spawnPos, AbstractPlant plant, BlockState blockState, VoxelShape shape);
    }
}