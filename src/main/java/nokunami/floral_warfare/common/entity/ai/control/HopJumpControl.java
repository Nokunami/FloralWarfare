package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.world.entity.ai.control.JumpControl;
import nokunami.floral_warfare.api.IHopNavigation;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class HopJumpControl<T extends BasePlant & IHopNavigation> extends JumpControl {
    private final T plant;
    private boolean canJump;

    public HopJumpControl(T mob) {
        super(mob);
        plant = mob;
    }

    public boolean wantJump() {
        return jump;
    }

    public boolean canJump() {
        return canJump;
    }

    public void setCanJump(boolean pCanJump) {
        canJump = pCanJump;
    }

    /**
     * Called to actually make the entity jump if isJumping is true.
     */
    public void tick() {
        if (jump) {
            plant.startJumping();
            this.jump = false;
        }
    }
}
