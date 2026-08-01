package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraftforge.entity.PartEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LegNode extends Entity {
    boolean isParent;
    LegNode[] childNodes;

    public LegNode(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public @Nullable PartEntity<?>[] getParts() {
        return super.getParts();
    }

    @Override public void defineSynchedData() {}

    @Override public void readAdditionalSaveData(@NotNull CompoundTag tag) {}
    @Override public void addAdditionalSaveData(@NotNull CompoundTag tag) {}
}
