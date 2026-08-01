package nokunami.floral_warfare.compat.jade;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@WailaPlugin(FWID)
public class JadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
//        register data providers
        registration.registerEntityDataProvider(PlantGardenerProvider.INSTANCE, LivingEntity.class);
        registration.registerEntityDataProvider(SunProducerProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityDataProvider(BuffStatusProvider.INSTANCE, LivingEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(PlantGardenerProvider.INSTANCE, LivingEntity.class);
        registration.registerEntityComponent(PlantFamilyProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantWellbeingProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantActionProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(SunProducerProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(BuffStatusProvider.INSTANCE, LivingEntity.class);

        registration.addConfig(FWIds.Jade.FW_PLANT_PERSONALITY_DEBUG, false);
//        registration.markAsClientFeature(FWJadeIdentifier.FW_PLANT_GARDENER);
        registration.markAsClientFeature(FWIds.Jade.FW_PLANT_MORAL);
        registration.markAsClientFeature(FWIds.Jade.FW_PLANT_INFO);
        registration.markAsClientFeature(FWIds.Jade.FW_PLANT_FAMILY);
    }
}
