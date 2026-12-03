package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class PlantBodyRotation extends BodyRotationControl {
    protected final AbstractPlant plant;
    protected static final float MAX_ROTATE = 75;
    protected int rotationTickCounter;
    protected float prevRenderYawHead;
    protected boolean rotateHead = true;

    public PlantBodyRotation(AbstractPlant mob) {
        super(mob);
        plant = mob;
    }

    public static void setRotateHead(AbstractPlant plant, boolean b) {
    }

    @Override
    public void clientTick() {
        if (hasMoved()) {
            plant.yBodyRot = plant.getYRot();
            if (plant.rotateHeadTowardsMovement())
                rotateHeadIfNecessary();
            prevRenderYawHead = plant.yHeadRot;
            rotationTickCounter = 0;
        } else {
            if (noMobPassengers()) {
                if (Math.abs(plant.yHeadRot - prevRenderYawHead) > 15.0F) {
                    rotationTickCounter = 0;
                    prevRenderYawHead = plant.yHeadRot;
                    if (plant.rotateHeadTowardsMovement())
                        rotateBodyIfNecessary();
                } else {
                    float limit = MAX_ROTATE;
                    ++rotationTickCounter;
                    int speed = 10;
                    if (rotationTickCounter > speed) {
                        limit = Math.max(1 - (rotationTickCounter - speed) / (float) speed, 0) * MAX_ROTATE;
                    }
                    float approachRot = approach(plant.yHeadRot, plant.yBodyRot, limit);// https://gist.github.com/TheGreyGhost/b5ea2acd1c651a2d6350#file-gistfile1-txt-L60
                    float approachRot1 = approachDelta(plant.yHeadRot, plant.yBodyRot, limit);
                    plant.yBodyRot = approachRot;
//                    plant.updateBodyRotationAnimation(approachRot1);
                    plant.bodyRotation.update(approachRot1, 1);
                }
            }
        }
    }

    protected void rotateBodyIfNecessary() {
        plant.yBodyRot = Mth.rotateIfNecessary(plant.yBodyRot, plant.yHeadRot, (float) plant.getMaxHeadYRot());
//        if (!mob.walkAnimation.isMoving()) mob.bodyRotation.update(0.05F, 0.25F);
//        float f = degreesDifference(mob.yBodyRot, pActualRotation);
//        if (!mob.walkAnimation.isMoving()) mob.bodyRotation.update(0.05F, 0.25F);
        if (!plant.walkAnimation.isMoving()) plant.updateBodyRotationAnimation(0.5F);
    }

    protected void rotateHeadIfNecessary() {
        plant.yHeadRot = Mth.rotateIfNecessary(plant.yHeadRot, plant.yBodyRot, (float) plant.getMaxHeadYRot());
    }

    protected boolean noMobPassengers() {
        return plant.getPassengers().isEmpty() || !(plant.getPassengers().get(0) instanceof Mob);
    }

    protected boolean hasMoved() {
        double d0 = plant.getX() - plant.xo;
        double d1 = plant.getZ() - plant.zo;
        return d0 * d0 + d1 * d1 > (double) 2.5000003E-7F;
    }

    public float approach(float target, float current, float limit) {
        float delta = Mth.wrapDegrees(current - target);
        if (delta < -limit) {
            delta = -limit;
        } else if (delta >= limit) {
            delta = limit;
        }
        return target + delta * 0.55F;
    }

    public float approachDelta(float target, float current, float limit) {
        float delta = Mth.wrapDegrees(current - target);
        if (delta < -limit) {
            delta = -limit;
        } else if (delta >= limit) {
            delta = limit;
        }
        return delta;
    }
}