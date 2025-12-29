package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class PlantTargetSelectGoal<T extends LivingEntity> extends TargetGoal {
    private static final int DEFAULT_RANDOM_INTERVAL = 10;
    BasePlant mob;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity target;
    protected TargetingConditions targetConditions;

    public PlantTargetSelectGoal(BasePlant mob, Class<T> targetType, boolean mustSee) {
        this(mob, mustSee, false, targetType, 10, null);
    }

    public PlantTargetSelectGoal(BasePlant mob, Class<T> classType, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(mob, mustSee, false, classType, 10, predicate);
    }

    public PlantTargetSelectGoal(BasePlant mob, Class<T> classType, boolean mustSee, boolean mustReach) {
        this(mob, mustSee, mustReach, classType, 10, null);
    }

    public PlantTargetSelectGoal(BasePlant mob, boolean mustSee, boolean mustReach, Class<T> classType, int interval, @Nullable Predicate<LivingEntity> predicate) {
        super(mob, mustSee, mustReach);
        this.mob = mob;
        targetType = classType;
        randomInterval = reducedTickDelay(interval);
        setFlags(EnumSet.of(Goal.Flag.TARGET));
        targetConditions = TargetingConditions.forCombat().range(getFollowDistance()).selector(predicate);
    }

    @Override
    public boolean canUse() {
        if (mob.canPerformActions() && mob.shouldAttackOnSight()) {
            if (randomInterval > 0 && mob.getRandom().nextInt(randomInterval) != 0) {
                return false;
            } else {
                this.findTarget();
                return target != null;
            }
        } else return false;
    }

    protected AABB getTargetSearchArea(double dist) {
        return mob.getBoundingBox().inflate(dist, 4.0D, dist);
    }

    protected void findTarget() {
        if (targetType != Player.class && targetType != ServerPlayer.class) {
            target = mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(getFollowDistance()),
                    (t) -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ());
        } else {
            target = mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ());
        }
    }

    public void start() {
        mob.setTarget(target);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity entity) { target = entity; }
}
