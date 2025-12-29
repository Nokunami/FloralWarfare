package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

public class PlantDefendAttackGoal extends NearestAttackableTargetGoal<LivingEntity> {
    BasePlant mob;
    private final double verticalRange;

    public PlantDefendAttackGoal(BasePlant plant) {
        this(plant, true, 4);
    }

    public PlantDefendAttackGoal(BasePlant plant, double verticalRange) {
        this(plant, true, verticalRange);
    }

    public PlantDefendAttackGoal(BasePlant plant, boolean mustSee) {
        this(plant, mustSee, 4);
    }

    public PlantDefendAttackGoal(BasePlant plant, boolean mustSee, double range) {
        this(plant, mustSee, range, (entity) -> MobUtil.isSeenAsEnemy(plant, entity));
    }

    public PlantDefendAttackGoal(BasePlant plant, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(plant, mustSee, 4, predicate);
    }

    public PlantDefendAttackGoal(BasePlant plant, boolean mustSee, double range, Predicate<LivingEntity> predicate) {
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
}