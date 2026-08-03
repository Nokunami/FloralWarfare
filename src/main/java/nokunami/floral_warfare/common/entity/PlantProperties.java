package nokunami.floral_warfare.common.entity;

import nokunami.floral_warfare.common.config.PlantPropertiesConfig;

public class PlantProperties {
    private int sunCost = 0;
    private int packetCooldown = 0;
    private int maxLevel = 0;
    private boolean canMove = true;
    private boolean canSprint = true;

    private boolean visuallyShake = true;
    private int defaultSleepDelay = 20;
    private int spawnAnimDuration = 20;
    private int sitAnimDuration = 15;
    private int hideAnimDuration = 20;

    public int sunCost() { return sunCost; }
    public int packetCooldown() { return packetCooldown; }
    public int maxLevel() { return maxLevel; }
    public boolean isAbleToMove() { return canMove; }
    public boolean isAbleToSprint() { return canSprint; }

    public boolean canVisuallyShake() { return visuallyShake; }
    public int defaultSleepDelay() { return defaultSleepDelay; }
    public int spawnAnimDuration() { return spawnAnimDuration; }
    public int sitAnimDuration() { return sitAnimDuration; }
    public int hideAnimDuration() { return hideAnimDuration; }

    public PlantProperties setWithConfig(PlantPropertiesConfig section) {
        sunCost = section.sunCost();
        packetCooldown = section.packetCooldown();
        maxLevel = section.maxLevel();
        canMove = section.canMove();
        canSprint = section.canSprint();
        return this;
    }

    public PlantProperties packet(int cost, int cooldown) {
        sunCost = cost;
        packetCooldown = cooldown;
        return this;
    }
    public PlantProperties maxLevel(int level) {
        maxLevel = level;
        return this;
    }
    public PlantProperties canMove(boolean b) { return canMove(b, b); }
    public PlantProperties canMove(boolean move, boolean sprint) {
        canMove = move;
        canSprint = sprint;
        return this;
    }
    public PlantProperties visuallyShake(boolean shake) {
        visuallyShake = shake; return this;
    }
    public PlantProperties defaultSleepDelay(int defaultDelay) {
        defaultSleepDelay = defaultDelay; return this;
    }
    public PlantProperties spawnAnimDuration(int duration) {
        spawnAnimDuration = duration; return this;
    }
    public PlantProperties sitAnimDuration(int duration) {
        sitAnimDuration = duration; return this;
    }
    public PlantProperties hideAnimDuration(int duration) {
        hideAnimDuration = duration; return this;
    }
}