package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.plantTypes.IHealerPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.function.Predicate;

public class HealerSeekGoal<T extends LivingEntity, M extends BasePlant & IHealerPlant> extends TargetGoal {
    private static final int DEFAULT_RANDOM_INTERVAL = 10;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity target;
    /** This filter is applied to the Entity search. Only matching entities will be targeted. */
    protected TargetingConditions targetConditions;
    private final M mob;
    private final double verticalRange;

//    public HealerSeekGoal(AbstractPlant plant) {
//        this(plant, true, 4);
//    }
//
//    public HealerSeekGoal(AbstractPlant plant, double verticalRange) {
//        this(plant, true, verticalRange);
//    }
//
//    public HealerSeekGoal(AbstractPlant plant, boolean mustSee) {
//        this(plant, mustSee, 4);
//    }
//
//    public HealerSeekGoal(AbstractPlant plant, boolean mustSee, double range) {
//        super(plant, Mob.class, mustSee, (entity) -> MobUtil.isSeenAsEnemy(plant, entity));
//        mob = plant;
//        verticalRange = range;
//    }
    public HealerSeekGoal(M plant, Class<T> type, boolean mustSee, Predicate<LivingEntity> predicate) {
    this(plant, type, 10, mustSee, false, 4, predicate);
    }

    public HealerSeekGoal(M plant, Class<T> type, boolean mustSee, double range, Predicate<LivingEntity> predicate) {
        this(plant, type, 10, mustSee, false, range, predicate);
    }

    public HealerSeekGoal(M plant, Class<T> type, boolean pMustSee, boolean pMustReach, Predicate<LivingEntity> predicate) {
        this(plant, type, 10, pMustSee, pMustReach, 4, predicate);
    }

    public HealerSeekGoal(M plant, Class<T> type, int interval, boolean mustSee, boolean mustReach, double range, Predicate<LivingEntity> predicate) {
        super(plant, mustSee, mustReach);
        mob = plant;
        targetType = type;
        randomInterval = reducedTickDelay(interval);
        verticalRange = range;
        setFlags(EnumSet.of(Goal.Flag.TARGET));
        targetConditions = TargetingConditions.forNonCombat().selector(predicate);
    }

    public boolean canUse() {
        if (mob.canPerformActions() && !mob.isHealingPaused()) {
            if (randomInterval > 0 && mob.getRandom().nextInt(randomInterval) != 0) {
                return false;
            } else {
                this.findTarget();
                return this.target != null;
            }
        } else return false;
    }

    protected @NotNull AABB getTargetSearchArea(double dist) {
        return new AABB(mob.blockPosition()).inflate(dist, verticalRange, dist);
    }

    protected void findTarget() {
        if (targetType != Player.class && targetType != ServerPlayer.class) {
            target = mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(getFollowDistance()), (p_148152_) -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ());
        } else {
            target = mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ());
        }
//        target = mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(getFollowDistance()), (p_148152_) -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ());
    }

    @Override
    public void start() {
        mob.setHealingTarget(target);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity entity) { target = entity; }
}