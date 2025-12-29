package nokunami.floral_warfare.api;

import net.minecraft.world.entity.LivingEntity;

public interface ISolarPower {

    default int getMaxSolarBank() {
        return 16;
    }

    int getSolarBank();

    void setSolarBank(int solarBank);

    int getAccumulateTick();

    void setAccumulateTick(int accumulateTick);

    default boolean pauseSolarGeneration() {
        return false;
    }

    default boolean requestForSun() {
        return false;
    }
}
