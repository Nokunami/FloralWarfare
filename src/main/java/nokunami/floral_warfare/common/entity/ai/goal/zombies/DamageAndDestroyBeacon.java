package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;

import java.util.EnumSet;

public class DamageAndDestroyBeacon<T extends AbstractBrainMuncher> extends Goal {
    T zombie;

    public DamageAndDestroyBeacon(T abstractZombie) {
        zombie = abstractZombie;
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override public boolean canUse() { return zombie.isAlive() && zombie.getTarget() == null; }

    @Override
    public void stop() {
        zombie.setActTick(zombie.getDefaultActTick());
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        var level = zombie.level();
        if (zombie.getBeaconPos().isPresent()) {
            var pos = zombie.getBeaconPos().get();
            var zenBeacon = level.getBlockEntity(pos);
            double d0 = getPerceivedDistanceForMelee(pos);
            double d1 = getMeleeAttackReferencePosition();

            if (zenBeacon instanceof ZenBeaconBlockEntity zen && zen.isAttackable()) {
                if (d0 <= d1) {
                    zombie.setActTick((float) (zombie.getActTick() - zombie.getActionSpeed()));
                    if (zombie.getActTick() <= 0) {
                        zombie.broadcastAnimEvent(1, false);
                        zombie.setActTick(zombie.getDefaultActTick());
                        zen.hurtBeacon((float) zombie.getAttackDamage());
                    }
                }
            }
        }
    }

    public double getPerceivedDistanceForMelee(BlockPos pos) {
        return zombie.distanceToSqr(pos.getX(), pos.getY(), pos.getZ());
    }

    public double getMeleeAttackReferencePosition() {
        var level = zombie.level();
        if (zombie.getBeaconPos().isPresent()) {
            var pos = zombie.getBeaconPos().get();
            var bbzb = level.getBlockState(pos).getCollisionShape(level, pos).bounds().getXsize();
            return zombie.getBbWidth() * 2 * zombie.getBbWidth() * 2 + bbzb * 2;
        }
        return 0;
    }

    public double getMeleeAttackRangeSqr(LivingEntity pEntity) {
        return (zombie.getBbWidth() * 2.0F * zombie.getBbWidth() * 2.0F + pEntity.getBbWidth());
    }
}