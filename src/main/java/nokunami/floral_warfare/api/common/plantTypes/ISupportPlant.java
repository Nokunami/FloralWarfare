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

    @Deprecated default List<LivingEntity> getSearchTarget() { return List.of(); }

    LivingEntity getSupportTarget();

    void setSupportTarget(LivingEntity healingTarget);

    @Deprecated default boolean targetsForHeal() { return false; }

    @Deprecated default boolean targetsForEffect() { return false; }

    @Deprecated default boolean targetsForRevive() { return false; }

    @Deprecated default void healTargets() { }

    @Deprecated default void effectTargets() { }

    @Deprecated default void reviveTargets() { }
}
