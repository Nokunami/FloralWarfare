package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public class PlantDefendAttackGoal extends NearestAttackableTargetGoal<Mob> {
    private final AbstractPlant mob;
    private final double verticalRange;

    public PlantDefendAttackGoal(AbstractPlant plant) {
        this(plant, true, 4);
    }

    public PlantDefendAttackGoal(AbstractPlant plant, double verticalRange) {
        this(plant, true, verticalRange);
    }

    public PlantDefendAttackGoal(AbstractPlant plant, boolean mustSee) {
        this(plant, mustSee, 4);
    }

    public PlantDefendAttackGoal(AbstractPlant plant, boolean mustSee, double verticalRange) {
        super(plant, Mob.class, mustSee, (entity) -> MobUtil.isSeenAsEnemy(plant, entity));
        this.mob = plant;
        this.verticalRange = verticalRange;
    }

    public boolean canUse() {
        return !mob.isPlantSleeping() && mob.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return !mob.isPlantSleeping() && super.canContinueToUse();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    protected @NotNull AABB getTargetSearchArea(double pTargetDistance) {
        return this.mob.getBoundingBox().inflate(pTargetDistance, verticalRange, pTargetDistance);
    }

    @Override
    public void tick() {
        super.tick();
//        List<Mob> list = mob.level().getEntitiesOfClass(Mob.class, mob.getBoundingBox().inflate(16, 8, 16), c -> c.getTarget() == mob);
//        for (Mob target : list)
//            if (list.size() > 1) {
//                double distance = target.distanceToSqr(mob);
//                if (this.target != null && this.target.distanceToSqr(mob) > distance)
//                    mob.setTarget(target);
//            }
    }
}