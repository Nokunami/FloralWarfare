package nokunami.floral_warfare.common.capability.hiding;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;
import net.neoforged.neoforge.common.util.INBTSerializable;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.common.IHidablePlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlantHidingCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("plant_hiding");
    public static Capabilities<PlantHiding> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private PlantHiding plantHiding = null;
    private final LazyOptional<PlantHiding> optional = LazyOptional.of(this::create);
    private final LivingEntity livingEntity;

    public PlantHidingCap(LivingEntity living) { livingEntity = living; }

    private PlantHiding create() {
        if(plantHiding == null) plantHiding = new PlantHiding(livingEntity);
        return plantHiding;
    }

    @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == CAP) return optional.cast();
        return LazyOptional.empty();
    }

    @Override
    public @Nullable Object getCapability(Object object, Object context) {
        return null;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.@NotNull Provider provider) {
        CompoundTag nbt = new CompoundTag();
        create().save(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
        create().load(nbt);
    }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        var entity = event.getObject();
        if (entity instanceof LivingEntity living && living instanceof IHidablePlant) {
            if (!entity.getCapability(PlantHidingCap.CAP).isPresent())
                event.addCapability(ID, new PlantHidingCap(living));
        }
    }
}
