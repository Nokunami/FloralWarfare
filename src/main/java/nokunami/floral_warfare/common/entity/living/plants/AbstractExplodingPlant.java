package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractExplodingPlant extends AbstractPlant {
    private static final EntityDataAccessor<Boolean> IS_PRIMED = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    public boolean hasExploded = false;
    public int explosionRadius = 3;
    public int tickPrime = 40;

    public AbstractExplodingPlant(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 8) {
            explode();
        }
        super.handleEntityEvent(pId);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_PRIMED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte("ExplosionRadius", (byte)this.explosionRadius);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ExplosionRadius", 99)) {
            this.explosionRadius = tag.getByte("ExplosionRadius");
        }
    }

    public boolean isPrimed() {
        return this.entityData.get(IS_PRIMED);
    }

    public void setPrimed(boolean primed) {
        this.entityData.set(IS_PRIMED, primed);
    }

    public int getTickPrimed() {
        return tickPrime;
    }

    public void setTickPrimed(int primed) {
        this.tickPrime = primed;
    }

    public void sendExplosionEvent() {
        this.level().broadcastEntityEvent(this, (byte) 8);
    }

    protected void explode() {
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (this.isPrimed() || this.tickPrime > 0) sendExplosionEvent();
        super.die(source);
    }
}
