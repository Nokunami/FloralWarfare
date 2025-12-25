package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public abstract class AbstractShroom extends BasePlant {

    public AbstractShroom(EntityType<? extends AbstractShroom> type, Level level) {
        super(type, level);
    }
}
