package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.function.Function;
import java.util.function.Predicate;

public class MoveGoalProperties<T extends Mob> {
    private double strafeDist = 8;
    private boolean moveTowardsTarget = true;
    private boolean maintainDistance = true;
    private Predicate<T> canUseGoal = mob -> true;
    private Function<T, LivingEntity> targetFunction = Mob::getTarget;

    public static MoveGoalProperties<AbstractPlant> defaultPlant() { return defaultPlant(0); }
    public static MoveGoalProperties<AbstractPlant> defaultPlant(int strafeDist) {
        return new MoveGoalProperties<AbstractPlant>()
                .goalProperties(mob -> !(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions())
                .setStrafe(strafeDist, true, true);
    }

    public static MoveGoalProperties<AbstractBrainMuncher> defaultZombie(int strafeDist) {
        return new MoveGoalProperties<AbstractBrainMuncher>()
                .goalProperties(LivingEntity::isAlive)
                .setStrafe(strafeDist, true, true);
    }

    public double strafeDist() { return strafeDist; }
    public boolean closeDistance() { return moveTowardsTarget; }
    public boolean maintainDistance() { return maintainDistance; }
    public Predicate<T> getCanUseGoal() { return canUseGoal; }
    public Function<T, LivingEntity> getTargetFunction() { return targetFunction; }

    /**
     * @param dist sets the distance to either strafe or maintain.
     * @param moveTowardsIfTooFar wether to move towards target.
     * @param strafeIfTooClose wether to strafe away from target.
     */
    public MoveGoalProperties<T> setStrafe(double dist, boolean moveTowardsIfTooFar, boolean strafeIfTooClose) {
        strafeDist = dist;
        moveTowardsTarget = moveTowardsIfTooFar;
        maintainDistance = strafeIfTooClose;
        return this;
    }

    /**
     * @param dist sets the distance to either strafe or maintain.
     */
    public MoveGoalProperties<T> setStrafe(double dist) {
        strafeDist = dist;
        moveTowardsTarget = true;
        maintainDistance = true;
        return this;
    }

    public MoveGoalProperties<T> goalProperties(Predicate<T> predicate) {
        canUseGoal = predicate; return this;
    }

    public MoveGoalProperties<T> targetFunction(Function<T, LivingEntity> function) {
        targetFunction = function; return this;
    }
}