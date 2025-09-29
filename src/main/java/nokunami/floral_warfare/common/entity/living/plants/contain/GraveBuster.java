package nokunami.floral_warfare.common.entity.living.plants.contain;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class GraveBuster extends AbstractPlant {

    public GraveBuster(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.graveBuster);
    }
}
