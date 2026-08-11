package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.api.util.MobUtil.getTargetsInCone;
import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class ColdSnapdragon extends Snapdragon implements IUpgradePlant {

    public ColdSnapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

    @Override
    public void performAction(double damage) {
        for(Entity hitTarget : getTargetsInCone(this, 8, 180))
            if (hitTarget instanceof LivingEntity living) {
                MobUtil.customHurt(living, FWDamageTypes.WINTER, this, (float) damage);
                living.setTicksFrozen(Math.max(living.getTicksFrozen() + 140, 0));
//                effectUtil(living, FWEffects.CHILLED_EFFECT).add(200, 1, false, false);
                buffUtil(living, FWBuffStatuses.CHILLED).add(200, 1, false, false);
                FWSporeCompat.basicFreeze(living.blockPosition(), level(), 0.075F, 1.25);
            }
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(45, 15, 25);
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().coldSnapdragon)
                ;
    }

    @Override public ParticleOptions getBreathParticle() { return ParticleTypes.SNOWFLAKE; }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.SNAPDRAGON.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.COLD_SNAPDRAGON.get(); }

    @Override
    public boolean extraUpgradeConditions(Player player, AbstractPlant plant) {
        return playerInstaBuild(player) || plant.getExp() >= getMaxLevel();
    }
}