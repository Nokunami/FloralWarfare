package nokunami.floral_warfare.api.common.plantTypes;

import nokunami.floral_warfare.api.common.IHaveCooldown;
import nokunami.floral_warfare.api.common.IPlantAction;

public interface IExplodingPlant extends IPlantAction, IHaveCooldown {

    boolean isPrimed();
    void setPrimed(boolean primed);

    int getFuseTime();
    void setFuseTime(int time);

//    int getExplosionCooldown();
//    void setExplosionCooldown(int time);

//    int getDefaultExplosionCooldown();
//    void setDefaultExplosionCooldown(int time);

    boolean isManuallyActivated();
    void setManuallyActivated(boolean activated);

    void fuseSound();

    void performAttack(double damage);

    double getExplodeAttackDamage();

    void explode(double damage);

    void spawnLingeringCloud();
}