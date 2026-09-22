package nokunami.floral_warfare.common.capability.plantCommands;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlantCommandStorageCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("plant_command");
    public static Capability<PlantCommandStorage> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private PlantCommandStorage storage = null;
    private final LazyOptional<PlantCommandStorage> optional = LazyOptional.of(this::create);
    private final LivingEntity livingEntity;

    public PlantCommandStorageCap(LivingEntity living) { livingEntity = living; }

    private PlantCommandStorage create() {
        if(storage == null) storage = new PlantCommandStorage();
        return storage;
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
        if (entity instanceof Player player) {
            if (!entity.getCapability(CAP).isPresent()) {
                event.addCapability(ID, new PlantCommandStorageCap(player));
            }
        }
    }
}