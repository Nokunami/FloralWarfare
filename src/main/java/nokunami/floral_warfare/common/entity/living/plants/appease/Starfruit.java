package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class Starfruit extends BasePlant {

    public Starfruit(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.starfruit);
    }
}
