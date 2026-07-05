package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import javax.annotation.Nullable;

import java.util.NavigableMap;
import java.util.TreeMap;

import static nokunami.floral_warfare.common.gardenOps.GardenRaid.VALID_RAID_RADIUS_SQR;

public interface FWServerLevelAccessor {

    boolean FW$isGarden(BlockPos pos);

    boolean FW$isGarden(SectionPos pos);

    boolean FW$isCloseToGarden(BlockPos pos, int sections);

    int FW$sectionsToGarden(SectionPos pos);

    GardenRaidSavedData FW$getGardenRaids();

    @Nullable GardenRaid FW$getGardenRaidAt(BlockPos pos);

    boolean FW$isGardenInvaded(BlockPos pos);

    static boolean isGarden(ServerLevel level, BlockPos pos) {
        return isCloseToGarden(level, pos, 1);
    }

    static boolean isGarden(ServerLevel level, SectionPos pos) {
        return isGarden(level, pos.center());
    }

    static boolean isCloseToGarden(ServerLevel level, BlockPos pos, int sections) {
        return sections <= 6 && sectionsToGarden(level, SectionPos.of(pos)) <= sections;
    }

    static int sectionsToGarden(ServerLevel level, SectionPos pos) {
        return PoiSearcher.getSectionDistance(level, p -> p.is(FWPoiTags.GARDEN_POI), pos);
    }

    static GardenRaidSavedData getGardenRaids(ServerLevel level) {
        return GardenRaidSavedData.manage(level.getDataStorage(), level, level.dimensionTypeRegistration());
    }

    static @Nullable GardenRaid getGardenRaidAt(ServerLevel level, BlockPos pos) {
        return getGardenRaids(level).getNearbyRaid(pos, VALID_RAID_RADIUS_SQR);
    }

    static boolean isGardenInvaded(ServerLevel level, BlockPos pos) {
        return getGardenRaidAt(level, pos) != null;
    }
}
