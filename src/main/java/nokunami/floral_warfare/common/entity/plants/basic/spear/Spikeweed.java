package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class Spikeweed extends BasePlant {

    public Spikeweed(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.spikeweed);
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
