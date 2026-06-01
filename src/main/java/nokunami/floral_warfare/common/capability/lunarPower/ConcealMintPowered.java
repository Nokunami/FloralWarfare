package nokunami.floral_warfare.common.capability.lunarPower;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.api.common.IConcealMint;

import javax.annotation.Nullable;

public class ConcealMintPowered {
    private boolean empowered;

    public void setEmpowered(boolean set) { empowered = set; }
    public boolean isEmpowered() { return empowered; }

    public void loadFrom(ConcealMintPowered source) { empowered = source.empowered; }

    public void save(CompoundTag tag) { tag.putBoolean("ConcealMintPowered", isEmpowered()); }
    public void load(CompoundTag tag) { setEmpowered(tag.getBoolean("ConcealMintPowered")); }

    @Nullable
    public static ConcealMintPowered instance(Entity entity) {
        if (entity instanceof IConcealMint) {
            var cap = entity.getCapability(ConcealMintCap.CAP);
            var opt = cap.resolve();
            if (cap.isPresent()) {
                return opt.orElseGet(ConcealMintPowered::new);
            }
        }
        return null;
    }
}
