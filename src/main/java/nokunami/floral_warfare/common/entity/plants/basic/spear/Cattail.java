package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class Cattail extends AbstractRangedPlant implements IUpgradePlant {

    public Cattail(EntityType<? extends Cattail> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cattail);
    }

    @Override
    public void targetingGoals() {
        goalSelector.addGoal(1, new PlantDefendAttackGoal(this, false, 24));
    }

    @Override
    public void attackingGoals() {
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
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
        MobUtil.tamedHealthStat(this, tamed, 20, 30);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 12, 16);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.LILY_PAD.get(); }

    @Override
    public EntityType<?> getUpgradedPlant() {
        if (this.getRandom().nextIntBetweenInclusive(0, 100) == 50) return FWEntityTypes.SCATTER_TAIL.get();
        return FWEntityTypes.CATTAIL.get();
    }

    @Override
    public int getDefaultShotAmount() { return 2; }

    @Override
    public void performAttack(double damage) {
        StingerProjectile stinger = new StingerProjectile(FWEntityTypes.STINGER.get(), this, level());
        stinger.setKnockback(0);
        stinger.setPierceLevel((byte) 0);
        stinger.shootStinger(this, true, 0.5F, damage);
        level().addFreshEntity(stinger);
    }

    @Override
    public void postAttack() {

    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().actInterval(8);
    }
}
