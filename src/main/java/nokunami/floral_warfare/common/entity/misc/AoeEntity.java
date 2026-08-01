package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public class AoeEntity extends Entity implements TraceableEntity {
    private static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(AoeEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(AoeEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> LIMIT = SynchedEntityData.defineId(AoeEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> RADIUS = SynchedEntityData.defineId(AoeEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Optional<UUID>> OWNER_UUID = SynchedEntityData.defineId(AoeEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    public AoeEntity(EntityType<?> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData() {
        entityData.define(DURATION, 0);
        entityData.define(DAMAGE, 0F);
        entityData.define(LIMIT, 0);
        entityData.define(OWNER_UUID, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        tag.putFloat("Duration", getDuration());
        tag.putFloat("Damage", getDamage());
        tag.putInt("Limit", getLimit());
        tag.putFloat("Radius", getRadius());
        if (getOwnerUUID() != null)
            tag.putUUID("OwnerUUID", getOwnerUUID());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        setDuration(tag.getInt("Duration"));
        setDamage(tag.getFloat("Damage"));
        setLimit(tag.getInt("Limit"));
        setRadius(tag.getFloat("Radius"));
        setOwnerUUID(tag.getUUID("OwnerUUID"));
    }

    public void setDuration(int duration) { entityData.set(DURATION, duration); }
    public int getDuration() { return entityData.get(DURATION); }

    public void setDamage(float damage) { entityData.set(DAMAGE, damage); }
    public float getDamage() { return entityData.get(DAMAGE); }

    public void setLimit(int limit) { entityData.set(LIMIT, limit); }
    public int getLimit() { return entityData.get(LIMIT); }
    public boolean isLimitless() { return getLimit() <= 0; }

    public void setRadius(float radius) { entityData.set(RADIUS, radius); }
    public float getRadius() { return entityData.get(RADIUS); }

    public void setOwnerUUID(@Nullable UUID uuid) { entityData.set(OWNER_UUID, Optional.ofNullable(uuid)); }
    public @Nullable UUID getOwnerUUID() { return entityData.get(OWNER_UUID).orElse(null); }

    public void setOwner(@Nullable Entity entity) {
        if (entity != null)
            setOwnerUUID(entity.getUUID());
    }
    @Override public @Nullable Entity getOwner() {
        return level() instanceof ServerLevel sLevel && getOwnerUUID() != null ? sLevel.getEntity(getOwnerUUID()) : null;
    }

    @Override public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}