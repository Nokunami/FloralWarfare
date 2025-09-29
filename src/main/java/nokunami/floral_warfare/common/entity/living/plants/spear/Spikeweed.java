package nokunami.floral_warfare.common.entity.living.plants.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class Spikeweed extends AbstractPlant {

    public Spikeweed(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.spikeweed);
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
