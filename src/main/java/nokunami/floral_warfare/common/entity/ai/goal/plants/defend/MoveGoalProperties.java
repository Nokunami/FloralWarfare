package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractMovementGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.function.BiPredicate;
import java.util.function.Function;

public class MoveGoalProperties<T extends Mob> {
    private double speedModifier = 1;
    private double strafeDist = 8;
    private boolean moveTowardsTarget = true;
    private boolean maintainDistance = true;
    private BiPredicate<AbstractMovementGoal<T>, T> canUseGoal = MoveGoalProperties::defaultCanUseGoal;
    private BiPredicate<AbstractMovementGoal<T>, T> continueToUseGoal = MoveGoalProperties::defaultContinueToUseGoal;
    private Function<T, LivingEntity> targetFunction = Mob::getTarget;

    public static boolean defaultCanUseGoal(AbstractMovementGoal<?> goal, Mob mob) { return goal.defaultGoalCanUse(); }
    public static boolean defaultContinueToUseGoal(AbstractMovementGoal<?> goal, Mob mob) { return mob.getMoveControl().hasWanted() && goal.getTarget() != null && goal.getCachedTarget().isAlive() && !goal.unableToMove(); }

    public static <T extends AbstractPlant> MoveGoalProperties<T> supportPlant() { return (MoveGoalProperties<T>) defaultPlant(2)
            .targetFunction(AbstractPlant::getAllyTarget); }
    public static <T extends AbstractPlant> MoveGoalProperties<T> defaultPlant() { return defaultPlant(0); }
    public static <T extends AbstractPlant> MoveGoalProperties<T> defaultPlant(double strafeDist) {
        return new MoveGoalProperties<T>()
//                .canUseGoal((goal, mob) -> !(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && goal.defaultGoalCanUse())
                .continueToUseGoal((goal, mob) -> {
                    boolean defaultCTUG = defaultContinueToUseGoal(goal, mob);
                    if (goal instanceof PlantMovementGoal<T> pmg) {
                        var owner = pmg.getOwner();
                        if (owner != null)
                            return (!(mob.distanceToSqr(owner) <= Mth.square(pmg.getStopDist())) && !(goal.getNav().isDone() || goal.unableToMove())) || defaultCTUG;
                    }
                    return defaultCTUG;
                })
                .setStrafe(strafeDist, true, true)
                ;
    }

    public static boolean tooFarFromOwner(AbstractPlant plant) {
        var owner = plant.getOwner();
        return owner != null &&  owner.distanceTo(plant) > 12;
    }

    public static <T extends AbstractBrainMuncher> MoveGoalProperties<T> defaultZombie(int strafeDist) {
        return new MoveGoalProperties<T>()
                .canUseGoal((goal, mob) -> mob.isAlive())
                .setStrafe(strafeDist, true, true);
    }

    public double speedModifier() { return speedModifier; }
    public double strafeDist() { return strafeDist; }
    public boolean closeDistance() { return moveTowardsTarget; }
    public boolean maintainDistance() { return maintainDistance; }
    public BiPredicate<AbstractMovementGoal<T>, T> getCanUseGoal() { return canUseGoal; }
    public BiPredicate<AbstractMovementGoal<T>, T> getContinueToUseGoal() { return continueToUseGoal; }
    public Function<T, LivingEntity> getTargetFunction() { return targetFunction; }

    public MoveGoalProperties<T> setSpeedModifier(double speed) {
        speedModifier = speed; return this;
    }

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

    public MoveGoalProperties<T> canUseGoal(BiPredicate<AbstractMovementGoal<T>, T> predicate) {
        canUseGoal = predicate; return this;
    }
    public MoveGoalProperties<T> continueToUseGoal(BiPredicate<AbstractMovementGoal<T>, T> predicate) {
        continueToUseGoal = predicate; return this;
    }

    public MoveGoalProperties<T> targetFunction(Function<T, LivingEntity> function) {
        targetFunction = function; return this;
    }
}