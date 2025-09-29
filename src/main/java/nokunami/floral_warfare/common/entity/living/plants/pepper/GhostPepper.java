package nokunami.floral_warfare.common.entity.living.plants.pepper;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import org.jetbrains.annotations.NotNull;

public class GhostPepper extends AbstractExplodingPlant {
    protected static final EntityDataAccessor<Integer> LIFETIME = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.INT);

    public GhostPepper(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(LIFETIME, 201);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HauntTimeLeft", this.getLifetime());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setLifetime(tag.getInt("HauntTimeLeft"));
    }

    public int getLifetime() {
        return this.entityData.get(LIFETIME);
    }
    public void setLifetime(int time) {
        this.entityData.set(LIFETIME, time);
    }

    @Override
    protected void explode() {
        super.explode();
    }

    @Override
    public boolean canBeAffected(@NotNull MobEffectInstance instance) {
        return false;
    }

    @Override
    public boolean attackable() {
        return false;
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getLifetime() < 200) {
            this.setLifetime(this.getLifetime() - 1);
            this.setPrimed(true);
        }
        if (this.getLifetime() <= 0) tickDeath();
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (this.isPrimed()) sendExplosionEvent();
        super.die(source);
    }

    @Override
    protected void tickDeath() {
        super.tickDeath();
    }
}
