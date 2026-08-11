package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class SnowPea extends AbstractPeashooter {

    public SnowPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setPeaType(-1);
    }

    @Override
    public PlantInfo plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantInfoConfig().snowPea)
                .visuallyShake(false);
    }
}
