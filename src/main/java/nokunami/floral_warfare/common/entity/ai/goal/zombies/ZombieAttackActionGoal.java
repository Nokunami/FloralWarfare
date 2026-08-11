package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

public class ZombieAttackActionGoal<T extends AbstractBrainMuncher & IFWAction> extends AbstractActionGoal<T> {
    boolean attackBeacon;

    public ZombieAttackActionGoal(T actionZombie, boolean shouldAttackBeacon) {
        this(actionZombie);
        attackBeacon = shouldAttackBeacon;
    }
    public ZombieAttackActionGoal(T actionZombie) {
        super(actionZombie);
        setAggressive(true);
    }

    @Override public boolean requiresUpdateEveryTick() { return entity.isAggressive() || isActionPerformed || isAnimStarted; }

    @Override
    public void tick() {
        super.tick();
        if (getTarget() != null)
            entity.getLookControl().setLookAt(getTarget(), 30, 30);
    }

//    @Override public boolean shouldTickAction() {
//        return (getTarget() != null && isTargetWithinDistance(getTarget(), entity.getPerceivedTargetDistanceSquareForMeleeAttack(getTarget()))) || isActionPerformed;
//    }
    @Override public boolean defaultTickAction() {
        return (getTarget() != null && isTargetWithinDistance(getTarget(), entity.getPerceivedTargetDistanceSquareForMeleeAttack(getTarget()))) || isActionPerformed;
    }

    public LivingEntity getTarget() { return entity.getTarget(); }

    public boolean isTargetWithinDistance(LivingEntity target, double distance) { return distance <= getAttackReachSqr(target) * 1.5; }
    public double getAttackReachSqr(LivingEntity target) { return entity.getBbWidth() * 2 * entity.getBbWidth() * 2 + target.getBbWidth(); }

    public void attackBeacon() {
        var level = entity.level();
        if (entity.getBeaconPos().isPresent()) {
            var pos = entity.getBeaconPos().get();
            var zenBeacon = level.getBlockEntity(pos);
            double d0 = getPerceivedDistanceForMelee(pos);
            double d1 = getMeleeAttackReferencePosition();

            if (zenBeacon instanceof ZenBeaconBlockEntity zen && zen.isAttackable()) {
                if (d0 <= d1) {
//                    entity.setActTick((float) (entity.getActTick() - entity.getActionSpeed()));
                    if (entity.getActTick() <= 0) {
                        entity.broadcastAnimEvent(1, false);
                        entity.setActTick(entity.getDefaultActTick());
                        zen.hurtBlock(entity.damageSources().mobAttack(entity), (float) entity.getAttackDamage());
                    }
                }
            }
        }
    }

    public double getPerceivedDistanceForMelee(BlockPos pos) { return entity.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()); }

    public double getMeleeAttackReferencePosition() {
        var level = entity.level();
        if (entity.getBeaconPos().isPresent()) {
            var pos = entity.getBeaconPos().get();
            var bbzb = level.getBlockState(pos).getCollisionShape(level, pos).bounds().getXsize();
            return entity.getBbWidth() * 2 * entity.getBbWidth() * 2 + bbzb * 2;
        }
        return 0;
    }

    public boolean isCloseToBeacon(BlockPos pos) { return getPerceivedDistanceForMelee(pos) <= getMeleeAttackReferencePosition(); }
}