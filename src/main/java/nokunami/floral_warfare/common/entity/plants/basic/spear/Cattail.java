package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IUpgradePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class Cattail extends AbstractRangedPlant implements IUpgradePlant {

    public Cattail(EntityType<? extends Cattail> type, Level level) { super(type, level); }

    @Override
    public void targetingGoals() {
        goalSelector.addGoal(1, new PlantNearestTargetGoal(this, false, 24));
    }

    @Override
    public void attackingGoals() {
        this.goalSelector.addGoal(0, new PlantAttackGoal<>(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 35)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, 20, 30);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 12, 16);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.cattail, PacketCooldown.cattail);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.LILY_PAD.get(); }

    @Override
    public EntityType<?> getUpgradedPlant() {
        if (this.getRandom().nextIntBetweenInclusive(0, 100) == 50) return FWEntityTypes.Plants.SCATTER_TAIL.get();
        return FWEntityTypes.Plants.CATTAIL.get();
    }

    @Override
    public int getDefaultAmmoAmount() { return 2; }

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
                .action(6, 0, 5);
//                .burst(8, true);
    }
}
