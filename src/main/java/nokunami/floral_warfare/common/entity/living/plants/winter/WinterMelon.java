package nokunami.floral_warfare.common.entity.living.plants.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.arma.AbstractLobbingPlants;

public class WinterMelon extends AbstractLobbingPlants {

    public WinterMelon(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.winterMelon);
    }
}
