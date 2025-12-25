package nokunami.floral_warfare.common.entity.living.plants.fila;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.StrafeFromDangerGoal;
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
