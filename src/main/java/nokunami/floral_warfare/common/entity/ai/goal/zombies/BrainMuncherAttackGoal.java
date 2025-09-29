package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;

public class BrainMuncherAttackGoal extends MeleeAttackGoal {
    public AbstractBrainMuncher zombie;

    public BrainMuncherAttackGoal(AbstractBrainMuncher zombie, double speed, boolean mustSee) {
        super(zombie, speed, mustSee);
        this.zombie = zombie;
    }

    @Override
    public void start() {
        super.start();
    }

    @Override
    public void stop() {
        super.stop();
    }

    @Override
    public void tick() {
        super.tick();
    }
}
