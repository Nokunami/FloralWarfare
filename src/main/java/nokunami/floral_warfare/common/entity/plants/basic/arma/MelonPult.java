package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class MelonPult extends AbstractLobbingPlant {
    public int melonType = 0;

    public MelonPult(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
//        return Mob.createMobAttributes()
//                .add(Attributes.MAX_HEALTH, 10)
//                .add(Attributes.ATTACK_DAMAGE, 8)
//                .add(Attributes.ATTACK_SPEED, 1)
//                .add(Attributes.MOVEMENT_SPEED, 0.3)
//                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
//                .add(Attributes.FOLLOW_RANGE, 40)
//                ;
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    public int getMelonType() { return melonType;}
    public void setMelonType(int type) { melonType = type; }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(40, 12, 25);
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
//        MelonProjectile melon = MelonProjectile.instance(this, level());
//        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;
//
//        melon.setWeight(0.15);
//        melon.shouldSplash(true);
//        melon.setSplashDamage(damage / 4);
//        melon.lobProjectile(this, 0.25F, 0, damage, distance);
//        level().addFreshEntity(melon);
        MelonProjectile.defaultMelon(this, level(), damage);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().melonPult)
                ;
    }
}