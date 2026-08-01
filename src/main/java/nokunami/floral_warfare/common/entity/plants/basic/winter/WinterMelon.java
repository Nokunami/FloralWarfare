package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class WinterMelon extends MelonPult implements IUpgradePlant {

    public WinterMelon(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
        MelonProjectile melon = MelonProjectile.instance(this, level());
        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;

        melon.setWeight(0.05);
        melon.shouldSplash(true);
        melon.setSplashDamage(damage / 4);
        melon.shouldDespawnWhenDistant(true, getFollowRange() * 2);
        melon.lobProjectile(this, 1, -1, damage, distance);
        level().addFreshEntity(melon);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .setWithConfig(plantPropertiesConfig().winterMelon)
                .visuallyShake(false);
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.MELON_PULT.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.WINTER_MELON.get(); }
}
