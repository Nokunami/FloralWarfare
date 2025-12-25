package nokunami.floral_warfare.common.entity.living.plants.enforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class TangleKelp extends BasePlant {
    public TangleKelp(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.tangleKelp);
    }
}
