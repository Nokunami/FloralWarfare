package nokunami.floral_warfare.common.entity.living.plants.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;

public class Snowpea extends AbstractPeashooter {
    public Snowpea(EntityType<? extends Snowpea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.snowPea);
        setFrostWalker(2);
        setPeaType(-1);
    }
}
