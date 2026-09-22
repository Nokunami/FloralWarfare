package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import nokunami.floral_warfare.client.particles.DropletEffectParticleOption;
import nokunami.floral_warfare.client.particles.DropletSpellParticleOption;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class WaterDroplet extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Boolean> LINGERING = SynchedEntityData.defineId(WaterDroplet.class, EntityDataSerializers.BOOLEAN);
    public Potion cachePotion = Potions.EMPTY;
    public static final Predicate<LivingEntity> WATER_SENSITIVE_OR_ON_FIRE = entity -> entity.isSensitiveToWater() || entity.isOnFire();

    public WaterDroplet(EntityType<? extends ThrowableItemProjectile> type, Level level) { super(type, level); }

    public static WaterDroplet instance(Level level, LivingEntity shooter) {
        WaterDroplet projectile = new WaterDroplet(FWEntityTypes.Misc.WATER_DROPLET.get(), level);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.shootFromRotation(shooter, shooter.getXRot(), shooter.getYRot(), -20, 0.5F, 1);
        projectile.setOwner(shooter);
        return projectile;
    }

    // ------ [ DATA ]

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LINGERING, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Lingering", isLingering());
//        addPotionTag(tag);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setLingering(tag.getBoolean("Lingering"));
//        readPotionTag(tag);
    }

    @Override protected @NotNull Item getDefaultItem() { return FWItems.WATERING_CAN.get(); }

    public boolean isLingering() { return entityData.get(LINGERING); }
    public void setLingering(boolean lingering) { entityData.set(LINGERING, lingering); }

    public Potion getPotion() { return PotionUtils.getPotion(getItem()); }

    protected void onHitBlock(@NotNull BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
        if (!level().isClientSide) {
            ItemStack itemstack = getItem();
            Potion potion = PotionUtils.getPotion(itemstack);
            List<MobEffectInstance> list = PotionUtils.getMobEffects(itemstack);
            boolean flag = potion == Potions.WATER && list.isEmpty();
            Direction direction = hitResult.getDirection();
            BlockPos blockpos = hitResult.getBlockPos();
            BlockPos blockpos1 = blockpos.relative(direction);
            if (flag) {
                dowseFire(blockpos1);
                dowseFire(blockpos1.relative(direction.getOpposite()));

                for(Direction direction1 : Direction.Plane.HORIZONTAL) {
                    dowseFire(blockpos1.relative(direction1));
                }
            }

        }
    }

    protected void onHit(@NotNull HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            ItemStack itemstack = this.getItem();
            Potion potion = PotionUtils.getPotion(itemstack);
            List<MobEffectInstance> list = PotionUtils.getMobEffects(itemstack);
            boolean flag = potion == Potions.WATER && list.isEmpty();
            if (flag) {
                applyWater();
            } else if (!list.isEmpty()) {
                if (isLingering()) {
                    makeAreaOfEffectCloud(itemstack, potion);
                } else
                    applySplash(list, hitResult.getType() == HitResult.Type.ENTITY ? ((EntityHitResult)hitResult).getEntity() : null);
            }

//            int i = potion.hasInstantEffects() ? 2007 : 2002;
//            level().levelEvent(i, this.blockPosition(), PotionUtils.getColor(itemstack));
            splashEffects(PotionUtils.getColor(itemstack), potion.hasInstantEffects());
            level().playLocalSound(blockPosition(), SoundEvents.SPLASH_POTION_BREAK, SoundSource.NEUTRAL, 1.0F, random.nextFloat() * 0.1F + 0.9F, false);
            discard();
        }
    }

    private void applyWater() {
        AABB aabb = getBoundingBox().inflate(4, 2, 4);

        for(LivingEntity entity : level().getEntitiesOfClass(LivingEntity.class, aabb, WATER_SENSITIVE_OR_ON_FIRE)) {
            double d0 = distanceToSqr(entity);
            if (d0 < 16.0D) {
                if (entity.isSensitiveToWater()) entity.hurt(damageSources().indirectMagic(this, getOwner()), 1.0F);
                if (entity.isOnFire() && entity.isAlive()) entity.extinguishFire();
            }
        }

        for(Axolotl axolotl : level().getEntitiesOfClass(Axolotl.class, aabb)) axolotl.rehydrate();
        for(AbstractPlant plant : level().getEntitiesOfClass(AbstractPlant.class, aabb)) if (plant.isReadyToBeWatered()) plant.watered();
    }

    private void applySplash(List<MobEffectInstance> pEffectInstances, @Nullable Entity target) {
        AABB aabb = getBoundingBox().inflate(4, 2, 4);
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, aabb);
        if (!list.isEmpty()) {
            Entity entity = getEffectSource();

            for(LivingEntity living : list) {
                if (living.isAffectedByPotions()) {
                    double d0 = distanceToSqr(living);
                    if (d0 < 16) {
                        double d1;
                        if (living == target) {
                            d1 = 1;
                        } else {
                            d1 = 1 - Math.sqrt(d0) / 4;
                        }

                        for(MobEffectInstance effectInst : pEffectInstances) {
                            MobEffect mobeffect = effectInst.getEffect();
                            if (mobeffect.isInstantenous()) {
                                mobeffect.applyInstantenousEffect(this, this.getOwner(), living, effectInst.getAmplifier(), d1);
                            } else {
                                int duration = effectInst.mapDuration(i -> (int) (d1 * (double) i + 0.5D));
                                MobEffectInstance instance = new MobEffectInstance(mobeffect, duration, effectInst.getAmplifier(), effectInst.isAmbient(), effectInst.isVisible());
                                if (!instance.endsWithin(20))
                                    living.addEffect(instance, entity);
                            }
                        }
                    }
                }
            }
        }

    }

    private void makeAreaOfEffectCloud(ItemStack stack, Potion potion) {
        AreaEffectCloud areaeffectcloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
        if (getOwner() instanceof LivingEntity living) areaeffectcloud.setOwner(living);

        areaeffectcloud.setRadius(3);
        areaeffectcloud.setRadiusOnUse(-0.5F);
        areaeffectcloud.setWaitTime(10);
        areaeffectcloud.setRadiusPerTick(-areaeffectcloud.getRadius() / (float)areaeffectcloud.getDuration());
        areaeffectcloud.setPotion(potion);

        for(MobEffectInstance mobeffectinstance : PotionUtils.getCustomEffects(stack))
            areaeffectcloud.addEffect(new MobEffectInstance(mobeffectinstance));

        CompoundTag compoundtag = stack.getTag();
        if (compoundtag != null && compoundtag.contains("CustomPotionColor", 99))
            areaeffectcloud.setFixedColor(compoundtag.getInt("CustomPotionColor"));

        level().addFreshEntity(areaeffectcloud);
    }

    private void dowseFire(BlockPos pos) {
        BlockState blockstate = level().getBlockState(pos);
        if (blockstate.is(BlockTags.FIRE)) {
            level().removeBlock(pos, false);
        } else if (AbstractCandleBlock.isLit(blockstate)) {
            AbstractCandleBlock.extinguish(null, blockstate, level(), pos);
        } else if (CampfireBlock.isLitCampfire(blockstate)) {
            level().levelEvent(null, 1009, pos, 0);
            splashEffects(PotionUtils.getColor(Potions.WATER), false);
            CampfireBlock.dowse(getOwner(), level(), pos, blockstate);
            level().setBlockAndUpdate(pos, blockstate.setValue(CampfireBlock.LIT, false));
        }
        if (blockstate.is(Blocks.FARMLAND))
            level().setBlockAndUpdate(pos, blockstate.setValue(FarmBlock.MOISTURE, 7));
        if (blockstate.getBlock() instanceof CropBlock cropBlock) {
            int max = cropBlock.getMaxAge();
            int current = cropBlock.getAge(blockstate);
            if (random.nextIntBetweenInclusive(max - current, (int) (max * 1.5)) == max)
                level().setBlockAndUpdate(pos, blockstate.setValue(CropBlock.AGE, Mth.clamp(current + 1, 0, max)));
        }
    }

    protected void splashEffects(int color, boolean alt) {

        Vec3 vec3 = Vec3.atBottomCenterOf(blockPosition());

        float f3 = (float) (color >> 16 & 255) / 255.0F;
        float f4 = (float) (color >> 8 & 255) / 255.0F;
        float f6 = (float) (color >> 0 & 255) / 255.0F;

        for(int k2 = 0; k2 < 100; ++k2) {
            double d13 = random.nextDouble() * 4.0D;
            double d19 = random.nextDouble() * Math.PI * 2.0D;
            double d25 = Math.cos(d19) * d13;
            double d30 = 0.01D + random.nextDouble() * 0.5D;
            double d31 = Math.sin(d19) * d13;
            float f2 = 0.75F + random.nextFloat() * 0.25F;
            if (level() instanceof ServerLevel level) {
                if (alt) {
                    DropletSpellParticleOption spellOption = new DropletSpellParticleOption(f3 * f2, f4 * f2, f6 * f2, (float) d13);
                    level.sendParticles(spellOption,
                            vec3.x + d25 * 0.1D,
                            vec3.y + 0.3D,
                            vec3.z + d31 * 0.1D,
                            0,
                            d25,
                            d30,
                            d31,
                            1);
                } else {
                    DropletEffectParticleOption effectOption = new DropletEffectParticleOption(f3 * f2, f4 * f2, f6 * f2, (float) d13);
                    level.sendParticles(effectOption,
                            vec3.x + d25 * 0.1D,
                            vec3.y + 0.3D,
                            vec3.z + d31 * 0.1D,
                            0,
                            d25,
                            d30,
                            d31,
                            1);
                }
            }
        }

        level().playSound(null, blockPosition(), FWSounds.WATER_DROPLET_SPLASH.get(), SoundSource.NEUTRAL, 0.25F, random.nextFloat() * 0.1F + 0.9F);
    }
}