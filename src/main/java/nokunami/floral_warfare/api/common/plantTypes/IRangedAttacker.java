package nokunami.floral_warfare.api.common.plantTypes;

import nokunami.floral_warfare.api.common.IPlantAction;

public interface IRangedAttacker extends IPlantAction {

    // ----- [STATUS]

    int getAmmoAmount();
    void setAmmoAmount(int amount);

    int getDefaultAmmoAmount();
    void setDefaultAmmoAmount(int amount);

    default boolean resetAmmo() { return false; }

    default boolean randomDelay() { return false; }
}