package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

public class PlantNearestTargetGoal extends NearestAttackableTargetGoal<LivingEntity> {
    BasePlant mob;
    private final double verticalRange;

    public PlantNearestTargetGoal(BasePlant plant) {
        this(plant, true, 4);
    }

    public PlantNearestTargetGoal(BasePlant plant, double verticalRange) {
        this(plant, true, verticalRange);
    }

    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee) {
        this(plant, mustSee, 4);
    }

    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee, double range) {
        this(plant, mustSee, range, (entity) -> MobUtil.isSeenAsEnemy(plant, entity));
    }

    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(plant, mustSee, 4, predicate);
    }

    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee, double range, Predicate<LivingEntity> predicate) {
        super(plant, LivingEntity.class, mustSee, predicate);
        mob = plant;
        verticalRange = range;
    }

    public boolean canUse() {
        return mob.canPerformActions() && mob.shouldAttackOnSight() && mob.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
//        return true;
    }

    @Override
    protected @NotNull AABB getTargetSearchArea(double dist) {
        return new AABB(mob.blockPosition()).inflate(dist, verticalRange, dist);
    }

//    @Override
//    public void tick() {
//        super.tick();
//        List<Mob> list = mob.level().getEntitiesOfClass(Mob.class, mob.getBoundingBox().inflate(16, 8, 16), c -> c.getTarget() == mob);
//        for (Mob target : list)
//            if (list.size() > 1) {
//                double distance = target.distanceToSqr(mob);
//                if (this.target != null && this.target.distanceToSqr(mob) > distance)
//                    mob.setTarget(target);
//            }
//    }
}