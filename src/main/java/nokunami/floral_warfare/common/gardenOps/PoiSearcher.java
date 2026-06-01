package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiType;

import java.util.Optional;
import java.util.function.Predicate;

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
                PoiManager.Occupancy.ANY
//                PoiManager.Occupancy.IS_OCCUPIED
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
}
