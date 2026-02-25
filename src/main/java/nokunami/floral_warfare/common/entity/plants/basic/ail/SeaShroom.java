package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;

public class SeaShroom extends AbstractRangedShroom {

    public SeaShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.seaShroom);
    }

    @Override
    protected float getStandingEyeHeight(Pose pPose, EntityDimensions pDimensions) {
        return pDimensions.height * 0.45F;
    }

    @Override
    public void postAttack() {

    }
}
