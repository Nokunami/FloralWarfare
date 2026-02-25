package nokunami.floral_warfare.api.plantTypes;

import nokunami.floral_warfare.api.IPlantAction;

public interface IRangedAttacker extends IPlantAction {

    int getShotAmount();

    void setShotAmount(int amount);

    int getDefaultShotAmount();

    default boolean getChamberPersistence() { return false; }

    void prepareAttack();

    void performAttack(double damage);

    void postAttack();
}