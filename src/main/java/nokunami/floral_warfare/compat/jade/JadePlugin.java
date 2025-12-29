package nokunami.floral_warfare.compat.jade;

import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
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
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(PlantFamilyProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantWellbeingProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantActionProvider.INSTANCE, AbstractPlant.class);

        registration.addConfig(FWJadeIdentifier.FW_PLANT_PERSONALITY_DEBUG, false);
        registration.markAsClientFeature(FWJadeIdentifier.FW_PLANT_MORAL);
        registration.markAsClientFeature(FWJadeIdentifier.FW_PLANT_INFO);
        registration.markAsClientFeature(FWJadeIdentifier.FW_PLANT_FAMILY);
    }
}
