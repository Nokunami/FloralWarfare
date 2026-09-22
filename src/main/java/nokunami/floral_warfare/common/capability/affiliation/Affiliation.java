package nokunami.floral_warfare.common.capability.affiliation;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

public class Affiliation {
    boolean isZombieSide = false;

    public boolean isPlantSide() { return !isZombieSide; }
    public boolean isZombieSide() { return isZombieSide; }

    public static boolean isAlliedWithZombies(Entity entity) {
        var cap = entity.getCapability(AffilationCap.CAP);
        var opt = cap.resolve();
        if (cap.isPresent()) return opt.orElseGet(Affiliation::new).isZombieSide();
        return false;
    }

    public void save(CompoundTag tag) { tag.putBoolean("AffiliatedWithZombies", isZombieSide); }
    public void load(CompoundTag tag) { isZombieSide = tag.getBoolean("AffiliatedWithZombies"); }
}
