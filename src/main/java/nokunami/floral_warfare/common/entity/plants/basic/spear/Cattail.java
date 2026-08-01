package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;

public class Cattail extends AbstractRangedPlant implements IUpgradePlant {

    public Cattail(EntityType<? extends Cattail> type, Level level) { super(type, level); }

    @Override public void targetingGoals() {
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
                .setHorizontalRange(24)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override public void attackingGoals() {
//        goalSelector.addGoal(0, new PlantAttackGoal<>(this));
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.35F;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 35)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(ForgeMod.SWIM_SPEED.get(), 2)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.cattail, PacketCooldown.cattail)
                .setWithConfig(plantPropertiesConfig().cattail)
                ;
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1);
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.LILY_PAD.get(); }

    @Override
    public EntityType<?> getUpgradedPlant() {
        if (this.getRandom().nextIntBetweenInclusive(0, 100) == 50) return FWEntityTypes.Plants.SCATTER_TAIL.get();
        return FWEntityTypes.Plants.CATTAIL.get();
    }

    @Override
    public void performAction(double damage) {
        StingerProjectile stinger = StingerProjectile.instance(this, level());
        stinger.setKnockback(0);
        stinger.setPierceLevel(0);
        stinger.shootStinger(this, true, 0.5F, damage, 0.25);
        level().addFreshEntity(stinger);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(25, 0, 5)
                .repeat(2, true);
    }
}