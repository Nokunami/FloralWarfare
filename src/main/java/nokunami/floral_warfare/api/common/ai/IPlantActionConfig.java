package nokunami.floral_warfare.api.common.ai;

import nokunami.floral_warfare.common.entity.plants.BasePlant;

public interface IPlantActionConfig {

    BasePlant plant();
    int animDelay();
    boolean actionState();
    boolean repeatAnim();
    int getMinActDelay();
    int getMaxActSpeed();
    int getActInterval();
    int getDefaultActTick();
    int preActionDelay();
    int postActionDelay();
    int actionDelay();

    IPlantActionConfig build();
}
