package nokunami.floral_warfare.common.entity.living.plants.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.StrafeFromDangerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class CabbagePult extends AbstractRangedPlant {

    public CabbagePult(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cabbagePult);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.ATTACK_SPEED, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    public void attackingGoals() {
//        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, true));
        goalSelector.addGoal(1, new StrafeFromDangerGoal(this, 8));
    }

    @Override
    public ActionProperties actConfig() {
//        return new ActionProperties(new ActionProperties.builder().animDelay(5).actStatus(true).actionDelay(40));
        return new ActionProperties().animDelay(5).actStatus(true).actionDelay(40);
    }

    @Override
    public void performRangedAttack(double damage) {
//        CabbageProjectile cabbage = new CabbageProjectile(FWEntityTypes.CABBAGE_PROJECTILE.get(), this, level());
//        boolean targetHasAggro = getTarget() != null && getTarget() instanceof Mob mob && mob.getTarget() != null;
//
//        cabbage.setKnockback(0);
//        cabbage.setPierceLevel((byte) 0);
//
//        double distance = 1;
//        float speed = 0.036F;
//
//        if (getTarget() != null) distance = distanceTo(getTarget());
//        if (distance > 17) speed = 0.04F;
//
//        cabbage.setWeight(Math.min(0.015 + (0.001 * distance), 0.05));
//        /*if (targetHasAggro) cabbage.shootStraightProjectile(this, 0.5F, 1);
//        else*/
//        cabbage.lobProjectile(this, 0.225F + speed * (float) (distance + distance/8), damage, distance);
//        cabbage.shootStraightProjectile(this, 0.25F, 0);
//        level().addFreshEntity(cabbage);

        blink = true;
        blinkInterval = 10;
        CabbageProjectile cabbage = new CabbageProjectile(FWEntityTypes.CABBAGE_PROJECTILE.get(), this, level());

        boolean targetHasAggro = getTarget() != null && getTarget() instanceof Mob mob && mob.getTarget() != null;

        double distance = 1;
//        float speed = 0.036F;

        if (getTarget() != null) distance = distanceTo(getTarget());
//        if (distance > 17) speed = 0.04F;

//        bomb.setWeight(Math.min(0.015 + (0.001 * distance), 0.05));
        /*if (targetHasAggro) bomb.shootStraightProjectile(this, 0.5F, 1);
        else*/
//        bomb.lobProjectile(this, 0.225F + speed * (float) (distance + distance/8), getAttributeValue(Attributes.ATTACK_DAMAGE), distance);
//        distance = 0;

        cabbage.setKnockback(0);
        cabbage.setWeight(0.05);
        cabbage.setBaseDamage(damage);
        cabbage.shouldDespawnWhenDistant(true);
//        cabbage.lobProjectile(this, 1F, 0, damage, dist);
//        cabbage.lobProjectile(this, 0.1F + (0.05F * (float) distance), 0, damage, distance);
//        cabbage.lobProjectile(this, (float) Mth.clamp(0.5 + (distance * distance / 8), 0, 1.25), 0, damage, distance * (distance / 7));
        cabbage.lobProjectile(this, 1, 0, damage, distance);
        level().addFreshEntity(cabbage);
    }
}
