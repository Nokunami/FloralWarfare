package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWPoiTags {
    public static final TagKey<PoiType> GARDEN_POI = FWPoiType("garden");

    public static TagKey<PoiType> FWPoiType(String path) { return basePoiTypeTag(FWID, path); }

    public static TagKey<PoiType> basePoiTypeTag(String id, String path) {
        return TagKey.create(Registries.POINT_OF_INTEREST_TYPE, fwId(id, path));
    }
}
