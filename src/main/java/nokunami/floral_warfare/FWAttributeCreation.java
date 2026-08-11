package nokunami.floral_warfare;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.GloomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;
import nokunami.floral_warfare.common.entity.plants.basic.appease.GatlingPea;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.ExplodeONut;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.TallNut;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cactus;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import nokunami.floral_warfare.common.entity.plants.basic.winter.ColdSnapdragon;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractImp;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes.Plants;

import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.GLOOM_SHROOM;

@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWAttributeCreation {

    @SubscribeEvent
    public static void FWAttributes(EntityAttributeCreationEvent event) {
//        event.put(FWEntityTypes.Plants.SPROUT.get(), BasePlant.createAttributes().build());
//        event.put(FWEntityTypes.Plants.PEA_SPROUT.get(), BasePlant.createAttributes().build());
//        event.put(FWEntityTypes.Plants.SUN_SPROUT.get(), BasePlant.createAttributes().build());
//        event.put(FWEntityTypes.Plants.LATENT_SPROUT.get(), BasePlant.createAttributes().build());
//        event.put(FWEntityTypes.Plants.SHROOM_SPROUT.get(), BasePlant.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.PEASHOOTER.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.SUNFLOWER.get(), Sunflower.createAttributes().build());
//        event.put(FWEntityTypes.Plants.CHERRY_BOMB.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.WALL_NUT.get(), AbstractWallPlant.createAttributes().build());
//        event.put(FWEntityTypes.Plants.POTATO_MINE.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.SNOW_PEA.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.CHOMPER.get(), Chomper.createAttributes().build());
//        event.put(FWEntityTypes.Plants.REPEATER.get(), tier2Generic().build());
//
//        event.put(FWEntityTypes.Plants.PUFF_SHROOM.get(), PuffShroom.createAttributes().build());
//        event.put(FWEntityTypes.Plants.SUN_SHROOM.get(), SunShroom.createAttributes().build());
//        event.put(FWEntityTypes.Plants.FUME_SHROOM.get(), FumeShroom.createAttributes().build());
////        event.put(FWEntityTypes.GRAVE_BUTSTER.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.HYPNO_SHROOM.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.SCAREDY_SHROOM.get(), ScaredyShroom.createAttributes().build());
//        event.put(FWEntityTypes.Plants.ICE_SHROOM.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.DOOM_SHROOM.get(), DoomShroom.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.LILY_PAD.get(), tier1Generic().build());
////        event.put(FWEntityTypes.SQUASH.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.THREEPEATER.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.THREEPEATER_HEAD.get(), tier1Generic().build());
////        event.put(FWEntityTypes.TANGLE_KELP.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.JALAPENO.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.SPIKEWEED.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.TORCHWOOD.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.TALL_NUT.get(), TallNut.createAttributes().build());
//
////        event.put(FWEntityTypes.SEA_SHROOM.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.PLANTERN.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.CACTUS.get(), Cactus.createAttributes().build());
////        event.put(FWEntityTypes.BLOVER.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.SPLIT_PEA.get(), tier1Generic().build());
//        event.put(FWEntityTypes.Plants.SPLIT_PEA_HEAD.get(), tier1Generic().build());
////        event.put(FWEntityTypes.STARFRUIT.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.PUMPKIN.get(), AbstractWallPlant.createAttributes().build());
////        event.put(FWEntityTypes.MAGNET_SHROOM.get(), tier1Attributes().build());
//
//        event.put(FWEntityTypes.Plants.CABBAGE_PULT.get(), CabbagePult.createAttributes().build());
////        event.put(FWEntityTypes.FLOWER_POT.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.KERNEL_PULT.get(), KernelPult.createAttributes().build());
////        event.put(FWEntityTypes.COFFEE_BEAN.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.GARLIC.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.UMBRELLA.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.MARIGOLD.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.MELON_PULT.get(), MelonPult.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.GATLING_PEA.get(), tier3Generic().build());
//        event.put(FWEntityTypes.Plants.TWIN_SUNFLOWER.get(), TwinSunflower.createAttributes().build());
////        event.put(FWEntityTypes.GLOOM_SHROOM.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.Plants.CATTAIL.get(), Cattail.createAttributes().build());
//        event.put(FWEntityTypes.Plants.WINTER_MELON.get(), MelonPult.createAttributes().build());
////        event.put(FWEntityTypes.GOLD_MAGNET.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.SPIKEROCK.get(), tier1Attributes().build());
////        event.put(FWEntityTypes.COB_CANNON.get(), tier1Attributes().build());
//
//        event.put(FWEntityTypes.Plants.EXPLODE_O_NUT.get(), AbstractWallPlant.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.FIRE_PEA.get(), FirePea.createAttributes().build());
//        event.put(FWEntityTypes.Plants.ELECTRO_PEA.get(), ElectroPea.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.SCATTER_TAIL.get(), ScatterTail.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.CURENDULA.get(), Curendula.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.FROST_PEA.get(), tier2Generic().build());
//
//        event.put(FWEntityTypes.Plants.SNAPDRAGON.get(), Snapdragon.createAttributes().build());
//
//        event.put(FWEntityTypes.Plants.GHOST_PEPPER.get(), GhostPepper.createAttributes().build());
//
//        // DLC
//        event.put(FWEntityTypes.Plants.AMPLIFLOWER.get(), Ampliflower.createAttributes().build());
//        // DLC
//
//        // Reflourish
//        event.put(FWEntityTypes.Plants.SOLAR_PEA.get(), SolarPea.createAttributes().build());
//        // Reflourish
//
//        //Zombies
//        event.put(FWEntityTypes.Zombies.BROWN_COAT.get(), AbstractBrainMuncher.createAttributes().build());
        plants(event);
        zombies(event);
    }

    public static void plants(EntityAttributeCreationEvent event) {
        event.put(Plants.SPROUT.get(), BasePlant.createAttributes().build());
        event.put(Plants.PEA_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(Plants.SUN_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(Plants.LATENT_SPROUT.get(), BasePlant.createAttributes().build());
        event.put(Plants.SHROOM_SPROUT.get(), BasePlant.createAttributes().build());

        event.put(Plants.PEASHOOTER.get(), tier1Generic().build());
        event.put(Plants.SUNFLOWER.get(), Sunflower.createAttributes().build());
        event.put(Plants.CHERRY_BOMB.get(), tier1Generic().build());
        event.put(Plants.WALL_NUT.get(), AbstractWallPlant.createAttributes().build());
        event.put(Plants.POTATO_MINE.get(), tier1Generic().build());
        event.put(Plants.SNOW_PEA.get(), tier1Generic().build());
        event.put(Plants.CHOMPER.get(), Chomper.createAttributes().build());
        event.put(Plants.REPEATER.get(), tier2Generic().build());

        event.put(Plants.PUFF_SHROOM.get(), PuffShroom.createAttributes().build());
        event.put(Plants.SUN_SHROOM.get(), SunShroom.createAttributes().build());
        event.put(Plants.FUME_SHROOM.get(), FumeShroom.createAttributes().build());
//        event.put(FWEntityTypes.GRAVE_BUTSTER.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.HYPNO_SHROOM.get(), tier1Attributes().build());
        event.put(Plants.SCAREDY_SHROOM.get(), ScaredyShroom.createAttributes().build());
        event.put(Plants.ICE_SHROOM.get(), tier1Generic().build());
        event.put(Plants.DOOM_SHROOM.get(), DoomShroom.createAttributes().build());

        event.put(Plants.LILY_PAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.SQUASH.get(), tier1Attributes().build());
        event.put(Plants.THREEPEATER.get(), tier1Generic().build());
        event.put(Plants.THREEPEATER_HEAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.TANGLE_KELP.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.JALAPENO.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.SPIKEWEED.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.TORCHWOOD.get(), tier1Attributes().build());
        event.put(Plants.TALL_NUT.get(), TallNut.createAttributes().build());

//        event.put(FWEntityTypes.SEA_SHROOM.get(), tier1Attributes().build());
        event.put(Plants.PLANTERN.get(), tier1Generic().build());
        event.put(Plants.CACTUS.get(), Cactus.createAttributes().build());
//        event.put(FWEntityTypes.BLOVER.get(), tier1Attributes().build());
        event.put(Plants.SPLIT_PEA.get(), tier1Generic().build());
        event.put(Plants.SPLIT_PEA_HEAD.get(), tier1Generic().build());
//        event.put(FWEntityTypes.STARFRUIT.get(), tier1Attributes().build());
        event.put(Plants.PUMPKIN.get(), AbstractWallPlant.createAttributes().build());
//        event.put(FWEntityTypes.MAGNET_SHROOM.get(), tier1Attributes().build());

        event.put(Plants.CABBAGE_PULT.get(), CabbagePult.createAttributes().build());
//        event.put(FWEntityTypes.FLOWER_POT.get(), tier1Attributes().build());
        event.put(Plants.KERNEL_PULT.get(), KernelPult.createAttributes().build());
//        event.put(FWEntityTypes.COFFEE_BEAN.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.GARLIC.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.UMBRELLA.get(), tier1Attributes().build());
        event.put(Plants.MARIGOLD.get(), Marigold.createAttributes().build());
        event.put(Plants.MELON_PULT.get(), MelonPult.createAttributes().build());

        event.put(Plants.GATLING_PEA.get(), GatlingPea.createAttributes().build());
        event.put(Plants.TWIN_SUNFLOWER.get(), TwinSunflower.createAttributes().build());
        event.put(GLOOM_SHROOM.get(), GloomShroom.createAttributes().build());
        event.put(Plants.CATTAIL.get(), Cattail.createAttributes().build());
        event.put(Plants.WINTER_MELON.get(), MelonPult.createAttributes().build());
//        event.put(FWEntityTypes.GOLD_MAGNET.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.SPIKEROCK.get(), tier1Attributes().build());
//        event.put(FWEntityTypes.COB_CANNON.get(), tier1Attributes().build());

        event.put(Plants.EXPLODE_O_NUT.get(), ExplodeONut.createAttributes().build());

        event.put(Plants.FIRE_PEA.get(), FirePea.createAttributes().build());
        event.put(Plants.ELECTRO_PEA.get(), ElectroPea.createAttributes().build());

        event.put(Plants.SCATTER_TAIL.get(), ScatterTail.createAttributes().build());

        event.put(Plants.CURENDULA.get(), Curendula.createAttributes().build());

        event.put(Plants.FROST_PEA.get(), tier2Generic().build());

        event.put(Plants.SNAPDRAGON.get(), Snapdragon.createAttributes().build());

        event.put(Plants.GHOST_PEPPER.get(), GhostPepper.createAttributes().build());

        event.put(Plants.SHADOW_PEA.get(), ShadowPea.createAttributes().build());
        event.put(Plants.LIGHTNING_REED.get(), LightningReed.createAttributes().build());

        event.put(Plants.COLD_SNAPDRAGON.get(), ColdSnapdragon.createAttributes().build());

        // DLC
        event.put(Plants.AMPLIFLOWER.get(), Ampliflower.createAttributes().build());
        // DLC

        // Reflourish
        event.put(Plants.SOLAR_PEA.get(), SolarPea.createAttributes().build());
        // Reflourish

        //Zombies
//        event.put(FWEntityTypes.Zombies.BROWN_COAT.get(), AbstractBrainMuncher.createAttributes().build());
    }

    public static void zombies(EntityAttributeCreationEvent event) {
        event.put(FWEntityTypes.Zombies.BROWN_COAT.get(), AbstractBrainMuncher.createAttributes().build());
        event.put(FWEntityTypes.Zombies.IMP.get(), AbstractImp.createAttributes().build());
    }

    public static AttributeSupplier.Builder tier1Sun() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 16)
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
