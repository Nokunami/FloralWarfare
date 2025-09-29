package nokunami.floral_warfare.api;

public interface IRangedAttacker {

    int getAnimationDelay();

    int getShootingInterval();

    int getShotAmount();

    void setShotAmount(int amount);

    int getDefaultShotAmount();

    void performRangedAttack();
}
