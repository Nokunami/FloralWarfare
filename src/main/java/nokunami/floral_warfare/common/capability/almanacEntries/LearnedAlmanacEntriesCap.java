package nokunami.floral_warfare.common.capability.almanacEntries;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class LearnedAlmanacEntriesCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("learned_almanac_entries");
    public static Capability<LearnedAlmanacEntries> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private LearnedAlmanacEntries entries = null;
    private final LazyOptional<LearnedAlmanacEntries> optional = LazyOptional.of(this::create);
    private final LivingEntity livingEntity;

    public LearnedAlmanacEntriesCap(LivingEntity living) { livingEntity = living; }

    private LearnedAlmanacEntries create() {
        if(entries == null) entries = new LearnedAlmanacEntries();
        return entries;
    }

    @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == CAP) return optional.cast();
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        create().save(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        create().load(nbt);
    }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        var entity = event.getObject();
        if (entity instanceof Player player) {
            if (!entity.getCapability(CAP).isPresent())
                event.addCapability(ID, new LearnedAlmanacEntriesCap(player));
        }
    }
}
