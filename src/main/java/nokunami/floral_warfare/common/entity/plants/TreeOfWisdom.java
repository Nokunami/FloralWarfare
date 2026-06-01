package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantProperties;

public class TreeOfWisdom extends BasePlant {

    public TreeOfWisdom(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties();
    }
}