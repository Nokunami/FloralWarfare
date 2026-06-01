package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;
import nokunami.floral_warfare.common.entity.PlantProperties;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/// Referenced from Dungeon Now Loading's FairkeeperBossPartEntity.java
public class PlantPartEntity extends BasePlant {
    protected static final EntityDataAccessor<Optional<UUID>> PARENT_UUID = SynchedEntityData.defineId(PlantPartEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    public PlantPartEntity(EntityType<? extends BasePlant> type, LivingEntity parent) {
        super(type, parent.level());
        this.setParent(parent);
        this.setPersistenceRequired();
    }

    public PlantPartEntity(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PARENT_UUID, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.getParentUUID() != null)
            tag.putUUID("ParentUUID", this.getParentUUID());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("ParentUUID"))
            this.setParentUUID(tag.getUUID("ParentUUID"));
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties();
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (this.getParent() != null && this.getParent() instanceof LivingEntity parent)
            return parent.hurt(source, amount);
        else return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity entity) {
        if (this.getParent() != null && this.getParent() instanceof LivingEntity parent)
            return parent.doHurtTarget(entity);
        else return super.doHurtTarget(entity);
    }

    @Override
    public void setLastHurtMob(@NotNull Entity entity) {
        if (this.getParent() != null && this.getParent() instanceof LivingEntity parent)
            parent.setLastHurtMob(entity);
        else super.setLastHurtMob(entity);
    }

    @Override
    public void setLastHurtByMob(@Nullable LivingEntity entity) {
        if (this.getParent() != null && this.getParent() instanceof LivingEntity parent)
            parent.setLastHurtByMob(entity);
        else super.setLastHurtByMob(entity);
    }

    @Override
    public void setLastHurtByPlayer(@Nullable Player player) {
        if (this.getParent() != null && this.getParent() instanceof LivingEntity parent)
            parent.setLastHurtByPlayer(player);
        else super.setLastHurtByPlayer(player);
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean isInWall() {
        return false;
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
    }

    @Override
    public void push(@NotNull Entity entity) {
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPushedByFluid(FluidType type) {
        return false;
    }

    @Override
    public boolean canChangeDimensions() {
        return false;
    }

    @Override
    protected void handleNetherPortal() {
        super.handleNetherPortal();
    }

    public void offsetPos(double xOffset, double yOffset, double zOffset) {
        double x = this.getX();
        double y = this.getY();
        double z = this.getZ();
        if (this.getParent() != null) {
            x = this.getParent().getX();
            y = this.getParent().getY();
            z = this.getParent().getZ();
        }
        this.setPos(x + xOffset, y + yOffset, z + zOffset);
    }

    @Nullable
    public UUID getParentUUID() {
        return this.entityData.get(PARENT_UUID).orElse(null);
    }
    public void setParentUUID(@Nullable UUID uuid) {
        this.entityData.set(PARENT_UUID, Optional.ofNullable(uuid));
    }

    public Entity getParent() {
        UUID uuid = this.getParentUUID();
        if (uuid != null && !this.level().isClientSide) {
            return ((ServerLevel) this.level()).getEntity(uuid);
        }
        return null;
    }
    public void setParent(Entity entity) {
        this.setParentUUID(entity.getUUID());
    }
}