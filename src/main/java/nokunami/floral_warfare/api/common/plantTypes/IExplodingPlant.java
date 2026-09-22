package nokunami.floral_warfare.api.common.plantTypes;

import nokunami.floral_warfare.api.common.IHaveCooldown;
import nokunami.floral_warfare.api.common.ai.IFWAction;

public interface IExplodingPlant extends IFWAction, IHaveCooldown {

    boolean isPrimed();
    void setPrimed(boolean primed);

    int getFuseTime();
    void setFuseTime(int time);

    boolean isManuallyActivated();
    void setManuallyActivated(boolean activated);

    void fuseSound();

//    @Deprecated void performAttack(double damage);

    double getExplodeAttackDamage();

    void explode(double damage);

    void spawnLingeringCloud();
}