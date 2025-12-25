package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class PlantNearestAttackGoal extends NearestAttackableTargetGoal<Mob> {
    private final BasePlant mob;

    public PlantNearestAttackGoal(BasePlant plant) {
        super(plant, Mob.class, true, (entity) -> entity instanceof Enemy && !(entity instanceof BasePlant));
        this.mob = plant;
    }

    public boolean canUse() {
        return !mob.isPlantSleeping() && mob.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return !mob.isPlantSleeping() && super.canContinueToUse();
    }
}