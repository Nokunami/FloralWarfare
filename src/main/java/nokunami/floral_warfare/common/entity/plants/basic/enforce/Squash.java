package nokunami.floral_warfare.common.entity.plants.basic.enforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class Squash extends BasePlant {

    public Squash(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .packet(PlantSunCost.squash, PacketCooldown.squash);
    }
}
