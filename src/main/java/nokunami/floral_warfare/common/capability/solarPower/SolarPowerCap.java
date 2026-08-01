package nokunami.floral_warfare.common.capability.solarPower;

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
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class SolarPowerCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("solar_power");
    public static Capability<SolarBank> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private SolarBank solarPower = null;
    private final LazyOptional<SolarBank> optional = LazyOptional.of(this::createSolarPower);
    private final LivingEntity livingEntity;

    public SolarPowerCap(LivingEntity living) { livingEntity = living; }

    private SolarBank createSolarPower() {
        if(solarPower == null) solarPower = new SolarBank(livingEntity);
        return solarPower;
    }

    @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == CAP) return optional.cast();
        return LazyOptional.empty();
    }

    @Override public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        createSolarPower().save(tag);
        return tag;
    }

    @Override public void deserializeNBT(CompoundTag tag) { createSolarPower().load(tag); }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        var entity = event.getObject();
        if (entity instanceof LivingEntity living && living instanceof ISolarPower) {
            if (!entity.getCapability(SolarPowerCap.CAP).isPresent()) {
                event.addCapability(ID, new SolarPowerCap(living));
            }
        }
    }
}