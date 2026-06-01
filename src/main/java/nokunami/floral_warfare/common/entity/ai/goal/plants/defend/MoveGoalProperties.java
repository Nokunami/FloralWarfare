package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

public class MoveGoalProperties {
    private double strafeDist = 8;
    private boolean moveTowardsTarget;
    private boolean maintainDistance;

    public double strafeDist() { return strafeDist; }
    public boolean closeDistance() { return moveTowardsTarget; }
    public boolean maintainDistance() { return maintainDistance; }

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

    enum MoveType {
        CLOSE, MAINTAIN
    }
}
