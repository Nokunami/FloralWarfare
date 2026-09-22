package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class CabbagePult extends AbstractLobbingPlant {
    public int cabbageType = 0;

    public CabbagePult(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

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

    public int getCabbageType() { return cabbageType;}
    public void setCabbageType(int cabbageType) { this.cabbageType = cabbageType; }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(40, 12, 25)
                ;
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
//        CabbageProjectile cabbage = CabbageProjectile.instance(this, level());
//        projectileData.setVelocity(1);
//        projectileData.setProjectile(cabbage);

//        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;

//        cabbage.shouldDespawnWhenDistant(true, getFollowRange() * 2);
//        cabbage.lobProjectile(this, 1, 0, damage, distance);
//        level().addFreshEntity(cabbage);

//        launcher.setLobbing(getTarget());
//        launcher.launch(1, damage, getEyePosition());
        CabbageProjectile.defaultCabbage(this, level(), damage);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().cabbagePult)
                ;
    }
}