package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class CabbagePult extends AbstractLobbingPlant {

    public CabbagePult(EntityType<? extends AbstractLobbingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cabbagePult);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    public ActionProperties actConfig() {
//        return new ActionProperties()
//                .animDelay(12)
//                .actStatus(true)
//                .actionDelay(40);
        return super.actConfig().animDelay(12);
    }

    @Override
    public void performAttack(double damage) {
        sendSyncedActionsEvent();
        CabbageProjectile cabbage = new CabbageProjectile(FWEntityTypes.CABBAGE_PROJECTILE.get(), this, level());
        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;

        cabbage.setWeight(0.05);
        cabbage.shouldDespawnWhenDistant(true, getFollowRange() * 2);
        cabbage.lobProjectile(this, 1, 0, damage, distance);
        level().addFreshEntity(cabbage);
    }
}
