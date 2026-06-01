package nokunami.floral_warfare.common.entity.plants.special;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class MugShroom extends BasePlant {

    public MugShroom(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public PlantProperties plantProperties() {
        return null;
    }
}
