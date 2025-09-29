package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.living.plants.SunProducingPlant;

public class SunShroom extends SunProducingPlant {
    public int growthTick;

    public SunShroom(EntityType<? extends SunProducingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.sunShroom);
        setSleepingTime(PlantSleepingTime.DAY);
    }

    @Override
    public void tick() {
        super.tick();
    }
}
