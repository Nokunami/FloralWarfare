package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityDimensions;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantMoveGoalProperties;
import nokunami.floral_warfare.config.common.PlantInfoConfigSet;

import javax.annotation.Nullable;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;

public class PlantInfo {
    private int sunCost = 0;
    private int packetCooldown = 0;
    private int maxLevel = 0;
    private boolean canMove = true;
    private boolean canSprint = true;
    private int frostWalker = 0;

    private boolean visuallyShake = true;
    private int defaultSleepDelay = 20;
    private int spawnAnimDuration = 20;
    private int sitAnimDuration = 15;
    private int hideAnimDuration = 20;
    private Function<AbstractPlant, PlantPose> defaultPose = plant -> plant.isPlantSleeping() ? PlantPose.SLEEP : plant.isOrderedToSit() ? PlantPose.SIT : PlantPose.STAND;
    private BiPredicate<AbstractPlant, PlantPose> canSwitchToPose = (plant, pose) -> {
        if (plant instanceof IHidablePlant hide && hide.getHidingCap().isHiding())
            return !pose.isSit();
        return true;
    };
    private int defaultAge = 0;
    private int defaultMaxAge = 6000;
    private int defaultGrowthStage = 0;
    private int finalGrowthStage = 5;
    private EntityDimensions babyBb = null;
    private float sittingHeight = 1;
    private int deathTicks = 20;
    private float eyeHeight = 0.85F;
    private PlantMoveGoalProperties moveGoalProperties = new PlantMoveGoalProperties(defaultPlant(8));

    public int sunCost() { return sunCost; }
    public int packetCooldown() { return packetCooldown; }
    public int maxLevel() { return maxLevel; }
    public boolean isAbleToMove() { return canMove; }
    public boolean isAbleToSprint() { return canSprint; }
    public int frostWalker() { return frostWalker; }

    public boolean canVisuallyShake() { return visuallyShake; }
    public int defaultSleepDelay() { return defaultSleepDelay; }
    public int spawnAnimDuration() { return spawnAnimDuration; }
    public int sitAnimDuration() { return sitAnimDuration; }
    public int hideAnimDuration() { return hideAnimDuration; }
    public PlantPose getDefaultPose(AbstractPlant plant) { return defaultPose.apply(plant); }
    public boolean canSwitchPose(AbstractPlant plant, PlantPose pose) { return canSwitchToPose.test(plant, pose); }
    public int defaultAge() { return defaultAge; }
    public int defaultMaxAge() { return defaultMaxAge; }
    public int defaultGrowthStage() { return defaultGrowthStage; }
    public int finalGrowthStage() { return finalGrowthStage; }
    public @Nullable EntityDimensions getBabyBoundingBox() { return babyBb; }
    public float sittingHeight() { return sittingHeight; }
    public int deathTicks() { return deathTicks; }
    public float eyeHeight() { return eyeHeight; }
    public PlantMoveGoalProperties moveGoalProperties() { return moveGoalProperties; }

    public PlantInfo setWithConfig(PlantInfoConfigSet section) {
        sunCost = section.sunCost.get();
        packetCooldown = section.packetCooldown.get();
        maxLevel = section.maxLevel.get();
        canMove = section.canMove.get();
        canSprint = section.canSprint.get();
        frostWalker = section.frostWalker.get();
        return this;
    }

    public PlantInfo packet(int cost, int cooldown) { sunCost = cost; packetCooldown = cooldown; return this; }
    public PlantInfo maxLevel(int level) { maxLevel = level; return this; }
    public PlantInfo canMove(boolean b) { return canMove(b, b); }
    public PlantInfo canMove(boolean move, boolean sprint) { canMove = move; canSprint = sprint; return this; }
    public PlantInfo frostWalker(int level) { frostWalker = level; return this; }

    public PlantInfo visuallyShake(boolean shake) { visuallyShake = shake; return this; }
    public PlantInfo defaultSleepDelay(int defaultDelay) { defaultSleepDelay = defaultDelay; return this; }
    public PlantInfo spawnAnimDuration(int duration) { spawnAnimDuration = duration; return this; }
    public PlantInfo sitAnimDuration(int duration) { sitAnimDuration = duration; return this; }
    public PlantInfo hideAnimDuration(int duration) { hideAnimDuration = duration; return this; }

    public PlantInfo defaultPose(Function<AbstractPlant, PlantPose> function) { defaultPose = function; return this; }
    public PlantInfo canSwitchPose(BiPredicate<AbstractPlant, PlantPose> predicate) { canSwitchToPose = predicate; return this; }

    public PlantInfo defaultAge(int age) { defaultAge = age; return this; }
    public PlantInfo defaultMaxAge(int age) { defaultMaxAge = age; return this; }
    public PlantInfo defaultGrowthStage(int stage) { defaultGrowthStage = stage; return this; }
    public PlantInfo finalGrowthStage(int stage) { finalGrowthStage = stage; return this; }

    public PlantInfo babyBb(EntityDimensions dimensions) { babyBb = dimensions; return this; }
    public PlantInfo sittingHeight(float height) { sittingHeight = height; return this; }
    public PlantInfo deathTicks(int ticks) { deathTicks = ticks; return this; }
    public PlantInfo eyeHeight(double height) { eyeHeight = (float) height; return this; }
    /**
     * @param properties Defines the plant's movement.
     */
    public PlantInfo setMoveGoalProperties(PlantMoveGoalProperties properties) { moveGoalProperties = properties; return this; }
    /**
     * Modifies existing movement properties.
     * If properties are null, consumer will be ignored.
     * @param propertiesConsumer Modifies the movement properties.
     */
    public PlantInfo modifyMoveGoalProperties(Consumer<PlantMoveGoalProperties> propertiesConsumer) {
        if (moveGoalProperties != null) propertiesConsumer.accept(moveGoalProperties);
        return this;
    }
}