package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;

public class WallNut extends AbstractWallPlant {

    public WallNut(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.wallNut);
    }
}
