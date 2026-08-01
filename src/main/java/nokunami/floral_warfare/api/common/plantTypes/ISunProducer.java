package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;

public interface ISunProducer extends ISolarPower, IFWAction {

    boolean pauseSunProduction();

    boolean isProducingSun();

    boolean isDoubleSun();
    void setDoubleSun(boolean doubleSun);

    @Deprecated default int getDefaultSunDelay() { return 0; };

    LivingEntity getSunTarget();

    void setSunTarget(LivingEntity target);
}
