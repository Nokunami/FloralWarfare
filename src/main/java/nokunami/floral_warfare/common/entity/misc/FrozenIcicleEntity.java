package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;

public class FrozenIcicleEntity extends Entity {
    private static final EntityDataAccessor<Optional<UUID>> TRAPPED_ENTITY = SynchedEntityData.defineId(FrozenIcicleEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    public FrozenIcicleEntity(EntityType<? extends FrozenIcicleEntity> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData() {
        entityData.define(TRAPPED_ENTITY, Optional.empty());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
    }

    public @Nullable UUID getTrappedEntity() { return entityData.get(TRAPPED_ENTITY).orElse(null); }
    public void getTrappedEntity(@Nullable UUID uuid) { entityData.set(TRAPPED_ENTITY, Optional.ofNullable(uuid)); }
}
