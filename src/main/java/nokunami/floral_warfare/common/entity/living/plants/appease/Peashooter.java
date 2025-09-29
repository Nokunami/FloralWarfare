package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;

public class Peashooter extends AbstractPeashooter {
    public Peashooter(EntityType<? extends Peashooter> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.peashooter);
    }
}
