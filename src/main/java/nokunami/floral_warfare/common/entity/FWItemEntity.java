package nokunami.floral_warfare.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

public class FWItemEntity extends ItemEntity {
    private static final EntityDataAccessor<Optional<UUID>> SYNCED_TARGET = SynchedEntityData.defineId(FWItemEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final int LIFETIME = 6000;
    private static final int INFINITE_PICKUP_DELAY = 32767;
    private static final int INFINITE_LIFETIME = -32768;

    public FWItemEntity(EntityType<? extends ItemEntity> type, Level level) {
        super(type, level);
        noCulling = true;
        setGlowingTag(true);
    }

    public FWItemEntity(Level pLevel, double pPosX, double pPosY, double pPosZ, ItemStack pItemStack) {
        this(pLevel, pPosX, pPosY, pPosZ, pItemStack, pLevel.random.nextDouble() * 0.2D - 0.1D, 0.2D, pLevel.random.nextDouble() * 0.2D - 0.1D);
    }

    public FWItemEntity(Level level, double pX, double pY, double pZ, ItemStack stack, double dX, double dY, double dZ) {
        this(FWEntityTypes.Misc.FW_ITEM.get(), level);
        setPos(pX, pY, pZ);
        setDeltaMovement(dX, dY, dZ);
        setItem(stack);
        lifespan = (stack.getItem() == null ? LIFETIME : stack.getEntityLifespan(level));
    }

    public static FWItemEntity drop(Level level, Entity entity, ItemStack stack) {
        var item = new FWItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack);
        item.setUnlimitedLifetime();

        if (entity instanceof ItemEntity itemEntity) {
            if (itemEntity.getOwner() instanceof Player player) {
                item.setPickUpDelay(40);
                item.setThrower(player.getUUID());
                float f7 = 0.3F;
                float f8 = Mth.sin(player.getXRot() * Mth.DEG_TO_RAD);
                float f2 = Mth.cos(player.getXRot() * Mth.DEG_TO_RAD);
                float f3 = Mth.sin(player.getYRot() * Mth.DEG_TO_RAD);
                float f4 = Mth.cos(player.getYRot() * Mth.DEG_TO_RAD);
                float f5 = player.getRandom().nextFloat() * Mth.TWO_PI;
                float f6 = 0.02F * player.getRandom().nextFloat();
                item.setDeltaMovement((double)(-f3 * f2 * f7) + Math.cos(f5) * (double)f6, -f8 * f7 + 0.1F + (player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.1F, (double)(f4 * f2 * f7) + Math.sin((double)f5) * (double)f6);
            }
        }
        return item;
    }

    @Nullable
    public static FWItemEntity spawnFWItem(Level level, Vec3 pos, ItemStack stack, Consumer<FWItemEntity> consumer) {
        if (stack.isEmpty() || level.isClientSide()) {
            return null;
        } else {
            var fwItemEntity = new FWItemEntity(level, pos.x(), pos.y(), pos.z(), stack);
            fwItemEntity.setDefaultPickUpDelay();
            fwItemEntity.setUnlimitedLifetime();
            if (consumer != null) consumer.accept(fwItemEntity);

            level.addFreshEntity(fwItemEntity);
            return fwItemEntity;
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SYNCED_TARGET, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (getSyncedTargetUUID() != null)
            tag.putUUID("SyncedTarget", getSyncedTargetUUID());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SyncedTarget"))
            setSyncedTargetUUID(tag.getUUID("SyncedTarget"));
    }

    public void setSyncedTargetUUID(UUID uuid) { entityData.set(SYNCED_TARGET, Optional.ofNullable(uuid)); }
    @Nullable public UUID getSyncedTargetUUID() { return entityData.get(SYNCED_TARGET).orElse(null); }

    @Override public boolean hurt(@NotNull DamageSource source, float amount) { return false; }

    @Override public boolean isOnFire() { return false; }

//    @Override
//    public boolean hasCustomOutlineRendering(Player player) {
//        var uuid1 = player.getUUID();
//        var uuid2 = getSyncedTargetUUID();
//        return uuid1.equals(uuid2);
//    }
}