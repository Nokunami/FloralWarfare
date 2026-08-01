package nokunami.floral_warfare.common.capability.statusEffects;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import nokunami.floral_warfare.FloralWarfare;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class StatusEffectCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("status_effect");
    public static Capability<BuffStatusData> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private BuffStatusData buffStatusData = null;
    private final LazyOptional<BuffStatusData> optional = LazyOptional.of(this::create);
    private final LivingEntity livingEntity;

    public StatusEffectCap(LivingEntity living) { livingEntity = living; }

    private BuffStatusData create() {
        if(buffStatusData == null) buffStatusData = new BuffStatusData(livingEntity);
        return buffStatusData;
    }

    @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == CAP) return optional.cast();
        return LazyOptional.empty();
    }

    @Override public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        create().save(tag);
        return tag;
    }

    @Override public void deserializeNBT(CompoundTag tag) { create().load(tag); }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        var entity = event.getObject();
        if (entity instanceof LivingEntity living) {
            if (!entity.getCapability(CAP).isPresent()) {
                event.addCapability(ID, new StatusEffectCap(living));
            }
        }
    }
}
