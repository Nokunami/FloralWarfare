package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class FollowOwnerVehicleGoal extends Goal {
    AbstractPlant plant;
    Entity owner;
    Entity vehicle;

    public FollowOwnerVehicleGoal(AbstractPlant abstractPlant) {
        plant = abstractPlant;
    }

    @Override public boolean canUse() {
        if (plant.isTamed() && plant.canPerformActions() && plant.isAbleToMove() && plant.getOwner() != null) {
            owner = plant.getOwner();
            if (owner.getVehicle() != null) {
                vehicle = owner.getVehicle();
                return !unableToMove();
            }
        }
        return false;
    }

    private boolean unableToMove() { return plant.isOrderedToSit() || plant.isPlantSleeping() || plant.isPassenger() || plant.isLeashed() || !plant.isAbleToMove(); }

    @Override
    public void start() {
        if (owner.getVehicle() != null && plant.getVehicle() == null && plant.distanceTo(vehicle) > Mth.square(0.5)) plant.getNavigation().moveTo(vehicle, 1);
        else if (vehicle != null) {
            if (plant.distanceTo(vehicle) < Mth.square(1)) plant.getJumpControl().jump();
            if (plant.distanceTo(vehicle) < Mth.square(0.75)) plant.startRiding(vehicle);
        }
    }

    @Override public void stop() { plant.stopRiding(); }
}
