package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

import static net.minecraft.util.Mth.clamp;
import static net.minecraft.util.Mth.degreesDifference;

public class PlantPartBodyRotation extends PlantBodyRotation {

    public PlantPartBodyRotation(PlantPartEntity mob) { super(mob); }

    public Entity getParent() { return ((PlantPartEntity) plant).getParent(); }

    @Override
    public void clientTick() {
        if (plant instanceof PlantPartEntity) {
            var parent = getParent();
            if (parent instanceof LivingEntity entity) {
                if (hasMoved()) {
                    plant.yBodyRot = entity.getYRot();
                    rotateHeadIfNecessary();
                    prevRenderYawHead = plant.yHeadRot;
                    rotationTickCounter = 0;
                } else {
                    if (noMobPassengers()) {
                        if (Math.abs(plant.yHeadRot - prevRenderYawHead) > 15.0F) {
                            rotationTickCounter = 0;
                            prevRenderYawHead = plant.yHeadRot;
                            rotateBodyIfNecessary();
                        } else {
                            float limit = MAX_ROTATE;
                            ++rotationTickCounter;
                            int speed = 10;
                            if (rotationTickCounter > speed) {
                                limit = Math.max(1 - (rotationTickCounter - speed) / (float) speed, 0) * MAX_ROTATE;
                            }
                            plant.yBodyRot = approach(plant.yHeadRot, entity.yBodyRot, limit);// https://gist.github.com/TheGreyGhost/b5ea2acd1c651a2d6350#file-gistfile1-txt-L60
                        }
                    }
                }
            }
        }
    }

    protected void rotateBodyIfNecessary() {
        if (plant instanceof PlantPartEntity) {
            var parent = getParent();
            if (parent instanceof LivingEntity entity) {
                plant.yBodyRot = Mth.rotateIfNecessary(entity.yBodyRot, plant.yHeadRot, (float) plant.getMaxHeadYRot());
            }
        }
    }

    protected void rotateHeadIfNecessary() {
        if (plant instanceof PlantPartEntity) {
            var parent = getParent();
            if (parent instanceof LivingEntity entity) {
                plant.yHeadRot = Mth.rotateIfNecessary(plant.yHeadRot, entity.yBodyRot, (float) plant.getMaxHeadYRot());
            }
        }
    }

    public float rotateIfNecessary(float rotationToAdjust, float pActualRotation, float positiveMaxDif, float negativeMaxDif) {
        float f = degreesDifference(rotationToAdjust, pActualRotation);
        float f1 = clamp(f, negativeMaxDif, positiveMaxDif);
        return pActualRotation - f1;
    }
}
