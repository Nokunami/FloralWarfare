package nokunami.floral_warfare.compat.jade;

import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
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
        registration.registerEntityComponent(PlantMoraleProvider.INSTANCE, BasePlant.class);
        registration.registerEntityComponent(SunInfoProvider.INSTANCE, BasePlant.class);
        registration.registerEntityComponent(PlantFamilyProvider.INSTANCE, BasePlant.class);

        registration.markAsClientFeature(JadeIdentifier.FW_PLANT_MORAL);
        registration.markAsClientFeature(JadeIdentifier.FW_SUN_INFO);
        registration.markAsClientFeature(JadeIdentifier.FW_PLANT_FAMILY);
    }
}
