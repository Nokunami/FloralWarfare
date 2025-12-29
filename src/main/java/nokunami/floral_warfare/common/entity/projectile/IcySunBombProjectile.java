package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class IcySunBombProjectile extends AbstractSunBombProjectile {

    public IcySunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public IcySunBombProjectile(LivingEntity pShooter, Level pLevel) {
        super(FWEntityTypes.ICY_SUN_BOMB.get(), pShooter, pLevel);
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
//            ParticleOptions particleoptions = this.getParticle();

            for(int i = 0; i < 8; ++i) {
//                this.level().addParticle(particleoptions, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
                ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
                ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
                ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
            }
        }

    }

    @Override protected @NotNull Item getDefaultItem() {
        return FWItems.ICY_SUN_BOMB.get();
    }

    @Override
    public void splash(List<Entity> entityList) {
        for (int j = 0; j < 6; j++) {
            PlantHealingSunOrb.spawnSun((ServerLevel) level(), position(), true, 1);
        }
        for(Entity entity : entityList) {
//            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant)) {
//                Entity var6 = getOwner();
//                if (var6 instanceof LivingEntity living) {
//                    MobUtil.customHurt(livingEntity, level().damageSources().mobProjectile(this, living), 2);
//                }
//            }
            if (entity instanceof AbstractPlant plant) {
                if (plant.isPlantAlive()) {
                    plant.heal(plant.getMaxHealth() / 2);
//                    plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 2));
                } else if (plant instanceof BasePlant basePlant) {
                    basePlant.revivePlant(4);
                }
            }
        }
        for(Entity entity : entityList) {
            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant) && entity != getOwner()) {
//                MobUtil.customHurt(livingEntity, FWDamageTypes.WINTER, getOwner() != null ? getOwner() : this, 0.25F);
                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 1200, 1));
            }
        }
        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.025F, 8);
    }
}
