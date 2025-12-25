package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.SunProducingPlant;

public class Sunflower extends SunProducingPlant {

    public Sunflower(EntityType<? extends SunProducingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.sunflower);
        setDefaultSleepDelay(50);
        setSunAnim(15);
    }
}