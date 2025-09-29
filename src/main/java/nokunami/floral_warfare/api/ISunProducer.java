package nokunami.floral_warfare.api;

public interface ISunProducer {
    boolean isAbleToProduceSun();

    double getDefaultSunDelay();

    double getSunProduceCooldown();

    void setSunProduceCooldown(double sunDelay);

    int getSunAnim();

    void dropSun();
}
