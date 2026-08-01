package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.CombatMovementGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractSnapdragon;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.getTargetsInCone;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;

public class Snapdragon extends AbstractSnapdragon {

    public Snapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        var dimension = isBaby() ? EntityDimensions.scalable(0.65F, 1.1F) : super.getDimensions(pose);
        return dimension.scale(1, isOrderedToSit() ? 0.8F : 1);
    }

    @Override protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 40 && !level().isClientSide() && !isRemoved()) {
            super.tickDeath();
        }
    }

    @Override public void tamedAttributes(boolean tamed) { tamedHealthStat(this, 30); }

    @Override
    public void performAction(double damage) {
        for(Entity hitTarget : getTargetsInCone(this, 8, 180))
            if (hitTarget instanceof LivingEntity living)
                MobUtil.customHurt(living, FWDamageTypes.PEPPER, this, (float) damage);
    }

    @Override
    public void syncedActions(int id) {
        if (getActTick() > 8) {
            for (int i = 0; i < 3; i++) particles();
        }
        blink(false, 30);
        super.syncedActions(id);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(true)
                .action(45, 15, 15);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .setWithConfig(plantPropertiesConfig().snapdragon)
                ;
    }
}