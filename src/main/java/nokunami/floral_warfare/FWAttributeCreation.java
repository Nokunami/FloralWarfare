package nokunami.floral_warfare;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.enforce.Chomper;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.living.plants.spear.Cactus;
import nokunami.floral_warfare.common.entity.living.plants.spear.Cattail;
import nokunami.floral_warfare.common.entity.living.plants.special.PumpCattail;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWAttributeCreation {

    @SubscribeEvent
    public static void plantAttributes(EntityAttributeCreationEvent event) {
        event.put(FWEntityTypes.PEASHOOTER.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.SUNFLOWER.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.CHERRY_BOMB.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.WALL_NUT.get(), AbstractWallPlant.createAttributes().build());
        event.put(FWEntityTypes.POTATO_MINE.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.SNOWPEA.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.CHOMPER.get(), Chomper.createAttributes().build());
        event.put(FWEntityTypes.REPEATER.get(), AbstractPlant.createAttributes().build());

        event.put(FWEntityTypes.PUFF_SHROOM.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.SUN_SHROOM.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.FUME_SHROOM.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.GRAVE_BUTSTER.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.HYPNO_SHROOM.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.SCAREDY_SHROOM.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.ICE_SHROOM.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.DOOM_SHROOM.get(), AbstractPlant.createAttributes().build());

        event.put(FWEntityTypes.LILY_PAD.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.SQUASH.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.THREEPEATER.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.THREEPEATER_HEAD.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.TANGLE_KELP.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.JALAPENO.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.SPIKEWEED.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.TORCHWOOD.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.TALL_NUT.get(), Tallnnut.createAttributes().build());

//        event.put(FWEntityTypes.SEA_SHROOM.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.PLANTERN.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.CACTUS.get(), Cactus.createAttributes().build());
//        event.put(FWEntityTypes.BLOVER.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.SPLIT_PEA.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.SPLIT_PEA_HEAD.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.STARFRUIT.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.PUMPKIN.get(), AbstractWallPlant.createAttributes().build());
//        event.put(FWEntityTypes.MAGNET_SHROOM.get(), AbstractPlant.createAttributes().build());

//        event.put(FWEntityTypes.CABBAGE_PULT.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.FLOWER_POT.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.KERNAL_PULT.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.COFFEE_BEAN.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.GARLIC.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.UMBRELLA.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.MARIGOLD.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.MELON_PULT.get(), AbstractPlant.createAttributes().build());

        event.put(FWEntityTypes.GATLING_PEA.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.TWIN_SUNFLOWER.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.GLOOM_SHROOM.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.CATTAIL.get(), Cattail.createAttributes().build());
//        event.put(FWEntityTypes.WINTER_MELON.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.GOLD_MAGNET.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.SPIKEROCK.get(), AbstractPlant.createAttributes().build());
//        event.put(FWEntityTypes.COB_CANNON.get(), AbstractPlant.createAttributes().build());

        event.put(FWEntityTypes.EXPLODE_O_NUT.get(), AbstractWallPlant.createAttributes().build());

        event.put(FWEntityTypes.FIRE_PEA.get(), AbstractPlant.createAttributes().build());
        event.put(FWEntityTypes.ELECTRO_PEA.get(), AbstractPlant.createAttributes().build());

        event.put(FWEntityTypes.PUMP_CATTAIL.get(), PumpCattail.createAttributes().build());

        event.put(FWEntityTypes.BROWN_COAT.get(), AbstractBrainMuncher.createAttributes().build());
    }
}
