package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.common.entity.ai.goal.plants.SunProducerPriority;

public interface ISunProducer extends ISolarPower, IPlantAction {

    boolean pauseSunProduction();

    boolean isProducingSun();

    @Deprecated default int getDefaultSunDelay() { return 0; };

    LivingEntity getSunTarget();

    void setSunTarget(LivingEntity target);
}
