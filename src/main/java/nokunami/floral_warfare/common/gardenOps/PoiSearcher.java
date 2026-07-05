package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.registries.FWPoiTypes;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class PoiSearcher {

    /**
     * Finds the nearest POI matching the predicate and returns the distance in sections.
     * * @param level         The ServerLevel
     * @param poiPredicate  The filter (e.g., type -> type.is(PoiTypes.HOME))
     * @param startSection  The SectionPos to start the search from
     * @return The distance in sections as an int, or -1 if not found.
     */
    public static int getSectionDistance(ServerLevel level, Predicate<Holder<PoiType>> poiPredicate, SectionPos startSection) {
        PoiManager poiManager = level.getPoiManager();

        // 1. Convert SectionPos to a central BlockPos for the search origin
        BlockPos searchOrigin = startSection.center();

        // 2. Perform the search
        // Radius is in blocks (128 blocks = 8 sections)
        Optional<BlockPos> foundPos = poiManager.findClosest(
                poiPredicate,
                pos -> true, // Position filter (unused here)
                searchOrigin,
                128,
//                PoiManager.Occupancy.ANY
                PoiManager.Occupancy.IS_OCCUPIED
        );

        // 3. Calculate distance if found
        return foundPos.map(blockPos -> {
            SectionPos targetSection = SectionPos.of(blockPos);

            // Euclidean distance in section units
            double dx = startSection.x() - targetSection.x();
            double dy = startSection.y() - targetSection.y();
            double dz = startSection.z() - targetSection.z();

            return (int) Math.sqrt(dx * dx + dy * dy + dz * dz);
//        }).orElse(-1);
        }).orElse(7);
    }

    public static Optional<BlockPos> getFoundPos(ServerLevel level, SectionPos startSection) {
        PoiManager poiManager = level.getPoiManager();
        BlockPos searchOrigin = startSection.center();

        return poiManager.findClosest(
//                typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI),
                typeHolder -> typeHolder.is(FWPoiTypes.GARDEN.getId()),
                pos -> true, // Position filter (unused here)
                searchOrigin,
                128,
                PoiManager.Occupancy.ANY
        );
    }

    public static Stream<BlockPos> getAllNearby(ServerLevel level, Predicate<Holder<PoiType>> poiPredicate, SectionPos startSection) {
        return getAllNearby(level, poiPredicate, startSection, 128);
    }

    public static Stream<BlockPos> getAllNearby(ServerLevel level, Predicate<Holder<PoiType>> poiPredicate, SectionPos startSection, int distance) {
        PoiManager poiManager = level.getPoiManager();
        BlockPos searchOrigin = startSection.center();

        return poiManager.findAll(
//                typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI),
                poiPredicate,
                pos -> true, // Position filter (unused here)
                searchOrigin,
                distance,
                PoiManager.Occupancy.ANY
        );
    }

    public static Optional<BlockPos> getClosestNearby(ServerLevel level, Predicate<Holder<PoiType>> poiPredicate, SectionPos startSection) {
        PoiManager poiManager = level.getPoiManager();
        BlockPos searchOrigin = startSection.center();

        return poiManager.findClosest(
//                typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI),
                poiPredicate,
                pos -> true, // Position filter (unused here)
                searchOrigin,
                128,
                PoiManager.Occupancy.ANY
        );
    }

    public static int getSectionDistanceForGarden(ServerLevel level, SectionPos startSection) {

        return getFoundPos(level, startSection).map(blockPos -> {
            SectionPos targetSection = SectionPos.of(blockPos);

            // Euclidean distance in section units
            double dx = startSection.x() - targetSection.x();
            double dy = startSection.y() - targetSection.y();
            double dz = startSection.z() - targetSection.z();

            int distance = (int) Math.sqrt(dx * dx + dy * dy + dz * dz);
            return ZenBeaconBlockEntity.isBeaconActive(level, blockPos) ? distance : 7;
        }).orElse(7);
    }

    public static boolean getNearbyActiveGardens(ServerLevel level, BlockPos pos, ZenBeaconBlockEntity blockEntity) {
        return getNearbyActiveGardens(level, SectionPos.of(pos), blockEntity);
    }
    public static boolean getNearbyActiveGardens(ServerLevel level, SectionPos startSection, ZenBeaconBlockEntity blockEntity) {
        List<BlockPos> list = new ArrayList<>();
        getAllNearby(level, typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI), startSection).forEach(pos -> {
            var be = level.getBlockEntity(pos);
            if (be != blockEntity && be instanceof ZenBeaconBlockEntity zenBeacon && zenBeacon.isActive()) list.add(pos);
        });
        return list.isEmpty();
    }

    public static Optional<BlockPos> getNearbyBeacon(ServerLevel level, SectionPos startSection) {
        return getClosestNearby(level, typeHolder -> typeHolder.is(FWPoiTypes.GARDEN.getId()), startSection);
    }
}
