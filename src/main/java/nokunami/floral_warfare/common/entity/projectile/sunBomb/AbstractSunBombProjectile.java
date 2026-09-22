package nokunami.floral_warfare.common.entity.projectile.sunBomb;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.common.SunSpawner;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class AbstractSunBombProjectile extends ThrowableItemProjectile {

    public AbstractSunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public abstract void spawnSunBomb(Entity pShooter, Level level, ItemStack stack);

    @Override
    protected @NotNull Item getDefaultItem() {
        return FWItems.SUN_BOMB.get();
    }

    private ParticleOptions getParticle() {
        return ParticleTypes.EXPLOSION_EMITTER;
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            ParticleOptions particleoptions = getParticle();

            for(int i = 0; i < 8; ++i) {
                level().addParticle(particleoptions, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
            }
        }
    }

    protected void onHit(@NotNull HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            level().broadcastEntityEvent(this, (byte)3);
            playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get());
            splash(level().getEntities(this, getBoundingBox().inflate(6)));
            discard();
        }
    }

    public void splash(List<Entity> entityList) {
        for (int j = 0; j < 12; j++) {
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
            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant)) {
                Entity owner = getOwner();
                if (owner instanceof LivingEntity living) {
                    MobUtil.customHurt(livingEntity, level().damageSources().mobProjectile(this, living), 2);
                }
            }
            if (entity instanceof AbstractPlant plant) {
                if (plant.isPlantAlive()) {
                    plant.heal(plant.getMaxHealth() / 12);
                    plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20, 2));
                } else if (!plant.isPlantAlive()) {
                    plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1));
                    plant.revivePlant(2);
                }
                if (entity instanceof ISolarPower solarPower) {
                    solarPower.getBank().addSolarBank(2);
                }
            }
        }
    }
}
