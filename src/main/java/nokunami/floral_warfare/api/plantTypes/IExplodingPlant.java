package nokunami.floral_warfare.api.plantTypes;

import nokunami.floral_warfare.api.IPlantAction;

public interface IExplodingPlant extends IPlantAction {

    boolean isPrimed();

    void setPrimed(boolean primed);

    int getFuseTime();

    void setFuseTime(int time);

    int getExplodeTime();

    void setExplodeTime(int time);

    int getExplosionCooldown();

    void setExplosionCooldown(int time);

    int getDefaultExplosionCooldown();

    void setDefaultExplosionCooldown(int time);

    boolean isManuallyActivated();

    void setManuallyActivated(boolean activated);

    int getAttackInterval();

    void fuseSound();

    void performAttack(double damage);

    double getExplodeAttackDamage();

    void explode(double damage);

    void spawnLingeringCloud();
}