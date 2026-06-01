package nokunami.floral_warfare.common.capability.hynotized;

import net.minecraft.nbt.CompoundTag;

import javax.annotation.Nullable;
import java.util.UUID;

public class HypnotizedMob {
    @Nullable UUID source;

    public @Nullable UUID getSource() { return source; }
    public void setSource(@Nullable UUID uuid) { source = uuid; }

    public void save(CompoundTag tag) {
        if (getSource() != null) tag.putUUID("hypnotizedSource", getSource());
    }

    public void load(CompoundTag tag) {
        if (tag.contains("hypnotizedSource")) setSource(tag.getUUID("hypnotizedSource"));
    }
}