package nokunami.floral_warfare.common.entity.plants.basic.contain;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractShroom;

public class MagnetShroom extends AbstractShroom {

    public MagnetShroom(EntityType<? extends AbstractShroom> type, Level level) { super(type, level); }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.magnetShroom, PacketCooldown.magnetShroom);
    }
}