package nokunami.floral_warfare.api.plantTypes;

import nokunami.floral_warfare.api.IPlantAction;
import nokunami.floral_warfare.api.ISolarPower;

public interface ISunProducer extends ISolarPower, IPlantAction {

    default boolean pauseSunProduction() {
        return getSolarBank() >= getMaxSolarBank() && !isProducingSun();
    }

    boolean isProducingSun();

    int getDefaultSunDelay();

    int getSunDelay();

    void setSunDelay(int sunDelay);

    int getSunAnim();

    void dropSun();
}
