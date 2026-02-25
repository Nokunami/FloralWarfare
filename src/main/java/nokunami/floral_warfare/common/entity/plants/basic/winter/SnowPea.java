package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;

public class SnowPea extends AbstractPeashooter {
    public SnowPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.snowPea);
        setFrostWalker(2);
        setPeaType(-1);
    }
}
