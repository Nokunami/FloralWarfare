package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.util.Mth.clamp;
import static net.minecraft.util.Mth.degreesDifference;
import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemy;

public class SplitPeaHead extends AbstractPeaHead {

    public static SplitPeaHead instance(Level level, SplitPea parent) {
        var head = new SplitPeaHead(FWEntityTypes.Plants.SPLIT_PEA_HEAD.get(), level);
        head.setPos(parent.position());
        head.setParent(parent);
        return head;
    }

    public SplitPeaHead(EntityType<? extends AbstractPeaHead> type, Level level) { super(type, level); }

    @Override protected LookControl createLookControl() { return new SplitPeaHeadLookControl(this); }

    @Override protected @NotNull BodyRotationControl createBodyControl() { return new SplitPeaHeadBodyControl(this); }
    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this, AbstractPlant.class) {
            @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
        }).setAlertOthers(AbstractPlant.class));
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
                .setSelectorPredicate(e -> {
                    if (getParent() instanceof Mob mob && mob.getTarget() == e) return false;
                    return isSeenAsEnemy(this, e) || isAngryAt(e);
                })));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (getParent() != null && getParent() instanceof SplitPea pea) {
            if (!level().isClientSide()) {
//                Vec3 offset = new Vec3(-0.3, 0.6, 0).yRot((float) (-Math.toRadians(pea.yBodyRot) - Math.PI / 2));
                Vec3 offset = new Vec3(-0.3, pea.getEyeHeight(), 0).yRot((float) (-Math.toRadians(pea.yBodyRot) - Math.PI / 2));
                offsetPos(offset.x, offset.y, offset.z);
            }
//            pea.split = this;
//            setYBodyRot(-pea.yBodyRot);
//            if (getTarget() != null) pea.setYHeadRot(-yBodyRot);
        }
    }

    @Override public int getMaxHeadYRot() { return 25; }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .repeat(2, true);
    }

//    @Override
//    public void setTarget(@Nullable LivingEntity target) {
//        if (getParent() != null && getParent() instanceof SplitPea pea && pea.getTarget() != target)
//            super.setTarget(target);
//    }

    public static class SplitPeaHeadLookControl extends LookControl {

        public SplitPeaHeadLookControl(Mob pMob) { super(pMob); }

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
                if (mob instanceof SplitPeaHead head && head.getParent() instanceof LivingEntity parent)
                    mob.yHeadRot = rotateTowards(mob.yHeadRot, backFacing(parent), 10);
            }

            clampHeadRotationToBody();
        }

        protected void clampHeadRotationToBody() {
            if (mob instanceof SplitPeaHead head && head.getParent() instanceof LivingEntity parent) {
                mob.yHeadRot = Mth.rotateIfNecessary(mob.yHeadRot, backFacing(parent), (float) mob.getMaxHeadYRot());
            }
        }
        private static float backFacing(LivingEntity parent) {
            return Mth.wrapDegrees(parent.yBodyRot + 180F);
        }

//        protected void clampHeadRotationToBody() {
//            if (mob instanceof SplitPeaHead head && head.getParent() instanceof LivingEntity parent) {
//                boolean isLeft = head.getHeadId() == 0;
//                float v = mob.getMaxHeadYRot();
////                float pos = isLeft ? v : Math.min(v, 15);
////                float neg = isLeft ? Math.min(v, 15) : v;
////                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, pos, -neg);
//                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, -180, -170);
//            }
//        }
        public static float rotateIfNecessary(float pRotationToAdjust, float pActualRotation, float positiveMaxDif, float negativeMaxDif) {
            float f = degreesDifference(pRotationToAdjust, pActualRotation);
            float f1 = clamp(f, negativeMaxDif, positiveMaxDif);
            return pActualRotation - f1;
        }
    }

    public static class SplitPeaHeadBodyControl extends BodyRotationControl {

        public SplitPeaHeadBodyControl(Mob pMob) { super(pMob); }

        @Override public void clientTick() { }
    }
}