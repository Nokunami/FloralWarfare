package nokunami.floral_warfare.common.entity.plants.evolvedPlants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;

public class WarfareSunflower extends EvolvedPlant {

    public WarfareSunflower(EntityType<? extends WarfareSunflower> type, Level level) {
        super(type, level);
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo();
    }
}