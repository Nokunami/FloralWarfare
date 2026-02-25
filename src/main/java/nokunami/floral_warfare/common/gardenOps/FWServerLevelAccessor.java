package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;

import javax.annotation.Nullable;

public interface FWServerLevelAccessor {

    boolean FW$isGarden(BlockPos pos);

    boolean FW$isGarden(SectionPos pos);

    boolean FW$isCloseToGarden(BlockPos pos, int sections);

    int FW$sectionsToGarden(SectionPos pos);

    GardenRaids FW$getGardenRaids();

    @Nullable GardenRaid FW$getGardenRaidAt(BlockPos pos);

    boolean FW$isGardenInvaded(BlockPos pos);
}
