package nokunami.floral_warfare.api.common;

import nokunami.floral_warfare.common.capability.solarPower.SolarBank;

public interface ISolarPower {

    @Deprecated
    default int getMaxSolarBank() {
        return 16;
    }

    @Deprecated
    default int getSolarBank() {
        return 0;
    }

    @Deprecated
    default void setSolarBank(int solarBank) { }

    @Deprecated
    default int getAccumulateTick() {
        return 0;
    }

    @Deprecated
    default void setAccumulateTick(int accumulateTick) { }

    SolarBank getBank();

    default boolean pauseSolarGeneration() { return false; }

    default boolean requestForSun() { return false; }
}
