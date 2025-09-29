package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;

public abstract class AbstractShroom extends AbstractPlant {

    public AbstractShroom(EntityType<? extends AbstractShroom> type, Level level) {
        super(type, level);
        setSleepingTime(PlantSleepingTime.DAY);
    }
}
