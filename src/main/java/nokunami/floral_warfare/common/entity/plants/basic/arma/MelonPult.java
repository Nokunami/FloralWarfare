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
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class MelonPult extends AbstractLobbingPlant {

    public MelonPult(EntityType<? extends AbstractLobbingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.melonPult);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(12);
    }

    @Override
    public void performAttack(double damage) {
        sendSyncedActionsEvent();
        MelonProjectile melon = new MelonProjectile(FWEntityTypes.MELON_PROJECTILE.get(), this, level());
        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;

        melon.setWeight(0.05);
        melon.shouldSplash(true);
        melon.setSplashDamage(damage / 4);
        melon.shouldDespawnWhenDistant(true, getFollowRange() * 2);
        melon.lobProjectile(this, 1, 0, damage, distance);
        level().addFreshEntity(melon);
    }
}
