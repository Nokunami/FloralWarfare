package nokunami.floral_warfare.api;

import nokunami.floral_warfare.common.entity.ActionProperties;

public interface IPlantAction {

    /**
     * Configuration for attack animation.
     */
    ActionProperties actConfig();

    default int getActInterval() { return actConfig().getActInterval(); }

    default int getDefaultActionDelay() { return actConfig().getDefaultActTick(); }

    default int getMinActionDelay() { return actConfig().getMinActSpeed(); }

    default int getMaxActionDelay() { return actConfig().getMaxActSpeed(); }

    default boolean repeatActionAnim() { return actConfig().repeatAnim(); }

    default int getAnimDelay() { return actConfig().animDelay(); }
}
