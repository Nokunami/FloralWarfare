package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractShootingShroom;

public class PuffShroom extends AbstractShootingShroom {

    public PuffShroom(EntityType<? extends PuffShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.puffShroom);
    }

    //    @Override
//    public float getEyeHeight(@NotNull Pose pose) {
//        return this.getDimensions(pose).height * 0.45F;
//    }

    @Override
    protected float getStandingEyeHeight(Pose pPose, EntityDimensions pDimensions) {
        return pDimensions.height * 0.45F;
    }
}
