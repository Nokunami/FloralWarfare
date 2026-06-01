package nokunami.floral_warfare.compat.jade;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.FWIdentifiers;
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
        registration.registerEntityDataProvider(PlantGardenerProvider.INSTANCE, Entity.class);
        registration.registerEntityDataProvider(SunProducerProvider.INSTANCE, AbstractPlant.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(PlantGardenerProvider.INSTANCE, Entity.class);
        registration.registerEntityComponent(PlantFamilyProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantWellbeingProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(PlantActionProvider.INSTANCE, AbstractPlant.class);
        registration.registerEntityComponent(SunProducerProvider.INSTANCE, AbstractPlant.class);

        registration.addConfig(FWIdentifiers.Jade.FW_PLANT_PERSONALITY_DEBUG, false);
//        registration.markAsClientFeature(FWJadeIdentifier.FW_PLANT_GARDENER);
        registration.markAsClientFeature(FWIdentifiers.Jade.FW_PLANT_MORAL);
        registration.markAsClientFeature(FWIdentifiers.Jade.FW_PLANT_INFO);
        registration.markAsClientFeature(FWIdentifiers.Jade.FW_PLANT_FAMILY);
    }
}
