package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static nokunami.floral_warfare.common.registries.FWRegistries.Keys.TILE_TYPE;

public class PlantTileType {
//    private final Map<Item, PotInteraction> potType;
    private final List<Pottable> potTypeList = Lists.newArrayList();
    private final Plantable plantable;
    private final TagKey<EntityType<?>> tagKey;
    private boolean plantingParticle = true;
    private boolean floatsInLiquid = false;
    private Supplier<SoundEvent> shoveledSound = FWSounds.SHOVELING;
    private Supplier<Block> blockParticle = () -> Blocks.DIRT;
    private PlantingParticles plantingParticles = ((blockState) -> {
        if (blockState.is(Blocks.WATER) || blockState.is(FWBlocks.WATER_GARDEN_POT.get())) return ParticleTypes.BUBBLE;
        return new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState());
    });
    private Consumer<AbstractPlant> pathFinding;

    public PlantTileType(Plantable plantingRules) { this(plantingRules, null); }
    public PlantTileType(Plantable plantingRules, TagKey<EntityType<?>> typeTag) {
        plantable = plantingRules;
        tagKey = typeTag;
    }

    public static final PlantTileType FALL_BACK_TILE_TYPE = new PlantTileType((level, spawnPos, plant, state, shape) -> {
        var groundState = level.getBlockState(spawnPos.below());
        var groundShape = groundState.getCollisionShape(level, spawnPos.below());
        return plant.isTamed() || !groundState.isAir() && !groundShape.isEmpty() && shape.isEmpty();
    })
            .addPotType(PotInteraction.DIRT);

    public boolean isPlantableOn(Level level, BlockPos spawnPos, BlockState blockState, VoxelShape shape, AbstractPlant plant) { return plantable.isPlantableOn(level, spawnPos, plant, blockState, shape); }
    public boolean isPottableOn(Map<Item, PotInteraction> map, AbstractPlant plant) {
//        return potType.equals(map);
//        return potTypeList.contains(map);
        List<PlantTileType> list = Lists.newArrayList();
        potTypeList.forEach(pottable -> {
            if (pottable.getPotInteraction().equals(map) && pottable.getPlantingCondition().test(plant))
                list.add(this);
        } );
        return !list.isEmpty();
    }

    public PlantTileType addPotType(Map<Item, PotInteraction> map) {
        return addPotType(map, plant -> true);
    }
    public PlantTileType addPotType(Map<Item, PotInteraction> map, Predicate<AbstractPlant> predicate) {
        potTypeList.add(new Pottable(map, predicate));
        return this;
    }

    public boolean matchTag(Entity entity) { return tagKey != null && entity.getType().is(tagKey); }

    public boolean plantingParticle() { return plantingParticle; }
    public PlantTileType hasPlantingParticle(boolean b) { plantingParticle = b; return this; }

    public Supplier<SoundEvent> getShoveledSound() { return shoveledSound; }
    public PlantTileType shoveledSound(Supplier<SoundEvent> sound) { shoveledSound = sound; return this; }

    public BlockState getBlockParticle() { return blockParticle.get().defaultBlockState(); }
    public PlantTileType blockParticle(Supplier<Block> block) { blockParticle = block; return this; }

    public PlantingParticles getPlantingParticles() { return plantingParticles; }
    public PlantTileType setPlantingParticles(PlantingParticles particles) { plantingParticles = particles; return this; }

    public boolean isFloatsInLiquid() { return floatsInLiquid; }
    public PlantTileType setFloatsInLiquid(boolean floats) { floatsInLiquid = floats; return this; }

    public Consumer<AbstractPlant> pathFinding() { return pathFinding; }
    public PlantTileType setPathfinding(Consumer<AbstractPlant> finding) { pathFinding = finding; return this; }

    public ResourceLocation get() { return RegistryManager.ACTIVE.getRegistry(TILE_TYPE).getKey(this); }

//    public static PlantTileType getTileTypeForTag(Entity entity) {
//        var entries = RegistryManager.ACTIVE.getRegistry(TILE_TYPE_KEY).getEntries().stream().filter(e -> e.getValue().matchTag(entity)).findAny();
//        return entries.isPresent() ? entries.get().getValue() : FALL_BACK_TILE_TYPE;
//    }

    public interface Plantable { boolean isPlantableOn(Level level, BlockPos spawnPos, AbstractPlant plant, BlockState blockState, VoxelShape shape); }
//    public interface Pottable { boolean isPlantableOn(Map<Item, PotInteraction> map, Predicate<AbstractPlant> predicate); }
    public interface PlantingParticles { ParticleOptions particles(BlockState blockState); }
    public static class Pottable {
        Map<Item, PotInteraction> map;
        Predicate<AbstractPlant> predicate;

        public Pottable(Map<Item, PotInteraction> map, Predicate<AbstractPlant> predicate) {
            this.map = map;
            this.predicate = predicate;
        }

        public Map<Item, PotInteraction> getPotInteraction() { return map; }
        public Predicate<AbstractPlant> getPlantingCondition() { return predicate; }
    }

    // ------ [ UTILITY ]

    public static List<PlantTileType> getTileTypeForTag(Entity entity) {
        List<PlantTileType> list = Lists.newArrayList();
        var entries = RegistryManager.ACTIVE.getRegistry(TILE_TYPE).getEntries().stream().filter(e -> e.getValue().matchTag(entity));
        entries.forEach(p -> list.add(p.getValue()));
        if (list.isEmpty()) list.add(FALL_BACK_TILE_TYPE);
        return list;
    }

    public static boolean plantableOn(Level level, BlockPos spawnPos, BlockState blockState, VoxelShape shape, AbstractPlant plant) {
        List<PlantTileType> list = Lists.newArrayList();
        plant.getTileTypes().forEach(tileType -> { if (tileType.isPlantableOn(level, spawnPos, blockState, shape, plant)) list.add(tileType); });
        return !list.isEmpty();
    }

    public static boolean pottableOn(Map<Item, PotInteraction> map, AbstractPlant plant) {
        List<PlantTileType> list = Lists.newArrayList();
        plant.getTileTypes().forEach(tileType -> { if (tileType.isPottableOn(map, plant)) list.add(tileType); });
        return !list.isEmpty();
    }

    public static boolean floatsInLiquid(AbstractPlant plant) {
        List<PlantTileType> list = Lists.newArrayList();
        plant.getTileTypes().forEach(tileType -> { if (tileType.isFloatsInLiquid()) list.add(tileType); });
        return !list.isEmpty();
    }

//    public static ParticleOptions plantingParticle(BlockPos spawnPos, AbstractPlant plant) {
//        List<PlantTileType> list = Lists.newArrayList();
//        plant.getTileTypes().forEach(tileType -> { if (tileType.isPlantableOn(level, spawnPos, blockState, shape, plant)) list.add(tileType); });
//        return !list.isEmpty();
//    }

    public static void setPathfinding(AbstractPlant plant) {
        plant.getTileTypes().forEach(tileType -> {
            if (tileType.pathFinding() != null)
                tileType.pathFinding().accept(plant);
        });
    }
}