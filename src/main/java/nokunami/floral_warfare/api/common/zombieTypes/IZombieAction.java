package nokunami.floral_warfare.api.common.zombieTypes;

import nokunami.floral_warfare.api.common.ai.IFWAction;

public interface IZombieAction extends IFWAction {

    // ----- [STATUS]

    int getAmmoAmount();
    void setAmmoAmount(int amount);
}