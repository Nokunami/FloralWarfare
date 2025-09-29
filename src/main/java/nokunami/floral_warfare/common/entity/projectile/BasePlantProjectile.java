package nokunami.floral_warfare.common.entity.projectile;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;

public class BasePlantProjectile extends Projectile {
    private static final EntityDataAccessor<Integer> KNOCKBACK = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PIERCE_LEVEL = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> HIT_TRIGGER = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.BOOLEAN);
    public Potion potion = Potions.EMPTY;
    public final Set<MobEffectInstance> effects = Sets.newHashSet();
    public double baseDamage = 2.0D;
    private DamageSource damageSource = this.level().damageSources().source(FWDamageTypes.APPEASE, this.getOwner());
    private SoundEvent soundEvent = FWSounds.GENERIC_SPLAT.get();
    @Nullable
    public IntOpenHashSet piercingIgnore;
    @Nullable
    public List<Entity> piercedAndKilled;
    public final IntOpenHashSet ignoredEntities = new IntOpenHashSet();
    public int hitTick = 0;
    private boolean entityCollision = true;
    private boolean blockCollision = true;
    public boolean despawnWhenDistant = false;
    public boolean inGround;
    public BlockState lastState;
    public int inGroundTime;

    public BasePlantProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected BasePlantProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public BasePlantProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset) {
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = -0.25;
        float speed = 1;

        if (shooter instanceof AbstractPlant plant) {
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) > Mth.square(3))
                speed += Math.min(plant.distanceTo(plant.getTarget()) / 8, 1);

            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1)) {
                scale = -1;
                speed = 0.9F;
                this.setBlockCollision(false);
            }
        }
        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));

        float pX = shooter.getViewXRot(shooter.tickCount);
        float pY = shooter.getViewYRot(shooter.tickCount);
        float pZ = 0;
        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        this.shoot(f, f1, f2, velocity * speed, 1);
        Vec3 vec3 = shooter.getDeltaMovement();
        this.setDeltaMovement(this.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        this.setPos(pos.x(), pos.add(0, yOffset, 0).y(), pos.z());
        this.setXRot(pX);
        this.setYRot(pY);
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            makeParticles();
        }
        super.handleEntityEvent(pId);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(KNOCKBACK, 0);
        this.entityData.define(PIERCE_LEVEL, 0);
        this.entityData.define(HIT_TRIGGER, false);
    }

    public void setBaseDamage(double damage) {
        this.baseDamage = damage;
    }

    public double getBaseDamage() {
        return this.baseDamage;
    }

    public void setDamageSource(ResourceKey<DamageType> source, Entity entity) {
        this.damageSource = this.level().damageSources().source(source, entity);
    }

    public void setDamageSource(ResourceKey<DamageType> source) {
        this.damageSource = this.level().damageSources().source(source, this.getBackupOwner());
    }

    public DamageSource getDamageSource() {
        return this.damageSource;
    }

    public void setKnockback(int knockback) {
        this.entityData.set(KNOCKBACK, knockback);
    }

    public int getKnockback() {
        return this.entityData.get(KNOCKBACK);
    }

    public int getPierceLevel() {
        return this.entityData.get(PIERCE_LEVEL);
    }

    public void setPierceLevel(int pierce) {
        this.entityData.set(PIERCE_LEVEL, pierce);
    }

    public boolean getHitTrigger() {
        return this.entityData.get(HIT_TRIGGER);
    }

    public void setHitTrigger(boolean trigger) {
        this.entityData.set(HIT_TRIGGER, trigger);
    }

    public SoundEvent getImpactSound() {
        return soundEvent;
    }

    public void setSoundEvent(SoundEvent pSoundEvent) {
        this.soundEvent = pSoundEvent;
    }

    public boolean isDespawnWhenDistant() {
        return despawnWhenDistant;
    }

    public void shouldDespawnWhenDistant(boolean despawn) {
        despawnWhenDistant = despawn;
    }

    public boolean hasBlockCollision() {
        return blockCollision;
    }
    public void setBlockCollision(boolean collision) {
        blockCollision = collision;
    }

    public boolean hasEntityCollision() {
        return entityCollision;
    }
    public void setEntityCollision(boolean collision) {
        entityCollision = collision;
    }

    public boolean isNoPhysics() {
        return noPhysics;
    }

    public void setNoPhysics(boolean tooClose) {
        noPhysics = tooClose;
    }

    public boolean isAttackable() {
        return false;
    }

    public Entity getBackupOwner() {
        Entity entity = this.getOwner();
        if (entity == null) entity = this;

        else if (entity instanceof LivingEntity l)
            l.setLastHurtMob(this.getOwner());

        return entity;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        double d0 = this.getBoundingBox().getSize() * 10.0D;
        if (Double.isNaN(d0)) {
            d0 = 1.0D;
        }

        d0 *= 64.0D * getViewScale();
        return pDistance < d0 * d0;
//        return true;
    }

    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();

        Vec3 vec32 = this.position();
        Vec3 vec33 = vec32.add(vec3);
        HitResult result = this.level().clip(new ClipContext(vec32, vec33, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        while(!this.isRemoved()) {
            EntityHitResult entityResult = this.findHitEntity(vec32, vec33);
            if (entityResult != null) {
                result = entityResult;
            }

            if (result != null && result.getType() == HitResult.Type.BLOCK && !hasBlockCollision()) result = null;

            if (result != null && result.getType() == HitResult.Type.ENTITY) {
                Entity entity = ((EntityHitResult)result).getEntity();
                if ((entity instanceof Player && this.getBackupOwner() instanceof Player && !((Player)this.getBackupOwner()).canHarmPlayer((Player)entity)) || !hasEntityCollision()) {
                    result = null;
                    entityResult = null;
                }
            }

            if (result != null && result.getType() != HitResult.Type.MISS && (!this.isNoPhysics())) {
                switch (ForgeEventFactory.onProjectileImpactResult(this, result)) {
                    case SKIP_ENTITY:
                        if (result.getType() != HitResult.Type.ENTITY) { // If there is no entity, we just return default behaviour
                            this.onHit(result);
                            this.hasImpulse = true;
                            break;
                        }
                        ignoredEntities.add(entityResult.getEntity().getId());
                        entityResult = null; // Don't process any further
                        break;
                    case STOP_AT_CURRENT_NO_DAMAGE:
                        this.setHitTrigger(true);
                        entityResult = null; // Don't process any further
                        break;
                    case STOP_AT_CURRENT:
                        this.setPierceLevel((byte) 0);
                    case DEFAULT:
                        this.onHit(result);
                        this.hasImpulse = true;
                        break;
                }
            }

            if (entityResult == null || this.getPierceLevel() <= 0) {
                break;
            }

            result = null;
        }

        tickDespawn();

        super.tick();
    }

    public boolean shouldFall() {
        return this.inGround && this.level().noCollision((new AABB(this.position(), this.position())).inflate(0.06D));
    }

    public void startFalling() {
        this.inGround = false;
        Vec3 vec3 = this.getDeltaMovement();
        this.setDeltaMovement(vec3.multiply(this.random.nextFloat() * 0.2F, this.random.nextFloat() * 0.2F, this.random.nextFloat() * 0.2F));
//        this.life = 0;
    }

    public void move(@NotNull MoverType type, @NotNull Vec3 pos) {
        super.move(type, pos);
        if (type != MoverType.SELF && this.shouldFall()) {
            this.startFalling();
        }

    }

    public void tickDespawn() {
        if (this.isDespawnWhenDistant() && (this.tickCount >= 600 || MobUtil.projectileDespawnAnd(this.getOwner(), this, 16))) {
            this.discard();
        }
        if (this.getHitTrigger()) {
            ++hitTick;
            if (hitTick == 1) {
                this.level().broadcastEntityEvent(this, (byte) 3);
            } else if (hitTick > 1) {
                this.discard();
            }
        }
    }

    private void resetPiercedEntities() {
        if (this.piercedAndKilled != null)
            this.piercedAndKilled.clear();

        if (this.piercingIgnore != null)
            this.piercingIgnore.clear();
    }

    public void makeParticles() {
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        if (this.getPierceLevel() > 0) {
            if (this.piercingIgnore == null)
                this.piercingIgnore = new IntOpenHashSet(5);

            if (this.piercedAndKilled == null)
                this.piercedAndKilled = Lists.newArrayListWithCapacity(5);

            if (this.piercingIgnore.size() >= this.getPierceLevel() + 1) {
                this.setHitTrigger(true);
                return;
            }

            this.piercingIgnore.add(entity.getId());
        }

        if (entity.hurt(this.damageSource, (float) this.getBaseDamage())) {

            if (entity instanceof LivingEntity livingentity) {

                this.doPostHurtEffects(livingentity);


                if (!entity.isAlive() && this.piercedAndKilled != null) {
                    this.piercedAndKilled.add(livingentity);
                }
            }

//            this.playSound(this.soundEvent, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
            if (this.getPierceLevel() <= 0) {
                this.setHitTrigger(true);
            } else this.level().broadcastEntityEvent(this, (byte) 3);
        }
        this.playSound(this.getImpactSound(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        super.onHitBlock(result);
        resetPiercedEntities();
        Vec3 vec3 = result.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        this.setDeltaMovement(vec3);
        Vec3 vec31 = vec3.normalize().scale(0.05F);
        this.setPosRaw(this.getX() - vec31.x, this.getY() - vec31.y, this.getZ() - vec31.z);
        this.playSound(this.getImpactSound(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
        this.setPierceLevel((byte)0);
    }

    @Override
    protected void onHit(@NotNull HitResult result) {
        super.onHit(result);
        if (this.getPierceLevel() <= 0) {
            this.setHitTrigger(true);
        }
    }

    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(this.level(), this, startVec, endVec, this.getBoundingBox().inflate(1).expandTowards(this.getDeltaMovement()).inflate(1), this::canHitEntity);
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity target) {
        return !(target instanceof BasePlantProjectile) /*&& MobUtil.canHitEnemy(this.getOwner(), target)*/ &&
                (piercingIgnore == null || !piercingIgnore.contains(target.getId())) && !ignoredEntities.contains(target.getId()) &&
                super.canHitEntity(target);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putDouble("BaseDamage", this.getBaseDamage());
        tag.putInt("Knockback", this.getKnockback());
        tag.putInt("PiercingLevel", this.getPierceLevel());
        tag.putBoolean("HitTriggered", this.getHitTrigger());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("BaseDamage", 99))
            this.setBaseDamage(tag.getDouble("BaseDamage"));
        this.setKnockback(tag.getInt("Knockback"));
        this.setPierceLevel(tag.getInt("PiercingLevel"));
        this.setHitTrigger(tag.getBoolean("HitTriggered"));
    }

    protected void doPostHurtEffects(LivingEntity pLiving) {
        Entity entity = this.getEffectSource();

        for(MobEffectInstance mobeffectinstance : this.potion.getEffects()) {
            pLiving.addEffect(new MobEffectInstance(mobeffectinstance.getEffect(), Math.max(mobeffectinstance.mapDuration((p_268168_)
                    -> p_268168_ / 8), 1), mobeffectinstance.getAmplifier(), mobeffectinstance.isAmbient(), mobeffectinstance.isVisible()), entity);
        }

        if (!this.effects.isEmpty()) {
            for(MobEffectInstance mobeffectinstance1 : this.effects) {
                pLiving.addEffect(mobeffectinstance1, entity);
            }
        }
    }
}
