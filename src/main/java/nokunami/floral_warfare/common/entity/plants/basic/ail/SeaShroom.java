package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class SeaShroom extends PuffShroom {

    public SeaShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.45F;
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.seaShroom, PacketCooldown.seaShroom)
                .setWithConfig(plantPropertiesConfig().seaShroom)
                ;
    }
}