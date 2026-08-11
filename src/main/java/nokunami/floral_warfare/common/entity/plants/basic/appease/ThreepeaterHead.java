package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static java.lang.Math.atan2;
import static net.minecraft.util.Mth.clamp;
import static net.minecraft.util.Mth.degreesDifference;
import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemy;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultAttackPlantPart;

public class ThreepeaterHead extends AbstractPeaHead {

    public static ThreepeaterHead instance(Level level, Threepeater parent, int headCount) {
        var head = new ThreepeaterHead(FWEntityTypes.Plants.THREEPEATER_HEAD.get(), level);
        head.setPos(parent.position());
        head.setParent(parent);
        head.setHeadId(headCount);
        return head;
    }

    public ThreepeaterHead(EntityType<? extends AbstractPeaHead> type, Level level) { super(type, level); }

    @Override protected LookControl createLookControl() { return new ThreepeaterHeadLookControl(this); }

//    @Override protected @NotNull BodyRotationControl createBodyControl() { return new ThreepeaterHeadBodyRotation(this); }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlantPart(this)
//                .setSelectorPredicate(e -> {
//                    var parent = getParent();
//                    boolean shouldTarget = true;
//                    if (parent instanceof Mob mob && parent instanceof IMultiHeadedEntity heads) {
//                        boolean isParentTarget = mob.getTarget() == e;
//                        for (PlantPartEntity head : heads.getAllHeads()) {
//                            if (head != this)
//                                shouldTarget = head.getTarget() != e || !isParentTarget;
//                        }
//                    }
////                    return (shouldTarget || e.distanceTo(parent) < 5) && (isSeenAsEnemy(this, e) || isAngryAt(e));
//                    boolean reachable = !(parent instanceof LivingEntity livingParent) || canFaceTarget(e, livingParent);
//                    return reachable && (shouldTarget || e.distanceTo(parent) < 5) && (isSeenAsEnemy(this, e) || isAngryAt(e));
//                })
//                .setInvalidatePredicate(defaultAttackPlantPart(this).getValidateTargetPredicate()
////                        .and(e -> {
////
////                        })
//                )));
        targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlantPart(this)
                .setSelectorPredicate(e -> {
                    var parent = getParent();
                    boolean shouldTarget = true;
                    if (parent instanceof Mob mob && parent instanceof IMultiHeadedEntity heads) {
                        boolean isParentTarget = mob.getTarget() == e;
                        for (PlantPartEntity head : heads.getAllHeads()) {
                            if (head != this)
                                shouldTarget = head.getTarget() != e || !isParentTarget;
                        }
                    }
                    boolean reachable = !(parent instanceof LivingEntity livingParent) || canFaceTarget(e, livingParent);
                    return reachable && (shouldTarget || e.distanceTo(parent) < 5) && (isSeenAsEnemy(this, e) || isAngryAt(e));
                })
                .setInvalidatePredicate(newdefaultAttackPlantPart(this).getValidateTargetPredicate())));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    /** Whether this head could actually turn far enough to face the given target, given its clamp arc. */
    private boolean canFaceTarget(LivingEntity target, LivingEntity parent) {
        double dx = target.getX() - getX();
        double dz = target.getZ() - getZ();
        if (dx * dx + dz * dz < 1.0E-4) return true; // basically on top of the head, angle undefined — don't exclude

        float desiredYaw = (float) (atan2(dz, dx) * (180D / Math.PI)) - 90F;
        float[] bounds = getYawClampBounds();
        float diff = degreesDifference(desiredYaw, parent.yBodyRot);
        return diff >= -bounds[1] && diff <= bounds[0];
    }

    /** {positiveMaxDif, negativeMaxDif} for this head's side, matching clampHeadRotationToBody. */
    protected float[] getYawClampBounds() {
        boolean isLeft = getHeadId() == 0;
        float v = getMaxHeadYRot();
        float pos = isLeft ? v : Math.min(v, 15);
        float neg = isLeft ? Math.min(v, 15) : v;
        return new float[] {pos, neg};
    }

    @Override
    public void tick() {
        super.tick();
        if (getParent() != null && getParent() instanceof Threepeater pea) {
            if (!level().isClientSide()) {
//                double y = 0.45;
//                double z = 0.4;
//                double x = 0.05;
                double x = pea.getBbWidth() * 0.067;
                double y = pea.getBbHeight() * 0.5;
                double z = pea.getBbWidth() * 0.54;
                Vec3 left = new Vec3(x, y, -z).yRot((float) (-Math.toRadians(pea.yBodyRot) - Math.PI / 2));
                Vec3 right = new Vec3(x, y, z).yRot((float) (-Math.toRadians(pea.yBodyRot) - Math.PI / 2));
                if (getHeadId() == 1) {
                    offsetPos(right.x, right.y, right.z);
                } else {
                    offsetPos(left.x, left.y, left.z);
                }
            }
            yBodyRot = pea.yBodyRot;
//            setXRot(pea.xRotO);
        }
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actionPredicate(DefaultActionPredicates.attackingPlant)
                ;
    }

    @Override
    protected @NotNull Component getTypeName() {
        return Component.translatable("entity.floral_warfare.threepeater_" + (getHeadId() > 0 ? "right" : "left"));
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return new ItemStack(FWItems.PlantSeedPackets.THREEPEATER_SEED_PACKET.get());
    }

    public static class ThreepeaterHeadLookControl extends LookControl {

        public ThreepeaterHeadLookControl(Mob pMob) { super(pMob); }

        @Override
        public void tick() {
            if (resetXRotOnTick()) {
                mob.setXRot(0);
            }

            if (lookAtCooldown > 0) {
                --lookAtCooldown;
                getYRotD().ifPresent(yRot -> mob.yHeadRot = rotateTowards(mob.yHeadRot, yRot, yMaxRotSpeed));
                getXRotD().ifPresent(xRot -> mob.setXRot(rotateTowards(mob.getXRot(), xRot, xMaxRotAngle)));
            } else {
                if (mob instanceof ThreepeaterHead head && head.getParent() instanceof LivingEntity parent)
                    mob.yHeadRot = rotateTowards(mob.yHeadRot, parent.yBodyRot, 10);
            }

            clampHeadRotationToBody();
        }

        protected void clampHeadRotationToBody() {
            if (mob instanceof ThreepeaterHead head && head.getParent() instanceof LivingEntity parent) {
                boolean isLeft = head.getHeadId() == 0;
//                float v = mob.getMaxHeadYRot();
//                float pos = isLeft ? v : Math.min(v, 15);
//                float neg = isLeft ? Math.min(v, 15) : v;

//                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, pos, -neg);
                float[] bounds = head.getYawClampBounds();
                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, bounds[0], -bounds[1]);
            }
        }
        public static float rotateIfNecessary(float pRotationToAdjust, float pActualRotation, float positiveMaxDif, float negativeMaxDif) {
            float f = degreesDifference(pRotationToAdjust, pActualRotation);
            float f1 = clamp(f, negativeMaxDif, positiveMaxDif);
            return pActualRotation - f1;
        }
    }

//    public static class ThreepeaterHeadBodyRotation extends PlantBodyRotation {
//
//        public ThreepeaterHeadBodyRotation(AbstractPlant mob) {
//            super(mob);
//        }
//
//        public Entity getParent() { return ((PlantPartEntity) plant).getParent(); }
//
//        @Override
//        public void clientTick() {
//            if (plant instanceof PlantPartEntity) {
//                var parent = getParent();
//                if (parent instanceof LivingEntity entity) {
//                    if (hasMoved()) {
//                        plant.yBodyRot = entity.getYRot();
//                        rotateHeadIfNecessary();
//                        prevRenderYawHead = plant.yHeadRot;
//                        rotationTickCounter = 0;
//                    } else {
//                        if (noMobPassengers()) {
//                            if (Math.abs(plant.yHeadRot - prevRenderYawHead) > 15.0F) {
//                                rotationTickCounter = 0;
//                                prevRenderYawHead = plant.yHeadRot;
//                                rotateBodyIfNecessary();
//                            } else {
//                                float limit = MAX_ROTATE;
//                                ++rotationTickCounter;
//                                int speed = 10;
//                                if (rotationTickCounter > speed) {
//                                    limit = Math.max(1 - (rotationTickCounter - speed) / (float) speed, 0) * MAX_ROTATE;
//                                }
//                                plant.yBodyRot = approach(plant.yHeadRot, entity.yBodyRot, limit);// https://gist.github.com/TheGreyGhost/b5ea2acd1c651a2d6350#file-gistfile1-txt-L60
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        protected void rotateBodyIfNecessary() {
//            if (plant instanceof PlantPartEntity) {
//                var parent = getParent();
//                if (parent instanceof LivingEntity entity) {
////                    plant.yBodyRot = Mth.rotateIfNecessary(entity.yBodyRot, plant.yHeadRot, (float) plant.getMaxHeadYRot());
////                    plant.yBodyRot = rotateIfNecessary(entity.yBodyRot, plant.yHeadRot, -75, -75);
//                    plant.yBodyRot = entity.yBodyRot;
//                }
//            }
//        }
//
//        protected void rotateHeadIfNecessary() {
//            if (plant instanceof PlantPartEntity part) {
//                var parent = getParent();
//                if (parent instanceof LivingEntity entity) {
////                    plant.yHeadRot = Mth.rotateIfNecessary(plant.yHeadRot, entity.yBodyRot, (float) plant.getMaxHeadYRot());
//                    float maxP = part.getHeadId() > 0 ? -70 : 10;
//                    float maxN = part.getHeadId() > 0 ? 10 : 70;
//                    plant.yHeadRot = rotateIfNecessary(plant.yHeadRot, entity.yBodyRot, 0, 0);
//                }
//            }
//        }
//
//        public float rotateIfNecessary(float rotationToAdjust, float pActualRotation, float positiveMaxDif, float negativeMaxDif) {
//            float f = degreesDifference(rotationToAdjust, pActualRotation);
//            float f1 = clamp(f, negativeMaxDif, positiveMaxDif);
//            return pActualRotation - f1;
//        }
//    }
}