package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

/**
 * Based on @lgh877's codes:<a href="https://github.com/lgh877/CrimsonStevesMoreMobs/blob/57b2dda1f29392d516fcdd1deaec3a2e77b76369/src/main/java/net/mcreator/crimson_steves_mobs/SmartBodyHelper2.java">link</a>
 */
public class SmoothBodyControl extends BodyRotationControl {
    private final BasePlant mob;
    private static final float MAX_ROTATE = 75;
    private int rotationTickCounter;
//    private static final int HISTORY_SIZE = 10;
    private float prevRenderYawHead;
//    private final double[] histPosX = new double[HISTORY_SIZE];
//    private final double[] histPosZ = new double[HISTORY_SIZE];

    public SmoothBodyControl(BasePlant mob) {
        super(mob);
        this.mob = mob;
    }

    @Override
    public void clientTick() {
//        for (int i = histPosX.length - 1; i > 0; i--) {
//            histPosX[i] = histPosX[i - 1];
//            histPosZ[i] = histPosZ[i - 1];
//        }
        if (hasMoved()) {
            mob.yBodyRot = mob.getYRot();
            rotateHeadIfNecessary();
            prevRenderYawHead = mob.yHeadRot;
            rotationTickCounter = 0;
        } else {
            if (noMobPassengers()) {
                if (Math.abs(mob.yHeadRot - prevRenderYawHead) > 15.0F) {
                    rotationTickCounter = 0;
                    prevRenderYawHead = mob.yHeadRot;
                    rotateBodyIfNecessary();
                } else {
                    float limit = MAX_ROTATE;
                    ++rotationTickCounter;
                    final int speed = 10;
                    if (rotationTickCounter > speed) {
                        limit = Math.max(1 - (rotationTickCounter - speed) / (float) speed, 0) * MAX_ROTATE;
                    }
                    mob.yBodyRot = approach(mob.yHeadRot, mob.yBodyRot, limit);// https://gist.github.com/TheGreyGhost/b5ea2acd1c651a2d6350#file-gistfile1-txt-L60
                }
            }
        }
        super.clientTick();
    }

    private void rotateBodyIfNecessary() {
        mob.yBodyRot = Mth.rotateIfNecessary(mob.yBodyRot, mob.yHeadRot, (float) mob.getMaxHeadYRot());
//        if (!mob.walkAnimation.isMoving()) mob.bodyRotation.update(0.05F, 0.25F);
//        float f = degreesDifference(mob.yBodyRot, pActualRotation);
//        if (!mob.walkAnimation.isMoving()) mob.bodyRotation.update(0.05F, 0.25F);
        if (!mob.walkAnimation.isMoving()) mob.updateBodyRotationAnimation(0.5F);
    }

    private void rotateHeadIfNecessary() {
        mob.yHeadRot = Mth.rotateIfNecessary(mob.yHeadRot, mob.yBodyRot, (float) mob.getMaxHeadYRot());
//        mob.walkAnimation.update(2.5F, 0.5F);
    }

    private boolean noMobPassengers() {
        return mob.getPassengers().isEmpty() || !(mob.getPassengers().get(0) instanceof Mob);
    }

    private boolean hasMoved() {
        double d0 = mob.getX() - mob.xo;
        double d1 = mob.getZ() - mob.zo;
        return d0 * d0 + d1 * d1 > (double) 2.5000003E-7F;
    }

    public static float approach(float target, float current, float limit) {
        float delta = Mth.wrapDegrees(current - target);
        if (delta < -limit) {
            delta = -limit;
        } else if (delta >= limit) {
            delta = limit;
        }
        return target + delta * 0.55F;
    }
}