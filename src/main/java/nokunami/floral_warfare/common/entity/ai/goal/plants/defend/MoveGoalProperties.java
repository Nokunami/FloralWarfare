package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.Mob;

import java.util.function.Predicate;

public class MoveGoalProperties {
    private double strafeDist = 8;
    private boolean moveTowardsTarget;
    private boolean maintainDistance;
    private Predicate<Mob> canUseGoal;

    public double strafeDist() { return strafeDist; }
    public boolean closeDistance() { return moveTowardsTarget; }
    public boolean maintainDistance() { return maintainDistance; }
    public Predicate<Mob> getCanUseGoal() { return canUseGoal; }

    public MoveGoalProperties setStrafeDistance(double dist) {
        strafeDist = dist;
        return this;
    }
    public MoveGoalProperties shouldCloseDistance(boolean closeDistance) {
        moveTowardsTarget = closeDistance;
        return this;
    }
    public MoveGoalProperties shouldMaintainDistance(boolean maintainDist) {
        maintainDistance = maintainDist;
        return this;
    }
    public MoveGoalProperties goalProperties(Predicate<Mob> predicate) {
        canUseGoal = predicate;
        return this;
    }
}
