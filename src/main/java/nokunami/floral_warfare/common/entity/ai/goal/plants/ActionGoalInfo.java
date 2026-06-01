package nokunami.floral_warfare.common.entity.ai.goal.plants;

public class ActionGoalInfo {
    private boolean randomDelay = false;
    private double verticalOffset = 180;
    private boolean aimAtLocInstead = false;
    private double minRange;
    private double maxRange;
    private boolean aggressive = false;

    public boolean randomDelay() { return randomDelay; }
    public double verticalOffset() { return verticalOffset; }
    public boolean aimAtLocInstead() { return aimAtLocInstead; }
    public double minRange() { return minRange; }
    public double maxRange() { return maxRange; }
    public boolean aggressive() { return aggressive; }

    public ActionGoalInfo aim(boolean randomDelay, double vOffset, boolean altAim) {
        this.randomDelay = randomDelay;
        verticalOffset = vOffset;
        aimAtLocInstead = altAim;
        return this;
    }

    public ActionGoalInfo range(double range) {
        return range(range, range);
    }

    public ActionGoalInfo range(double min, double max) {
        minRange = min;
        maxRange = max;
        return this;
    }

    public ActionGoalInfo aggressive(boolean isAggressive) {
        aggressive = isAggressive;
        return this;
    }
}
