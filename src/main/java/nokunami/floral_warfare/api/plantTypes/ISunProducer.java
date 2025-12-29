package nokunami.floral_warfare.api.plantTypes;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.IPlantAction;
import nokunami.floral_warfare.api.ISolarPower;

public interface ISunProducer extends ISolarPower, IPlantAction {

    default boolean pauseSunProduction() {
        return getSolarBank() >= getMaxSolarBank() && !isProducingSun();
    }

    boolean isProducingSun();

    int getDefaultSunDelay();

    void dropSun();

    LivingEntity getSunTarget();

    void setSunTarget(LivingEntity target);
}
