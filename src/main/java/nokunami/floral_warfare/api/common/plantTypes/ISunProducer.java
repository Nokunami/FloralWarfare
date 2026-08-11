package nokunami.floral_warfare.api.common.plantTypes;

import nokunami.floral_warfare.api.common.ai.IFWAction;

public interface ISunProducer extends ISolarPower, IFWAction {

    boolean pauseSunProduction();

    boolean isProducingSun();

    boolean isDoubleSun();
    void setDoubleSun(boolean doubleSun);

//    @Deprecated LivingEntity getSunTarget();

//    @Deprecated void setSunTarget(LivingEntity target);
}
