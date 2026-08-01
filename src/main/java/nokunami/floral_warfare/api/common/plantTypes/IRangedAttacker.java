package nokunami.floral_warfare.api.common.plantTypes;

import nokunami.floral_warfare.api.common.ai.IFWAction;
@Deprecated
public interface IRangedAttacker extends IFWAction {

    // ----- [STATUS]

    @Deprecated default int getAmmoAmount() { return 0; }
    @Deprecated default void setAmmoAmount(int amount) { }

    @Deprecated default int getDefaultAmmoAmount() { return 0; }
    @Deprecated default void setDefaultAmmoAmount(int amount) { }

    @Deprecated default boolean resetAmmo() { return false; }

//    default boolean randomDelay() { return false; }
}