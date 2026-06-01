package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class Spikeweed extends BasePlant {

    public Spikeweed(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.spikeweed, PacketCooldown.spikeweed);
    }
}
