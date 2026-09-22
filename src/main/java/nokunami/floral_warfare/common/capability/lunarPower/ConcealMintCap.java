package nokunami.floral_warfare.common.capability.lunarPower;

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
import nokunami.floral_warfare.api.common.IConcealMint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ConcealMintCap implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static ResourceLocation ID = FloralWarfare.fwId("conceal_mint");
    public static Capability<ConcealMintPowered> CAP = CapabilityManager.get(new CapabilityToken<>() { });
    private ConcealMintPowered concealMint = null;
    private final LazyOptional<ConcealMintPowered> optional = LazyOptional.of(this::create);
    private final LivingEntity livingEntity;

    public ConcealMintCap(LivingEntity entity) { livingEntity = entity; }

    private ConcealMintPowered create() {
        if(concealMint == null) concealMint = new ConcealMintPowered(livingEntity);
        return concealMint;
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
        if (entity instanceof LivingEntity living && living instanceof IConcealMint) {
            if (!entity.getCapability(CAP).isPresent()) {
                event.addCapability(ID, new ConcealMintCap(living));
            }
        }
    }
}
