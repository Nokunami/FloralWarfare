package nokunami.floral_warfare.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.MapColor;
import nokunami.floral_warfare.common.registries.FWBlocks;
import org.jetbrains.annotations.NotNull;

public class GardenPotBlock extends AbstractPotBlock {

    public GardenPotBlock() {
        super(BlockBehaviour.Properties
                        .of()
                        .strength(6, 20)
                        .sound(SoundType.DECORATED_POT)
                        .mapColor(MapColor.TERRACOTTA_BROWN)
                        .requiresCorrectToolForDrops()
                , PotInteraction.EMPTY);
    }

    protected static boolean shouldHandlePrecipitation(Level pLevel, Biome.Precipitation pPrecipitation) {
        if (pPrecipitation == Biome.Precipitation.RAIN) {
            return pLevel.getRandom().nextFloat() < 0.05F;
        } else if (pPrecipitation == Biome.Precipitation.SNOW) {
            return pLevel.getRandom().nextFloat() < 0.1F;
        } else {
            return false;
        }
    }

    @Override
    public void handlePrecipitation(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, Biome.@NotNull Precipitation precipitation) {
        if (shouldHandlePrecipitation(level, precipitation)) {
            if (precipitation == Biome.Precipitation.RAIN) {
                level.setBlockAndUpdate(pos, FWBlocks.WATER_GARDEN_POT.get().defaultBlockState());
                level.gameEvent(null, GameEvent.BLOCK_CHANGE, pos);
            }
        }
    }

    @Override public boolean isSolid(BlockState state) { return false; }
}