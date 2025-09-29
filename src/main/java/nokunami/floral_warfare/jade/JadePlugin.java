package nokunami.floral_warfare.jade;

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
        registration.registerEntityComponent(PlantMoraleProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantFamilyProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(SunInfoProvider.INSTANCE, AbstractPlant.class);

        registration.markAsClientFeature(JadeIdentifier.FW_PLANT_MORAL);
        registration.markAsClientFeature(JadeIdentifier.FW_PLANT_FAMILY);
        registration.markAsClientFeature(JadeIdentifier.FW_SUN_INFO);
    }
}
