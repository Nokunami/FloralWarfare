package nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective;

import net.minecraft.core.SectionPos;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import javax.annotation.Nullable;

import static nokunami.floral_warfare.common.gardenOps.PoiSearcher.getAllNearby;

public class ZenBeaconRaidObjective extends RaidObjective {
    @Nullable ZenBeaconBlockEntity beacon;

    @Nullable public ZenBeaconBlockEntity getBeacon() { return beacon; }
    public void setBeacon(@Nullable ZenBeaconBlockEntity zenBeacon) { beacon = zenBeacon; }

    @Override
    public void tick(FWRaid raid) {
        var level = raid.serverLevel();
        if (getBeacon() == null) {
            getAllNearby(level, typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI), SectionPos.of(raid.center().blockPos())).forEach(pos -> {
                if (level.getBlockEntity(pos) instanceof ZenBeaconBlockEntity zenBeacon && zenBeacon.isActive()) {
                    setBeacon(zenBeacon);
                    zenBeacon.setRaid(raid);
                }
            });
        }
    }
}