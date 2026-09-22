package nokunami.floral_warfare.common.entity.projectile.sunBomb;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.SunSpawner;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class IcySunBombProjectile extends AbstractSunBombProjectile {

    public IcySunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    public void spawnSunBomb(Entity pShooter, Level level, ItemStack stack) {
        IcySunBombProjectile projectile = new IcySunBombProjectile(FWEntityTypes.Projectiles.ICY_SUN_BOMB.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        projectile.setItem(stack);
        projectile.shootFromRotation(pShooter, pShooter.getXRot(), pShooter.getYRot(), 0.0F, 1.5F, 1.0F);
        level.addFreshEntity(projectile);
    }

    public static void instance(LivingEntity pShooter, Level level, ItemStack stack) {
//        return projectile;
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            for(int i = 0; i < 8; ++i) {
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
                particleUtil(level(), ParticleTypes.SNOWFLAKE, position()).spread(false, this, UniformInt.of(9, 18));
            }
        }

    }

    @Override protected @NotNull Item getDefaultItem() {
        return FWItems.ICY_SUN_BOMB.get();
    }

    @Override
    public void splash(List<Entity> entityList) {
        for (int j = 0; j < 6; j++) {
            SunSpawner.spawnSun(getOwner(), level(), position(), 2)
                    .deductSolarBank(false)
                    .particlePos(position())
                    .setSun(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB)
                    .spawnSun(orb -> {
                        if (orb instanceof PlantHealingSunOrb healOrb)
                            healOrb.shouldHealOnSunCost(true);
                        orb.setMergeWithOther(false);
                    });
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
