package nokunami.floral_warfare;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.TallNut;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWAttributeCreation {

    @SubscribeEvent
    public static void FWAttributes(EntityAttributeCreationEvent event) {
        event.put(FWEntityTypes.SPROUT.get(), BasePlant.createAttributes().build());
        event.put(FWEntityTypes.PEA_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(FWEntityTypes.SUN_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(FWEntityTypes.LATENT_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(FWEntityTypes.SHROOM_SPROUT.get(), BasePlant.createAttributes().build());

        event.put(FWEntityTypes.PEASHOOTER.get(), tier1Generic().build());
        event.put(FWEntityTypes.SUNFLOWER.get(), tier1Sun().build());
        event.put(FWEntityTypes.CHERRY_BOMB.get(), tier1Generic().build());
        event.put(FWEntityTypes.WALL_NUT.get(), AbstractWallPlant.createAttributes().build());
        event.put(FWEntityTypes.POTATO_MINE.get(), tier1Generic().build());
        event.put(FWEntityTypes.SNOW_PEA.get(), tier1Generic().build());
        event.put(FWEntityTypes.CHOMPER.get(), Chomper.createAttributes().build());
        event.put(FWEntityTypes.REPEATER.get(), tier2Generic().build());

        event.put(FWEntityTypes.PUFF_SHROOM.get(), PuffShroom.createAttributes().build());
        event.put(FWEntityTypes.SUN_SHROOM.get(), tier1Sun().build());
        event.put(FWEntityTypes.FUME_SHROOM.get(), FumeShroom.createAttributes().build());
//        event.put(FWEntityTypes.GRAVE_BUTSTER.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.HYPNO_SHROOM.get(), tier1Attributes().build());
        event.put(FWEntityTypes.SCAREDY_SHROOM.get(), ScaredyShroom.createAttributes().build());
        event.put(FWEntityTypes.ICE_SHROOM.get(), tier1Generic().build());
        event.put(FWEntityTypes.DOOM_SHROOM.get(), DoomShroom.createAttributes().build());

        event.put(FWEntityTypes.LILY_PAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.SQUASH.get(), tier1Attributes().build());
        event.put(FWEntityTypes.THREEPEATER.get(), tier1Generic().build());
        event.put(FWEntityTypes.THREEPEATER_HEAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.TANGLE_KELP.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.JALAPENO.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.SPIKEWEED.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.TORCHWOOD.get(), tier1Attributes().build());
        event.put(FWEntityTypes.TALL_NUT.get(), TallNut.createAttributes().build());

//        event.put(FWEntityTypes.SEA_SHROOM.get(), tier1Attributes().build());
        event.put(FWEntityTypes.PLANTERN.get(), tier1Generic().build());
//        event.put(FWEntityTypes.CACTUS.get(), Cactus.createAttributes().build());
//        event.put(FWEntityTypes.BLOVER.get(), tier1Attributes().build());
        event.put(FWEntityTypes.SPLIT_PEA.get(), tier1Generic().build());
        event.put(FWEntityTypes.SPLIT_PEA_HEAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.STARFRUIT.get(), tier1Attributes().build());
        event.put(FWEntityTypes.PUMPKIN.get(), AbstractWallPlant.createAttributes().build());
//        event.put(FWEntityTypes.MAGNET_SHROOM.get(), tier1Attributes().build());

        event.put(FWEntityTypes.CABBAGE_PULT.get(), CabbagePult.createAttributes().build());
//        event.put(FWEntityTypes.FLOWER_POT.get(), tier1Attributes().build());
        event.put(FWEntityTypes.KERNEL_PULT.get(), KernelPult.createAttributes().build());
//        event.put(FWEntityTypes.COFFEE_BEAN.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.GARLIC.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.UMBRELLA.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.MARIGOLD.get(), tier1Attributes().build());
        event.put(FWEntityTypes.MELON_PULT.get(), MelonPult.createAttributes().build());

        event.put(FWEntityTypes.GATLING_PEA.get(), tier3Generic().build());
        event.put(FWEntityTypes.TWIN_SUNFLOWER.get(), TwinSunflower.createAttributes().build());
//        event.put(FWEntityTypes.GLOOM_SHROOM.get(), tier1Attributes().build());
        event.put(FWEntityTypes.CATTAIL.get(), Cattail.createAttributes().build());
        event.put(FWEntityTypes.WINTER_MELON.get(), MelonPult.createAttributes().build());
//        event.put(FWEntityTypes.GOLD_MAGNET.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.SPIKEROCK.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.COB_CANNON.get(), tier1Attributes().build());

        event.put(FWEntityTypes.EXPLODE_O_NUT.get(), AbstractWallPlant.createAttributes().build());

        event.put(FWEntityTypes.FIRE_PEA.get(), FirePea.createAttributes().build());
        event.put(FWEntityTypes.ELECTRO_PEA.get(), ElectroPea.createAttributes().build());

        event.put(FWEntityTypes.SCATTER_TAIL.get(), ScatterTail.createAttributes().build());

        event.put(FWEntityTypes.CURENDULA.get(), Curendula.createAttributes().build());

        event.put(FWEntityTypes.FROST_PEA.get(), tier2Generic().build());

        event.put(FWEntityTypes.SNAPDRAGON.get(), Snapdragon.createAttributes().build());

        // DLC
        event.put(FWEntityTypes.AMPLIFLOWER.get(), Ampliflower.createAttributes().build());
        // DLC

        // Reflourish
        event.put(FWEntityTypes.SOLAR_PEA.get(), SolarPea.createAttributes().build());
        // Reflourish

        //Zombies
        event.put(FWEntityTypes.BROWN_COAT.get(), AbstractBrainMuncher.createAttributes().build());
    }



    public static AttributeSupplier.Builder tier1Sun() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }
    public static AttributeSupplier.Builder tier2Sun() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.31)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }
    public static AttributeSupplier.Builder tier3Sun() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    public static AttributeSupplier.Builder tier1Generic() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                ;
    }
    public static AttributeSupplier.Builder tier2Generic() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.31)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28.0D)
                ;
    }
    public static AttributeSupplier.Builder tier3Generic() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                ;
    }
}
