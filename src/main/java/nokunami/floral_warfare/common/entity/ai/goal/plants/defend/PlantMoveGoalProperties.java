package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.Mob;

public class PlantMoveGoalProperties {
    private double startDist = 4;
    private double stopDist = 3;
    private MoveGoalProperties<?> goalProperties;

    public <T extends Mob> PlantMoveGoalProperties(MoveGoalProperties<T> properties) { goalProperties = properties; }

    public double startDistance() { return startDist; }
    public double stopDistance() { return stopDist; }
    public MoveGoalProperties<?> getGoalProperties() { return goalProperties; }

    public PlantMoveGoalProperties setStartDistance(double distance) { startDist = distance; return this; }
    public PlantMoveGoalProperties setStopDistance(double distance) { stopDist = distance; return this; }
    public <T extends Mob> PlantMoveGoalProperties setGoalProperties(MoveGoalProperties<T> properties) {
        goalProperties = properties; return this;
    }
}