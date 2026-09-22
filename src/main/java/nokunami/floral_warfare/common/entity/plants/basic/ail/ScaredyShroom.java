package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultAttackPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class ScaredyShroom extends AbstractRangedShroom implements IHidablePlant {

    public ScaredyShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this));
    }

    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        var dim = super.getDimensions(pose);
        return EntityDimensions.scalable(dim.width, hasPlantPose(PlantPose.HIDING) ? (isPlantBaby() ? 0.4375F : 0.5625F) : dim.height);
    }

    @Override public void attackingGoals() { if (!getHidingCap().isHiding()) super.attackingGoals(); }
    @Override public void targetingGoals() {
        if (!getHidingCap().isHiding()) {
            targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlant(this)
                    .setVerticalRange(12)));
            targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
        }
    }

    @Override public PlantHiding getHidingCap() { return PlantHiding.instance(this); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().scaredyShroom)
                .eyeHeight(0.65)
                .babyBb(EntityDimensions.scalable(0.5F, 0.9375F))
                ;
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
//                .actionPredicate((mob, goal) -> super.actConfig().canUseGoal().test(mob, goal) && !getHidingCap().isHiding())
                .actionPredicate(super.actConfig().canUseGoal().and((mob, goal) -> !hasPlantPose(PlantPose.HIDING)))
                .action(27, 8, 7)
                ;
    }
}