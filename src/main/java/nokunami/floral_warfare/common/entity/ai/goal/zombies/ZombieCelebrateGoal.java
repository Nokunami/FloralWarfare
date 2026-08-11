package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.GardenRaidStatus;

import java.util.EnumSet;

public class ZombieCelebrateGoal extends Goal {
    final AbstractBrainMuncher zombie;

    public ZombieCelebrateGoal(AbstractBrainMuncher mob) {
        zombie = mob;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        GardenRaid raid = this.zombie.getCurrentRaid();
        return this.zombie.isAlive() && this.zombie.getTarget() == null && raid != null && raid.getStatus(GardenRaidStatus.LOSS);
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        this.zombie.setCelebrating(true);
        super.start();
    }

    /**
     * Reset the task's internal state. Called when this task is interrupted by another one
     */
    public void stop() {
        this.zombie.setCelebrating(false);
        super.stop();
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (!this.zombie.isSilent() && this.zombie.getRandom().nextInt(this.adjustedTickDelay(100)) == 0 && zombie.getCelebrateSound() != null) {
            zombie.playSound(zombie.getCelebrateSound(), 1, zombie.getVoicePitch());
        }

        if (!this.zombie.isPassenger() && this.zombie.getRandom().nextInt(this.adjustedTickDelay(50)) == 0) {
            this.zombie.getJumpControl().jump();
        }
    }
}
