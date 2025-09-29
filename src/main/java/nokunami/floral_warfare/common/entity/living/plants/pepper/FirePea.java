package nokunami.floral_warfare.common.entity.living.plants.pepper;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;

public class FirePea extends AbstractPeashooter {

    public FirePea(EntityType<? extends FirePea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.firePea);
        setPeaType(2);
    }
}
