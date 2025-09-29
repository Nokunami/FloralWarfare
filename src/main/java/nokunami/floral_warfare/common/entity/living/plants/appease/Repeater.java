package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;

public class Repeater extends AbstractPeashooter {
    public Repeater(EntityType<? extends Repeater> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.repeater);
        setDefaultPeaAmount(2);
        setPeashootingInterval(3);
    }
}
