package nokunami.floral_warfare.common.capability.affiliation;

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
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AffilationCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("affiliation");
    public static Capability<Affiliation> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private Affiliation plantHiding = null;
    private final LazyOptional<Affiliation> optional = LazyOptional.of(this::create);

    private Affiliation create() {
        if(plantHiding == null) plantHiding = new Affiliation();
        return plantHiding;
    }

    @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == CAP) return optional.cast();
        return LazyOptional.empty();
    }

    @Override public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        create().save(nbt);
        return nbt;
    }

    @Override public void deserializeNBT(CompoundTag nbt) { create().load(nbt); }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        var entity = event.getObject();
        if (entity instanceof Player) {
            if (!entity.getCapability(AffilationCap.CAP).isPresent())
                event.addCapability(ID, new AffilationCap());
        }
    }
}
