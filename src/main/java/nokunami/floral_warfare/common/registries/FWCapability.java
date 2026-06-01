package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.capability.hiding.PlantHidingCap;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintCap;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.capability.solarPower.SolarPowerCap;

//@Mod.EventBusSubscriber(modid = FWID)
public class FWCapability {

    @SubscribeEvent
    public static void registerCapability(RegisterCapabilitiesEvent event) {
        event.register(SolarBank.class);
        event.register(PlantHiding.class);
        event.register(ConcealMintCap.class);
    }

    public static void attachCapability(AttachCapabilitiesEvent<Entity> event) {
        SolarPowerCap.addCap(event);
        PlantHidingCap.addCap(event);
        ConcealMintCap.addCap(event);
    }

//    @SubscribeEvent
//    public static void attachLevelCapability(AttachCapabilitiesEvent<ServerLevel> event) {
//        GardenRaidCap.addCap(event);
//    }
}