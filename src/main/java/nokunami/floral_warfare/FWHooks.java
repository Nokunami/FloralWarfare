package nokunami.floral_warfare;

import net.minecraftforge.common.MinecraftForge;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.api.event.entity.living.PlantGainExpEvent;

public class FWHooks {

//    public static LivingChangeSunTargetEvent onLivingChangeTarget(LivingEntity entity, LivingEntity originalTarget, LivingChangeTargetEvent.ILivingTargetType targetType)
//    {
//        LivingChangeSunTargetEvent event = new LivingChangeSunTargetEvent(entity, originalTarget, targetType);
//        FloralWarfare.FW_EVENT_BUS.post(event);
//
//        return event;
//    }

    public static PlantGainExpEvent onPlantExpGain(AbstractPlant plant, int incomingExp) {
        PlantGainExpEvent event = new PlantGainExpEvent(plant, incomingExp);
        MinecraftForge.EVENT_BUS.post(event);
        return event;
    }
}
