package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import javax.annotation.Nullable;

import static nokunami.floral_warfare.common.gardenOps.GardenRaid.VALID_RAID_RADIUS_SQR;
import static nokunami.floral_warfare.common.gardenOps.PoiSearcher.getSectionDistanceForGarden;

public class GardenRaidUtil {
    ServerLevel level;

    public static GardenRaidUtil GRUtil(ServerLevel level) {
        return new GardenRaidUtil(level);
    }

    public GardenRaidUtil(ServerLevel serverLevel) { level = serverLevel; }

    public GardenRaidSavedData get() {
        return GardenRaidSavedData.manage(level.getDataStorage(), level, level.dimensionTypeRegistration());
    }

    public boolean isGarden(BlockPos pos) { return isCloseToGarden(pos, 1); }

    public boolean isGarden(SectionPos pos) { return isGarden(pos.center()); }

    public boolean isCloseToGarden(BlockPos pos, int sections) {
        int i = sectionsToGarden(SectionPos.of(pos));
        return sections <= 6 && i <= sections;
    }

    public int sectionsToGarden(SectionPos pos) {
//        return PoiSearcher.getSectionDistance(level, p -> p.is(FWPoiTags.GARDEN_POI), pos);
//        boolean isBeacon = PoiSearcher.getSectionDistanceForGarden(level, pos) != 7;
//        if (isBeacon)
//            return PoiSearcher.getSectionDistanceForGarden(level, pos);
//        return 7;
        int i = getSectionDistanceForGarden(level, pos);
        return i;
    }

    public @Nullable GardenRaid getGardenRaidAt(BlockPos pos) {
        return get().getNearbyRaid(pos, VALID_RAID_RADIUS_SQR);
    }

    public boolean isGardenInvaded(BlockPos pos) { return getGardenRaidAt(pos) != null; }
}
