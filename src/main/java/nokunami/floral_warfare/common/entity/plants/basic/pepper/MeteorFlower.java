package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class MeteorFlower extends BasePlant {

    public MeteorFlower(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }
}