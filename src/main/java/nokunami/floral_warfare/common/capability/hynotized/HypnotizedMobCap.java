package nokunami.floral_warfare.common.capability.hynotized;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import nokunami.floral_warfare.FloralWarfare;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class HypnotizedMobCap implements ICapabilityProvider, ICapabilitySerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("hypnotized_cap");
    public static Capability<HypnotizedMob> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private HypnotizedMob hypnotizedMob = null;
    private final LazyOptional<HypnotizedMob> opt = LazyOptional.of(this::create);
//    private final LivingEntity livingEntity;

//    public CAbilityCap(LivingEntity living) {
//        livingEntity = living;
//    }

    private HypnotizedMob create() {
        return hypnotizedMob == null ? hypnotizedMob = new HypnotizedMob() : hypnotizedMob;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap) {
        return cap == CAP ? opt.cast() : LazyOptional.empty();
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return getCapability(cap);
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        create().save(tag);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) { create().load(nbt); }

    public static void addCap(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof LivingEntity entity) {
            if (!event.getObject().getCapability(HypnotizedMobCap.CAP).isPresent()) {
                event.addCapability(ID, new HypnotizedMobCap());
            }
        }
    }
}
