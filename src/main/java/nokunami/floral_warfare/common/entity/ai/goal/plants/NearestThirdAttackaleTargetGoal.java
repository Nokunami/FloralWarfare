package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.targeting.TertiaryTargeting;
import nokunami.floral_warfare.common.entity.ai.goal.ThirdHeadTargetGoal;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class NearestThirdAttackaleTargetGoal<T extends LivingEntity, M extends Mob & TertiaryTargeting> extends ThirdHeadTargetGoal<M> {
    public static final int DEFAULT_RANDOM_INTERVAL = 10;
    public final Class<T> targetType;
    public final int randomInterval;
    @Nullable
    public LivingEntity thirdTarget;
    /** This filter is applied to the Entity search. Only matching entities will be targeted. */
    public TargetingConditions targetConditions;

    public NearestThirdAttackaleTargetGoal(M mob, Class<T> secondTarget, boolean mustSee) {
        this(mob, secondTarget, 10, mustSee, false, null);
    }

    public NearestThirdAttackaleTargetGoal(M mob, Class<T> secondTarget, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(mob, secondTarget, 10, mustSee, false, predicate);
    }

    public NearestThirdAttackaleTargetGoal(M mob, Class<T> secondTarget, boolean mustSee, boolean pMustReach) {
        this(mob, secondTarget, 10, mustSee, pMustReach, null);
    }

    public NearestThirdAttackaleTargetGoal(M mob, Class<T> secondTarget, int randomInterval, boolean mustSee, boolean mustReach, @Nullable Predicate<LivingEntity> predicate) {
        super(mob, mustSee, mustReach);
        this.targetType = secondTarget;
        this.randomInterval = reducedTickDelay(randomInterval);
        this.setFlags(EnumSet.of(Flag.TARGET));
        this.targetConditions = TargetingConditions.forCombat().range(this.getFollowDistance()).selector(predicate);
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        if (this.randomInterval > 0 && this.mob.getRandom().nextInt(this.randomInterval) != 0) {
            return false;
        } else {
            this.findTarget();
            return this.thirdTarget != null;
        }
    }

    protected AABB getTargetSearchArea(double targetDistance) {
        return this.mob.getBoundingBox().inflate(targetDistance, 4.0D, targetDistance);
    }

    protected void findTarget() {
        if (this.targetType != Player.class && this.targetType != ServerPlayer.class) {
            this.thirdTarget = this.mob.level().getNearestEntity(this.mob.level().getEntitiesOfClass(this.targetType, this.getTargetSearchArea(this.getFollowDistance()), (t) -> true), this.targetConditions, this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
        } else {
            this.thirdTarget = this.mob.level().getNearestPlayer(this.targetConditions, this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
        }

    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        this.mob.setTarget(this.thirdTarget);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity secondTarget) {
        this.thirdTarget = secondTarget;
    }
}