package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;

public class PlantSitGoal extends Goal {
    private final AbstractPlant plant;

    public PlantSitGoal(AbstractPlant abstractPlant) {
        this.plant = abstractPlant;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
    }

    public boolean canContinueToUse() { return this.plant.isOrderedToSit(); }

    public boolean canUse() {
        if (!plant.isTamed() || plant.isInWaterOrBubble() || !plant.onGround()) {
            return false;
        } else {
            LivingEntity livingentity = this.plant.getOwner();
            if (livingentity == null) {
                return true;
            } else {
                return (!(this.plant.distanceToSqr(livingentity) < 144.0D) || livingentity.getLastHurtByMob() == null) && this.plant.isOrderedToSit();
            }
        }
    }

    public void start() {
        plant.getNavigation().stop();
        plant.setOrderedToSit(true);
        plant.setJumping(false);
    }

    public void stop() {
        plant.setOrderedToSit(false);
        plant.setJumping(false);
    }
}