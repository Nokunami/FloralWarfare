package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ZombieLimbPart extends Entity {
    protected static final EntityDataAccessor<Boolean> LEFT = SynchedEntityData.defineId(ZombieLimbPart.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<CompoundTag> ZOMBIE = SynchedEntityData.defineId(ZombieLimbPart.class, EntityDataSerializers.COMPOUND_TAG);
    protected static final EntityDataAccessor<String> HOST_ID = SynchedEntityData.defineId(ZombieLimbPart.class, EntityDataSerializers.STRING);

    public ZombieLimbPart(EntityType<?> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData() {
        entityData.define(LEFT, false);
        entityData.define(ZOMBIE, new CompoundTag());
        entityData.define(HOST_ID, "");
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        setLeftHanded(tag.getBoolean("IsLeftHanded"));
        if (tag.contains("Zombie", 10)) setZombie(tag.getCompound("Zombie"));
        setHostId(tag.getString("HostID"));
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        tag.putBoolean("IsLeftHanded", isLeftHanded());
        if (!getZombie().isEmpty()) tag.put("Zombie", getZombie());
        tag.putString("HostID", getHostId());
    }

    public boolean isLeftHanded() { return entityData.get(LEFT); }
    public void setLeftHanded(boolean b) { entityData.set(LEFT, b); }

    public CompoundTag getZombie() { return entityData.get(ZOMBIE); }
    public void setZombie(CompoundTag tag) { entityData.set(ZOMBIE, tag); }

    public String getHostId() { return entityData.get(HOST_ID); }
    public void setHostId(String s) { entityData.set(HOST_ID, s); }
}