package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

public enum TargetPriority {
    CLOSEST_TARGET, CLOSEST_ANY, FURTHEST_TARGET, FURTHEST_ANY, NONE
    ;

    public boolean isClosest() { return this == CLOSEST_TARGET || this ==  CLOSEST_ANY; }
    public boolean isFurthest() { return this == FURTHEST_TARGET || this ==  FURTHEST_ANY; }
    public boolean any() { return this == CLOSEST_ANY || this == FURTHEST_ANY; }
    public boolean target() { return this == CLOSEST_TARGET || this == FURTHEST_TARGET; }
    public boolean isNone() { return this == NONE; }
}