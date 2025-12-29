package nokunami.floral_warfare.common.entity.living.plants.fila;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.StrafeFromDangerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.straight.ElectroPeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class ElectroPea extends AbstractPeashooter {

    public ElectroPea(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.electroPea);
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
        goalSelector.addGoal(1, new StrafeFromDangerGoal(this, 8));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 27)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 20, 30);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 5, 8);
    }

    @Override
    public boolean playIdleAnim() {
        return !isAct() && super.playIdleAnim();
    }

    @Override
    public ActionProperties actConfig() {
//        return new ActionProperties(new ActionProperties.builder().animDelay(12).actStatus(true).actionDelay(24, 42));
        return new ActionProperties().animDelay(12).actStatus(true).actionDelay(24, 24, 42);
    }

    @Override
    public void performRangedAttack(double damage) {
        ElectroPeaProjectile pea = new ElectroPeaProjectile(FWEntityTypes.ELECTRO_PEA_PROJECTILE.get(), this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, 0, 0.3F, damage);
        level().addFreshEntity(pea);
    }
}
