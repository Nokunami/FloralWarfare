package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import static nokunami.floral_warfare.common.gardenOps.PoiSearcher.getAllNearby;

public class SeekOutBeacon<T extends AbstractBrainMuncher> extends Goal {
    protected final int randomInterval;
    T zombie;
    ZenBeaconBlockEntity zenBeacon;

    public SeekOutBeacon(T abstractZombie) {
        this(abstractZombie, 10);
    }
    public SeekOutBeacon(T abstractZombie, int interval) {
        zombie = abstractZombie;
        randomInterval = interval;
    }

    @Override public boolean canUse() {
        if (randomInterval > 0 && zombie.getRandom().nextInt(randomInterval) != 0 && zombie.isAlive())
            return false;
        else {
            findBeacon();
            return zenBeacon != null && zenBeacon.isAttackable() && zombie.getTarget() == null;
        }
    }

    @Override public void stop() { zombie.getNavigation().stop(); }

    @Override
    public void tick() {
        if (zenBeacon != null) {
            var beaconPos = zenBeacon.getBlockPos();
            var targetPos = new Vec3(beaconPos.getX(), beaconPos.getY(), beaconPos.getZ());
            if (zombie.distanceToSqr(targetPos.x, targetPos.y, targetPos.z) > zombie.getBoundingBox().getXsize() + 1)
                zombie.getNavigation().moveTo(targetPos.x, targetPos.y, targetPos.z, 1);
        }
    }

    private void findBeacon() {
        var level = zombie.level();
        int width = (int) zombie.getFollowRange();
        int height = 4;

//        for (int x = -width; x < width; x++) {
//            for (int y = -height; y < height; y++) {
//                for (int z = -width; z < width; z++) {
//                    var blockPos = zombie.blockPosition().offset(x, y, z);
//                    var be = level.getBlockEntity(blockPos);
//                    if (be instanceof ZenBeaconBlockEntity beacon && beacon.isAttackable()) {
//                        var stateValue = level.getBlockState(blockPos).getValue(ZenBeaconBlock.HALF);
//                        if (stateValue == DoubleBlockHalf.UPPER)
//                            blockPos = zombie.blockPosition().below().offset(x, y, z);
//                        be = level.getBlockEntity(blockPos);
//                        zenBeacon = (ZenBeaconBlockEntity) be;
//                        zombie.setBeaconPos(blockPos);
//                    }
//                }
//            }
//        }
        if (level instanceof ServerLevel serverLevel) {
            getAllNearby(serverLevel, typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI), SectionPos.of(zombie.blockPosition()), (int) zombie.getFollowRange()).forEach(pos -> {
                var be = level.getBlockEntity(pos);
                if (be instanceof ZenBeaconBlockEntity beacon && beacon.isAttackable()) {
                    zenBeacon = beacon;
                    zombie.setBeaconPos(pos);
                }
            });
        }
    }
}
