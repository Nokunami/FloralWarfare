package nokunami.floral_warfare.common.entity.ai.goal;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.ai.IBlockTargeting;
import nokunami.floral_warfare.api.common.block.IAttackableBlock;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;

import javax.annotation.Nullable;

public abstract class NearestTargetableBlockGoal<T extends Mob & IBlockTargeting, M extends BlockEntity & IAttackableBlock> extends BlockEntityTargetGoal<T, M> {
//    private final R plant;
//    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity cachedTarget;
    protected TargetGoalConfig<T> goalConfig;
    /** This filter is applied to the EntityInteractIds search. Only matching entities will be targeted. */
    protected TargetingConditions targetConditions;
    protected double horizontalDistance;
    protected double verticalDistance;
    protected TargetPriority priority;
    int tick;

    public NearestTargetableBlockGoal(T mob, boolean mustSeeTarget, boolean mustReachTarget) {
        super(mob, mustSeeTarget, mustReachTarget);
        randomInterval = 40;
    }

    @Override
    public boolean canUse() {
        if (randomInterval > 0 && mob.getRandom().nextInt(randomInterval) != 0)
            return false;
        else {
            findTarget();
            return cachedTarget != null;
        }
    }

    protected AABB getTargetSearchArea() {
        return mob.getBoundingBox().inflate(horizontalDistance, verticalDistance, horizontalDistance);
    }

    protected void findTarget() {
//        if (targetType != Player.class && targetType != ServerPlayer.class)
//            setTarget(mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(),
//                    entity -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
//        else setTarget(mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));

        var level = mob.level();

//        getAllNearby(level, typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI), SectionPos.of(mob.blockPosition()), (int) mob.getFollowRange()).forEach(pos -> {
//            var be = level.getBlockEntity(pos);
//            if (be instanceof ZenBeaconBlockEntity beacon && beacon.isAttackable()) {
//                zenBeacon = beacon;
//                zombie.setBeaconPos(pos);
//            }
//        });
    }
}