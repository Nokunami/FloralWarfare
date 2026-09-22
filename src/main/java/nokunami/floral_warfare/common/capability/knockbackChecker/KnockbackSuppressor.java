package nokunami.floral_warfare.common.capability.knockbackChecker;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class KnockbackSuppressor {
    boolean suppress;

    public static @NotNull KnockbackSuppressor instance(LivingEntity entity) {
        return entity.getCapability(KnockbackSuppressorCap.CAP).orElseGet(KnockbackSuppressor::new);
    }

    public void setSuppressKnockback(boolean b) { suppress = b; }
    public boolean suppressKnockback() { return suppress; }

    public void save(CompoundTag tag) { }
    public void load(CompoundTag tag) { }
}
