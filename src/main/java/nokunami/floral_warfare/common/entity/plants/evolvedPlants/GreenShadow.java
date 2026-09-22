package nokunami.floral_warfare.common.entity.plants.evolvedPlants;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;

public class GreenShadow extends EvolvedPlant {

    public GreenShadow(EntityType<? extends EvolvedPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean closerThan(Entity pEntity, double pDistance) {
        return super.closerThan(pEntity, pDistance);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }
}
