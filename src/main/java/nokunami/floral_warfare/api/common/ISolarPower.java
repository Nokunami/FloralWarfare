package nokunami.floral_warfare.api.common;

import nokunami.floral_warfare.common.capability.solarPower.SolarBank;

public interface ISolarPower {

    SolarBank getBank();

    default boolean pauseSolarGeneration() { return false; }

    default boolean requestForSun() { return false; }
}
