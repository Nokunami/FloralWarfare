package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.AbstractShroom;

public class ScaredyShroom extends AbstractShroom {

    public ScaredyShroom(EntityType<? extends AbstractShroom> type, Level level) {
        super(type, level);
        setSunCost(1);
    }
}