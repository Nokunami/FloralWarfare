package nokunami.floral_warfare.common.entity.living.plants.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public abstract class AbstractLobbingPlants extends AbstractPlant {

    public AbstractLobbingPlants(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
    }
}
