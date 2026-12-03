package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;

public class PlantLookControl extends LookControl {
    protected boolean clampHeadRotation;

    public PlantLookControl(Mob mob) { super(mob); }

    @Override protected void clampHeadRotationToBody() {
        if (clampHeadRotation) super.clampHeadRotationToBody();
    }

    public static void setClampHeadRotation(Mob mob, boolean clamp) {
        if (mob.getLookControl() instanceof PlantLookControl plantLookControl)
            plantLookControl.clampHeadRotation = clamp;
    }
}