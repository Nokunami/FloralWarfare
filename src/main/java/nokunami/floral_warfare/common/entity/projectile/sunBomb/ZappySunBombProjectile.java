package nokunami.floral_warfare.common.entity.projectile.sunBomb;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.SunSpawner;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.misc.ChainInstance.chainLightning;

public class ZappySunBombProjectile extends AbstractSunBombProjectile {

    public ZappySunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    public void spawnSunBomb(Entity pShooter, Level level, ItemStack stack) {
        ZappySunBombProjectile projectile = new ZappySunBombProjectile(FWEntityTypes.Projectiles.ZAPPY_SUN_BOMB.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        projectile.setItem(stack);
        projectile.shootFromRotation(pShooter, pShooter.getXRot(), pShooter.getYRot(), 0.0F, 1.5F, 1.0F);
        level.addFreshEntity(projectile);
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            for(int i = 0; i < 8; ++i) {
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
                var chainParticle = new ElectricChainParticleOption(position().add(randomPos(6, 3, 6)), random.nextInt(), 16, random.nextIntBetweenInclusive(10, 30));
//                particle(level(), chainParticle, position().add(0, 2, 0), Vec3.ZERO);
                particleUtil(level(), chainParticle, position().add(0, 2, 0)).addAlwaysVisibleParticle();
            }
        }
    }

    public Vec3 randomPos(float rX, float rY, float rZ) {
        return new Vec3(
                Mth.randomBetween(random, -rX, rX),
                Mth.randomBetween(random, -rY, rY),
                Mth.randomBetween(random, -rZ, rZ)
        );
    }

    @Override protected @NotNull Item getDefaultItem() {
        return FWItems.ZAPPY_SUN_BOMB.get();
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
//            SunSpawner.spawnSun(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB, getOwner(), position(), 2)
//                    .deductSolarBank(false)
//                    .particlePos(position())
//                    .spawnSun(orb -> {
//                        if (orb instanceof PlantHealingSunOrb healOrb)
//                            healOrb.shouldHealOnSunCost(true);
//                        orb.setMergeWithOther(false);
//                    });
        }
        for(Entity entity : entityList) {
            if (entity instanceof AbstractPlant plant) {
                if (plant.isPlantAlive()) {
                    plant.heal(plant.getMaxHealth() / 2);
                } else if (!plant.isPlantAlive()) {
                    plant.revivePlant(4);
                }
                if (plant.getType().is(FWEntityTypeTags.FILA_MINT)) {
                    plant.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 400, 0));
                    plant.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 400, 1));
                }
            }
        }
        chainLightning(this, level(), position())
                .setDamage(10)
                .setRadius(6)
                .setBranchLimit(16)
                .spawn();
//        for(Entity entity : entityList) {
//            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant) && entity != getOwner()) {
//                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 1200, 1));
//            }
//        }
//        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.025F, 8);
    }
}