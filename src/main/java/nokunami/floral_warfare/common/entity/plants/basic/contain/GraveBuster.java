package nokunami.floral_warfare.common.entity.plants.basic.contain;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IWearablePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class GraveBuster extends BasePlant implements IWearablePlant {

    public GraveBuster(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public boolean setEntityOnShoulder(ServerPlayer player) {
        CompoundTag tag = new CompoundTag();
        tag.putString("id", getEncodeId());
        saveWithoutId(tag);
        if (player.setEntityOnShoulder(tag)) {
            discard();
            return true;
        } else return false;
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.graveBuster, PacketCooldown.graveBuster);
    }
}
