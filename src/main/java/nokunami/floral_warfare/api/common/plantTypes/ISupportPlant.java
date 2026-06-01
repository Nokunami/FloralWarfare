package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.api.common.ISolarPower;

import java.util.List;

public interface ISupportPlant extends ISolarPower, IPlantAction {

    boolean isAbleToSupport();

    boolean shouldPathToTarget();

    boolean getSupportState();

    void setSupportState(boolean state);

    List<LivingEntity> getSearchTarget();

    LivingEntity getSupportTarget();

    void setSupportTarget(LivingEntity healingTarget);

    boolean targetsForHeal();

    boolean targetsForEffect();

    boolean targetsForRevive();

    void healTargets();

    void effectTargets();

    void reviveTargets();
}
