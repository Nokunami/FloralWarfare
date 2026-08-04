package nokunami.floral_warfare.common.capability.infiNutProtection;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class InfiNutProtection {
    private LivingEntity entity;
    private UUID protectorUUID;

    public static @NotNull InfiNutProtection instance(LivingEntity entity) {
//        if (entity instanceof IConcealMint) {
//            var cap = entity.getCapability(InfiNutProtectionCap.CAP);
//            var opt = cap.resolve();
//            if (cap.isPresent())
//                return opt.orElseGet(() -> new InfiNutProtection(entity));
//        }
//        return null;
        return entity.getCapability(InfiNutProtectionCap.CAP).orElseGet(() -> new InfiNutProtection(entity));
    }

    public InfiNutProtection(LivingEntity living) {
        entity = living;
    }

    private ServerLevel level() { return (ServerLevel) entity.level(); }

    public void setProtectorUUID(UUID uuid) { protectorUUID = uuid; }
    public UUID getProtectorUUID() { return protectorUUID; }

    public Entity getProtector() { return level().getEntity(protectorUUID); }

    public void save(CompoundTag tag) {
        if (getProtectorUUID() != null)
            tag.putUUID("ProtectorUUID", getProtectorUUID());
    }
    public void load(CompoundTag tag) {
        if (tag.contains("ProtectorUUID"))
            setProtectorUUID(tag.getUUID("ProtectorUUID"));
    }

    public void divertDamageToProtector(LivingHurtEvent event) {
        var source = event.getSource();
        var damage = event.getAmount();
        getProtector().hurt(source, damage);
        event.setCanceled(true);
    }
}