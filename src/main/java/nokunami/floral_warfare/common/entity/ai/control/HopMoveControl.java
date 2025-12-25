package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.world.entity.ai.control.MoveControl;
import nokunami.floral_warfare.api.IHopNavigation;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class HopMoveControl<T extends BasePlant & IHopNavigation> extends MoveControl {
    private final T plant;
    private double nextJumpSpeed;

    public HopMoveControl(T mob) {
        super(mob);
        plant = mob;
    }

    public void tick() {
        if (plant.onGround() && !plant.isJumping() && !((HopJumpControl<?>) this.plant.getJumpControl()).wantJump()) {
            plant.setSpeedModifier(0);
        } else if (hasWanted()/* || operation == MoveControl.Operation.JUMPING*/) {
            plant.setSpeedModifier(nextJumpSpeed);
        }

        super.tick();
    }

    /**
     * Sets the speed and location to move to
     */
    public void setWantedPosition(double pX, double pY, double pZ, double pSpeed) {
        if (plant.isInWater()) pSpeed = 1.5D;
        super.setWantedPosition(pX, pY, pZ, pSpeed);
        if (pSpeed > 0.0D) nextJumpSpeed = pSpeed;
    }
}
