package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class SeaShroom extends PuffShroom {

    public SeaShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().seaShroom)
                ;
    }
}