package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class AbstractSunBombProjectile extends ThrowableItemProjectile {

    public AbstractSunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public AbstractSunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, LivingEntity shooter, Level level) {
        super(type, shooter, level);
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        return FWItems.SUN_BOMB.get();
    }

    private ParticleOptions getParticle() {
//        ItemStack itemstack = this.getItemRaw();
//        return itemstack.isEmpty() ? ParticleTypes.ITEM_SNOWBALL : new ItemParticleOption(ParticleTypes.ITEM, itemstack);
        return ParticleTypes.EXPLOSION_EMITTER;
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            ParticleOptions particleoptions = this.getParticle();

            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(particleoptions, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
            }
        }

    }

//    protected void onHitEntity(@NotNull EntityHitResult result) {
//        super.onHitEntity(result);
//        Entity entity = result.getEntity();
//        int i = entity instanceof Blaze ? 3 : 0;
//        entity.hurt(this.damageSources().thrown(this, this.getOwner()), (float)i);
//    }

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
            PlantHealingSunOrb.spawnSun((ServerLevel) level(), position(), true, 1);
        }
        for(Entity entity : entityList) {
            if (entity instanceof LivingEntity livingEntity && !(entity instanceof AbstractPlant)) {
                Entity var6 = getOwner();
                if (var6 instanceof LivingEntity living) {
                    MobUtil.customHurt(livingEntity, level().damageSources().mobProjectile(this, living), 2);
                }
            }
            if (entity instanceof AbstractPlant plant) {
                if (plant.isPlantAlive()) {
                    plant.heal(plant.getMaxHealth() / 12);
                    plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 1));
                } else if (plant instanceof BasePlant basePlant) {
                    plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 2));
                    basePlant.revivePlant(2);
                }
                if (entity instanceof ISolarPower solarPower) {
                    solarPower.setSolarBank(solarPower.getSolarBank() + 2);
                }
            }
        }
    }
}
