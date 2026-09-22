package nokunami.floral_warfare.common.entity.zombies;

import net.minecraft.world.entity.EntityDimensions;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.config.common.PlantInfoConfigSet;

import javax.annotation.Nullable;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class ZombieInfo {
//    private int sunCost = 0;
//    private int packetCooldown = 0;
//    private int maxLevel = 0;
    private boolean canMove = true;
    private boolean canSprint = true;

    private boolean visuallyShake = true;
    private int spawnAnimDuration = 20;
    private EntityDimensions babyBb = null;
    private int deathTicks = 20;
    private float eyeHeight = 0.85F;

//    public int sunCost() { return sunCost; }
//    public int packetCooldown() { return packetCooldown; }
//    public int maxLevel() { return maxLevel; }
    public boolean isAbleToMove() { return canMove; }
    public boolean isAbleToSprint() { return canSprint; }

    public boolean canVisuallyShake() { return visuallyShake; }
    public int spawnAnimDuration() { return spawnAnimDuration; }
    public @Nullable EntityDimensions getBabyBoundingBox() { return babyBb; }
    public int deathTicks() { return deathTicks; }
    public float eyeHeight() { return eyeHeight; }

    public ZombieInfo setWithConfig(PlantInfoConfigSet section) {
//        sunCost = section.sunCost.get();
//        packetCooldown = section.packetCooldown.get();
//        maxLevel = section.maxLevel.get();
        canMove = section.canMove.get();
        canSprint = section.canSprint.get();
        return this;
    }

//    public ZombieInfo packet(int cost, int cooldown) { sunCost = cost; packetCooldown = cooldown; return this; }
//    public ZombieInfo maxLevel(int level) { maxLevel = level; return this; }
    public ZombieInfo canMove(boolean b) { return canMove(b, b); }
    public ZombieInfo canMove(boolean move, boolean sprint) { canMove = move; canSprint = sprint; return this; }

    public ZombieInfo visuallyShake(boolean shake) { visuallyShake = shake; return this; }
    public ZombieInfo spawnAnimDuration(int duration) { spawnAnimDuration = duration; return this; }

    public ZombieInfo babyBb(EntityDimensions dimensions) { babyBb = dimensions; return this; }
    public ZombieInfo deathTicks(int ticks) { deathTicks = ticks; return this; }
    public ZombieInfo eyeHeight(double height) { eyeHeight = (float) height; return this; }
}