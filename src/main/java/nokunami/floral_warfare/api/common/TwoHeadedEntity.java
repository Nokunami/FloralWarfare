package nokunami.floral_warfare.api.common;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
//import nokunami.floral_warfare.common.entity.ai.control.SecondaryLookControl;

public interface TwoHeadedEntity {

    default float getViewXRot(Entity entity) {
        return entity.tickCount == 1.0F ? entity.getXRot() : Mth.lerp(entity.tickCount, entity.xRotO, entity.getXRot());
    }

    default float getViewYRot(Entity entity) {
        return entity.tickCount == 1.0F ? entity.getYRot() : Mth.lerp(entity.tickCount, entity.yRotO, entity.getYRot());
    }

//    SecondaryLookControl<?> getSecondaryLookControl();
}
