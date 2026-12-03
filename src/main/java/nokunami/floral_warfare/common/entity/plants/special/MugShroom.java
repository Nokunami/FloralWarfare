package nokunami.floral_warfare.common.entity.plants.special;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;

public class MugShroom extends BasePlant {

    public MugShroom(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public PlantInfo plantInfo() {
        return null;
    }
}
