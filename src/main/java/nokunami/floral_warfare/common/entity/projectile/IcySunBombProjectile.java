package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class IcySunBombProjectile extends AbstractSunBombProjectile {

    public IcySunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public static IcySunBombProjectile instance(LivingEntity pShooter, Level pLevel) {
        IcySunBombProjectile projectile = new IcySunBombProjectile(FWEntityTypes.Projectiles.ICY_SUN_BOMB.get(), pLevel);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            for(int i = 0; i < 8; ++i) {
                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
            }
        }

    }

    @Override protected @NotNull Item getDefaultItem() {
        return FWItems.ICY_SUN_BOMB.get();
    }

    @Override
    public void splash(List<Entity> entityList) {
        for (int j = 0; j < 6; j++) {
            PlantHealingSunOrb.spawnSun((ServerLevel) level(), null, position(), true, 1, 1);
        }
        for(Entity entity : entityList) {
            if (entity instanceof AbstractPlant plant) {
                if (plant.isPlantAlive()) {
                    plant.heal(plant.getMaxHealth() / 2);
                } else if (!plant.isPlantAlive()) {
                    plant.revivePlant(4);
                }
                if (plant.getType().is(FWEntityTypeTags.WINTER_MINT)) {
                    plant.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 400, 0));
                    plant.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 400, 1));
                }
            }
        }
        for(Entity entity : entityList) {
            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant) && entity != getOwner()) {
                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 1200, 1));
            }
        }
        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.025F, 8);
    }
}
