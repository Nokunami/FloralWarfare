package nokunami.floral_warfare.client.render;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.common.plantTypes.IHaveDegradationStages;
import nokunami.floral_warfare.common.entity.EmotionUtils;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import nokunami.floral_warfare.common.entity.plants.basic.winter.ColdSnapdragon;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWTextureUtils {
    public static ResourceLocation entity(String path) { return FloralWarfare.fwId("textures/entity/" + path); }
    public static ResourceLocation projectile(String path) { return entity("projectile/" + path); }
    public static ResourceLocation plant(String path) { return entity("plants/" + path); }
    public static ResourceLocation zombie(String path) { return entity("zombies/" + path); }

    public static ResourceLocation buffStatus(String path) { return fwId("textures/buff_status/" + path); }
    public static ResourceLocation buffStatusModel(String path) { return buffStatus("model/" + path); }

    public static String getDefaultType(Entity entity) {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath();
    }

    public static <T extends AbstractPlant> ResourceLocation defaultPlantWithBaby(T plant) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby.png" : ".png"));
    }

    public static <T extends AbstractPlant> ResourceLocation defaultPlant(T plant) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path + ".png");
    }

    public static ResourceLocation defaultPlant(String path) {
        return plant(path + "/" + path + ".png");
    }
    public static ResourceLocation defaultPlantWithBaby(AbstractPlant plant, String path) {
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby.png" : ".png"));
    }

    public static <T extends BasePlant> ResourceLocation genericPlant(T plant) {
        return genericPlant(getDefaultType(plant), plant);
    }
    public static <T extends BasePlant> ResourceLocation genericPlant(String path, T plant) {
        int i = !plant.canPerformActions() || plant.isBlinking() || plant.isPlantSleeping() || !plant.isPlantAlive() ? 1 : 0;
        String s = path + (plant.isPlantBaby() ? "_baby" : "");
        return plant(path + "/" + s + (i > 0 ? "_blink.png" : ".png"));
    }

    public static ResourceLocation[] SUN_ORB = {
            FloralWarfare.fwId("textures/entity/sun_orb_core.png"),
            FloralWarfare.fwId("textures/entity/sun_orb_emissive.png")
    };
    public static ResourceLocation PEA_PROJECTILE = projectile("pea_projectile.png");
    public static ResourceLocation SNOW_PEA_PROJECTILE = projectile("snow_pea_projectile.png");
    public static ResourceLocation ICE_PEA_PROJECTILE = projectile("ice_pea_projectile.png");
    public static ResourceLocation[] CHARRED_PEA_PROJECTILE = {
            projectile("charred_pea_projectile.png"),
            projectile("charred_pea_projectile_emissive.png")
    };
    public static ResourceLocation FIRE_PEA_PROJECTILE = projectile("fire_pea_projectile.png");
    public static ResourceLocation[] FIRE_PEA_PROJECTILE_TRAIL = {
            projectile("fire_pea_projectile_emissive_1.png"),
            projectile("fire_pea_projectile_emissive_2.png"),
            projectile("fire_pea_projectile_emissive_3.png")
    };
//    public static ResourceLocation FIRE_PEA_PROJECTILE = projectile("fire_pea_projectile.png");
    public static ResourceLocation CABBAGE_PROJECTILE = projectile("cabbage_projectile.png");
    public static ResourceLocation KERNEL_PROJECTILE = projectile("kernel_projectile.png");
    public static ResourceLocation[] MELON_PROJECTILE = {
            projectile("winter_melon_projectile.png"),
            projectile("melon_projectile.png")
    };
    public static ResourceLocation ELECTRIC_PEA_PROJECTILE = projectile("electric_pea_projectile.png");
    public static ResourceLocation[] SOLAR_PEA_PROJECTILE = {
            projectile("solar_pea_core_projectile.png"),
            projectile("solar_pea_outline_projectile.png")
    };
    public static ResourceLocation STINGER_PROJECTILE = projectile("stinger_projectile.png");
    public static ResourceLocation PUMPKIN_BOMB = projectile("pumpkat_projectile.png");
    public static ResourceLocation PUMPKIN_BOMB_FRAG = projectile("pumpkat_seed_projectile.png");

    public static ResourceLocation SPROUT = plant("sprout.png");
    public static ResourceLocation PEA_SPROUT = plant("pea_sprout.png");
    public static ResourceLocation SUN_SPROUT = plant("sun_sprout.png");
    public static ResourceLocation LATENT_SPROUT = plant("latent_sprout.png");
    public static ResourceLocation SHROOM_SPROUT = plant("shroom_sprout.png");

    public static ResourceLocation[] PEASHOOTER = {
            plant("peashooter/peashooter.png"),
            plant("peashooter/peashooter_blink.png"),
            plant("peashooter/peashooter_baby.png"),
            plant("peashooter/peashooter_baby_blink.png")
    };
    public static ResourceLocation SUNFLOWER = plant("sunflower/sunflower.png");
    public static ResourceLocation sunflower(int value) {
        return switch (value) {
            case 1 -> plant("sunflower/sunflower_base.png");
            case 2 -> plant("sunflower/sunflower_base_blink.png");
            case 3 -> plant("sunflower/sunflower_base_sun.png");
            case 4 -> plant("sunflower/sunflower_sad.png");
            case 5 -> plant("sunflower/sunflower_sad_blink.png");
            case 6 -> plant("sunflower/sunflower_sad_sun.png");
            case 7 -> plant("sunflower/sunflower_sleep_0.png");
            case 8 -> plant("sunflower/sunflower_sleep_1.png");
            case 9 -> plant("sunflower/sunflower_dying.png");
            case 10 -> plant("sunflower/sunflower_baby.png");
            case 11 -> plant("sunflower/sunflower_baby_blink.png");
            default -> plant("sunflower/sunflower.png");
        };
    }
    public static ResourceLocation sunflowerFace(AbstractSunProducer plant) {
        var path = getDefaultType(plant);
        var state = "_" + (!plant.isPlantAlive() ? "dying" : plant.isPlantSleeping() ? "sleep" : EmotionUtils.isFeelingSad(plant) ? "sad" : "base");
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + state + ".png");
    }
//    public static ResourceLocation CHERRY_BOMB = plant("cherry_bomb/cherry_bomb.png");
//    public static ResourceLocation[] WALL_NUT = {
//            plant("wall_nut/wall_nut.png"),
//            plant("wall_nut/wall_nut_damaged.png"),
//            plant("wall_nut/wall_nut_heavily_damaged.png")
//    };
    public static <T extends AbstractPlant & IHaveDegradationStages> ResourceLocation wallNut(T plant, int i) {
        var path = getDefaultType(plant);
        var state = i > 1 ? "_heavily_damaged" : i > 0 ? "_damaged" : "";
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + state + ".png");
    }
    public static ResourceLocation POTATO_MINE = plant("potato_mine/potato_mine.png");
    public static ResourceLocation[] SNOW_PEA = {
            plant("snow_pea/snow_pea.png"),
            plant("snow_pea/snow_pea_blink.png"),
            plant("snow_pea/snow_pea_baby.png"),
            plant("snow_pea/snow_pea_baby_blink.png")
    };
//    public static ResourceLocation CHOMPER = plant("chomper/chomper.png");
    public static ResourceLocation[] REPEATER = {
            plant("repeater/repeater.png"),
            plant("repeater/repeater_blink.png"),
            plant("repeater/repeater_baby.png"),
            plant("repeater/repeater_baby_blink.png")
    };

    public static <T extends AbstractPlant> ResourceLocation ailShroom(T plant, boolean b) {
        var path = getDefaultType(plant);
        var state = b ? "_toxic" : "";
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + state + ".png");
    }
//    public static ResourceLocation[] PUFF_SHROOM = {
//            plant("puff_shroom/puff_shroom.png"),
//            plant("puff_shroom/puff_shroom_blink.png"),
//            plant("puff_shroom/puff_shroom_baby.png"),
//            plant("puff_shroom/puff_shroom_baby_blink.png")
//    };
//    public static ResourceLocation[] PUFF_SHROOM_AIL = {
//            plant("puff_shroom/puff_shroom_toxic.png"),
//            plant("puff_shroom/puff_shroom_toxic_blink.png"),
//            plant("puff_shroom/puff_shroom_toxic_baby.png"),
//            plant("puff_shroom/puff_shroom_toxic_baby_blink.png")
//    };
//    public static ResourceLocation[] SUN_SHROOM = {
//            plant("sun_shroom/sun_shroom.png"),
//            plant("sun_shroom/sun_shroom_eyes_closed.png"),
//            plant("sun_shroom/sun_shroom_sleep.png")
//    };
    public static ResourceLocation sunShroom(SunShroom shroom) {
        var path = getDefaultType(shroom);
        var state = shroom.isPlantSleeping() ? "_sleep" : "";
        return shroom.isPlantBaby() ? defaultPlantWithBaby(shroom) : plant(path + "/" + path + state + ".png");
    }
//    public static ResourceLocation[] FUME_SHROOM = {
//            plant("fume_shroom/fume_shroom.png"),
//            plant("fume_shroom/fume_shroom_blink.png"),
//            plant("fume_shroom/fume_shroom_baby.png"),
//            plant("fume_shroom/fume_shroom_baby_blink.png")
//    };
//    public static ResourceLocation[] FUME_SHROOM_AIL = {
//            plant("fume_shroom/fume_shroom_toxic.png"),
//            plant("fume_shroom/fume_shroom_toxic_blink.png"),
//            plant("fume_shroom/fume_shroom_toxic_baby.png"),
//            plant("fume_shroom/fume_shroom_toxic_baby_blink.png")
//    };
//    public static ResourceLocation GRAVE_BUSTER = plant("grave_buster/grave_buster.png");
//    public static ResourceLocation HYPNO_SHROOM = plant("hypno_shroom/hypno_shroom.png");
//    public static ResourceLocation[] SCAREDY_SHROOM = {
//            plant("scaredy_shroom/scaredy_shroom.png"),
//            plant("scaredy_shroom/scaredy_shroom_eyes_closed.png"),
//            plant("scaredy_shroom/scaredy_shroom_sleep.png")
//    };
//    public static ResourceLocation[] ICE_SHROOM = {
//            plant("ice_shroom/ice_shroom.png"),
//            plant("ice_shroom/ice_shroom_eyes_closed.png")
//    };
//    public static ResourceLocation[] DOOM_SHROOM = {
//            plant("doom_shroom/doom_shroom.png"),
//            plant("doom_shroom/doom_shroom_eyes_closed.png"),
//            plant("doom_shroom/doom_shroom_emissive.png")
//    };
    public static ResourceLocation[] DOOM_SHROOM_EYES = {
            plant("doom_shroom/doom_shroom_emissive.png"),
            plant("doom_shroom/doom_shroom_baby_emissive.png")
    };

//    public static ResourceLocation LILY_PAD = plant("lily_pad/lily_pad.png");
//    public static ResourceLocation SQUASH = plant("squash/squash.png");
    public static ResourceLocation THREEPEATER = plant("threepeater/threepeater.png");
    public static ResourceLocation TANGLE_KELP = plant("tangle_kelp/tangle_kelp.png");
    public static ResourceLocation JALAPENO = plant("jalapeno/jalapeno.png");
    public static ResourceLocation SPIKEWEED = plant("spikeweed/spikeweed.png");
    public static ResourceLocation TORCHWOOD = plant("touchwood/touchwood.png");
    public static ResourceLocation[] TALL_NUT = {
            plant("tall_nut/tall_nut.png"),
            plant("tall_nut/tall_nut_damaged.png"),
            plant("tall_nut/tall_nut_heavily_damaged.png")
    };

    public static ResourceLocation SEA_SHROOM = plant("sea_shroom/sea_shroom.png");
    public static ResourceLocation[] PLANTERN = {
            plant("plantern/plantern_base.png"),
            plant("plantern/plantern_core.png"),
            plant("plantern/plantern_core_eyes_closed.png"),
            plant("plantern/plantern_emissive.png")
    };
    public static ResourceLocation PLANTERN_EMISSIVE = plant("plantern/plantern_emissive.png");
    public static ResourceLocation[] CACTUS = {
            plant("cactus/cactus.png"),
            plant("cactus/cactus_blink.png")
    };
    public static ResourceLocation SPLIT_PEA = plant("split_pea/split_pea.png");
    public static ResourceLocation STARFRUIT = plant("starfruit/starfruit.png");
    public static ResourceLocation[] PUMPKIN = {
            plant("pumpkin/pumpkin.png"),
            plant("pumpkin/pumpkin_damaged.png"),
            plant("pumpkin/pumpkin_heavily_damaged.png")
    };
    public static ResourceLocation MAGNET_SHROOM = plant("magnet_shroom/magnet_shroom.png");

//    public static ResourceLocation cabbagePult(CabbagePult entity) {
//        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
//        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
//        String s = "cabbage_pult" + (entity.isPlantBaby() ? "_baby" : "");
//        return plant("cabbage_pult/" + s + (i > 0 ? "_blink.png" : ".png"));
//    }
    public static ResourceLocation FLOWER_POT = plant("flower_pot/flower_pot.png");
//    public static ResourceLocation[] KERNEL_PULT = {
//            plant("kernel_pult/kernel_pult.png"),
//            plant("kernel_pult/kernel_pult_eyes_closed.png")
//    };
//    public static ResourceLocation kernelPult(KernelPult entity) {
////        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
////        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
//        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
//        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
//        String s = "kernel_pult" + (entity.isPlantBaby() ? "_baby" : "");
//        return plant("kernel_pult/" + s + (i > 0 ? "_blink.png" : ".png"));
//    }
    public static ResourceLocation COFFEE_BEAN = plant("coffee_bean/coffee_bean.png");
    public static ResourceLocation GARLIC = plant("garlic/garlic.png");
    public static ResourceLocation UMBRELLA_LEAF = plant("umbrella_leaf/umbrella_leaf.png");
    public static ResourceLocation MARIGOLD = plant("marigold/marigold.png");
//    public static ResourceLocation[] MELON_PULT = {
//            plant("melon_pult/melon_pult.png"),
//            plant("melon_pult/melon_pult_blink.png")
//    };

    public static ResourceLocation[] GATLING_PEA = {
            plant("gatling_pea/gatling_pea.png"),
            plant("gatling_pea/gatling_pea_blink.png"),
            plant("gatling_pea/gatling_pea_helmet.png"),
            plant("gatling_pea/gatling_pea_helmet_alt.png")
    };
    public static ResourceLocation TWIN_SUNFLOWER = plant("twin_sunflower/twin_sunflower.png");
    public static ResourceLocation twinSunflower(int value) {
        return switch (value) {
            case 1 -> plant("twin_sunflower/twin_sunflower_base.png");
            case 2 -> plant("twin_sunflower/twin_sunflower_base_blink.png");
            case 3 -> plant("twin_sunflower/twin_sunflower_sad.png");
            case 4 -> plant("twin_sunflower/twin_sunflower_sad_blink.png");
            case 5 -> plant("twin_sunflower/twin_sunflower_base_sun_0.png");
            case 6 -> plant("twin_sunflower/twin_sunflower_base_sun_1.png");
            case 7 -> plant("twin_sunflower/twin_sunflower_sad_sun_0.png");
            case 8 -> plant("twin_sunflower/twin_sunflower_sad_sun_1.png");
            case 9 -> plant("twin_sunflower/twin_sunflower_sleep_0.png");
            case 10 -> plant("twin_sunflower/twin_sunflower_sleep_1.png");
            case 11 -> plant("twin_sunflower/twin_sunflower_dying.png");
            default -> plant("twin_sunflower/twin_sunflower.png");
        };
    }
    public static ResourceLocation GLOOM_SHROOM = plant("gloom_shroom/gloom_shroom.png");
//    public static ResourceLocation[] CATTAIL = {
//            plant("cattail/cattail.png"),
//            plant("cattail/cattail_blink.png"),
//    };
//    public static ResourceLocation[] WINTER_MELON = {
//            plant("winter_melon/winter_melon.png"),
//            plant("winter_melon/winter_melon_blink.png")
//    };
    public static ResourceLocation GOLD_MAGNET = plant("gold_magnet/gold_magnet.png");
    public static ResourceLocation SPIKEROCK = plant("spikerock/spikerock.png");
    public static ResourceLocation COB_CANNON = plant("cob_cannon/cob_cannon.png");

//    public static ResourceLocation[] EXPLODE_O_NUT = {
//            plant("explode_o_nut/explode_o_nut_shell.png"),
//            plant("explode_o_nut/explode_o_nut_shell_damaged.png"),
//            plant("explode_o_nut/explode_o_nut_shell_heavily_damaged.png")
//    };

    public static ResourceLocation firePeaFire(FirePea plant, int i) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + "_flame_" + i + ".png");
    }
    public static ResourceLocation firePeaAlt(FirePea plant) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + "_alt" + ".png");
    }
    public static ResourceLocation[] FIRE_PEA = {
            plant("fire_pea/fire_pea.png"),
            plant("fire_pea/fire_pea_blink.png"),
            plant("fire_pea/fire_pea_alt.png"),
            plant("fire_pea/fire_pea_alt_blink.png"),
            plant("fire_pea/fire_pea_baby.png"),
            plant("fire_pea/fire_pea_baby_blink.png"),
            plant("fire_pea/fire_pea_baby_alt.png"),
            plant("fire_pea/fire_pea_baby_alt_blink.png")
    };
//    public static ResourceLocation FIRE_PEA_EMISSIVE = plant("fire_pea/fire_pea_emissive.png");
//    public static ResourceLocation[] FIRE_PEA_FIRE = {
//            plant("fire_pea/fire_pea_flame_0.png"),
//            plant("fire_pea/fire_pea_flame_1.png"),
//            plant("fire_pea/fire_pea_flame_2.png"),
//            plant("fire_pea/fire_pea_flame_3.png"),
//            plant("fire_pea/fire_pea_flame_4.png"),
//            plant("fire_pea/fire_pea_flame_5.png"),
//            plant("fire_pea/fire_pea_flame_6.png"),
//            plant("fire_pea/fire_pea_flame_7.png"),
//            plant("fire_pea/fire_pea_baby_flame_0.png"),
//            plant("fire_pea/fire_pea_baby_flame_1.png"),
//            plant("fire_pea/fire_pea_baby_flame_2.png"),
//            plant("fire_pea/fire_pea_baby_flame_3.png"),
//            plant("fire_pea/fire_pea_baby_flame_4.png"),
//            plant("fire_pea/fire_pea_baby_flame_5.png"),
//            plant("fire_pea/fire_pea_baby_flame_6.png"),
//            plant("fire_pea/fire_pea_baby_flame_7.png"),
//    };
    public static ResourceLocation[] ELECTRO_PEA = {
            plant("electro_pea/electro_pea.png"),
            plant("electro_pea/electro_pea_blink.png"),
            plant("electro_pea/electro_pea_baby.png"),
            plant("electro_pea/electro_pea_baby_blink.png")
    };
    public static ResourceLocation[] ELECTRO_PEA_OUTLINE = {
            plant("electro_pea/electro_pea_outline.png"),
            plant("electro_pea/electro_pea_baby_outline.png")
    };
    public static ResourceLocation[] ELECTRO_PEA_EMISSIVE = {
            plant("electro_pea/electro_pea_emissive.png"),
            plant("electro_pea/electro_pea_emissive_blink.png"),
            plant("electro_pea/electro_pea_baby_emissive.png"),
            plant("electro_pea/electro_pea_baby_emissive_blink.png")
    };
    public static <T extends ElectroPea> ResourceLocation electroPea(T plant, int type) {
//        var path = BuiltInRegistries.ENTITY_TYPE.getKey(plant.getType()).getPath();
        var path = getDefaultType(plant);
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + (type == 1 ? "_outline.png" : type == 2 ? "_emissive.png" : ".png"));
    }

    public static ResourceLocation[] CURENDULA = {
            plant("curendula/curendula.png"),
            plant("curendula/curendula_eyes_closed.png"),
            plant("curendula/curendula_glow.png")
    };

    public static ResourceLocation[] FROST_PEA = {
            plant("frost_pea/frost_pea.png"),
            plant("frost_pea/frost_pea_blink.png")
    };

    public static ResourceLocation[] SCATTER_TAIL = {
            FloralWarfare.fwId("textures/entity/special/scatter_tail/scatter_tail.png"),
            FloralWarfare.fwId("textures/entity/special/scatter_tail/scatter_tail_eyes_closed.png"),
    };

    public static ResourceLocation[] AMPLIFLOWER = {
            plant("ampliflower/ampliflower.png"),
            plant("ampliflower/ampliflower_eyes_closed.png"),
            plant("ampliflower/ampliflower_alt.png"),
            plant("ampliflower/ampliflower_alt_eyes_closed.png"),
            plant("ampliflower/ampliflower_sad.png"),
            plant("ampliflower/ampliflower_cheer.png")
    };

    public static ResourceLocation[] SOLAR_PEA = {
            plant("solar_pea/solar_pea.png"),
            plant("solar_pea/solar_pea_emissive.png")
    };

//    public static ResourceLocation[] GHOST_PEPPER = {
//            plant("ghost_pepper/ghost_pepper_base.png"),
//            plant("ghost_pepper/ghost_pepper.png"),
//            plant("ghost_pepper/ghost_pepper_blink.png"),
//            plant("ghost_pepper/ghost_pepper_outline.png"),
//            plant("ghost_pepper/ghost_pepper_baby_base.png"),
//            plant("ghost_pepper/ghost_pepper_baby.png"),
//            plant("ghost_pepper/ghost_pepper_baby_blink.png"),
//            plant("ghost_pepper/ghost_pepper_baby_outline.png")
//    };
//    public static ResourceLocation[] GHOST_PEPPER_CLOTH = {
//            plant("ghost_pepper/ghost_pepper_cloth_0.png"),
//            plant("ghost_pepper/ghost_pepper_cloth_1.png"),
//            plant("ghost_pepper/ghost_pepper_cloth_2.png"),
//            plant("ghost_pepper/ghost_pepper_cloth_3.png"),
//            plant("ghost_pepper/ghost_pepper_baby_cloth_0.png"),
//            plant("ghost_pepper/ghost_pepper_baby_cloth_1.png"),
//            plant("ghost_pepper/ghost_pepper_baby_cloth_2.png")
//    };
    public static <T extends GhostPepper> ResourceLocation ghostPepper(T plant, int type) {
        var path = getDefaultType(plant);
        var baby = plant.isPlantBaby();
        var tired = plant.isTired();
        return plant(path + "/" + path
                + (baby ? "_baby" : type != 1 && tired ? "_tired" : "")
                + (plant.getScareState() == 2 && !tired && type != 1 ? "_scare" : "")
                + (type == 1 ? "_outline.png" : type == 2 ? "_emissive.png" : ".png"));
    }
    public static <T extends GhostPepper> ResourceLocation ghostPepperCloth(T plant, int type) {
        var path = getDefaultType(plant);
        var baby = plant.isPlantBaby();
        var tired = plant.isTired();
        return plant(path + "/" + path
                + (baby ? "_baby" : tired ? "_tired" : "")
                + (plant.getScareState() == 2 && !tired ? "_scare" : "")
                + "_cloth_" + type + ".png");
    }

    //    public static ResourceLocation[] SNAPDRAGON = {
//            plant("snapdragon/snapdragon.png"),
//            plant("snapdragon/snapdragon_blink.png"),
//            plant("snapdragon/snapdragon_baby.png"),
//            plant("snapdragon/snapdragon_baby_blink.png")
//    };
    public static ResourceLocation shadowPea(int i, boolean baby, boolean empowered) {
//        String s = "shadow_pea" + (baby ? "_baby" : "") + (empowered ? "_empowered" : "");
//        return switch (i) {
//            case 1 -> plant("shadow_pea/" + s + "_blink.png");
//            case 2 -> plant("shadow_pea/" + s + "_shadow.png");
//            case 3 -> plant("shadow_pea/" + s + "_hiding.png");
//            default -> plant("shadow_pea/" + s + ".png");
//        };
        String s = "shadow_pea" + (empowered ? "_empowered" : "_shadow");
        return plant("shadow_pea/" + s + ".png");
    }
    public static ResourceLocation shadowPeaFire(int i, boolean empowered) {
        String s = "shadow_pea" + (empowered ? "_empowered" : "");
        return plant("shadow_pea/" + s + "_flame_" + i + ".png");
    }

    public static <T extends LightningReed> ResourceLocation lightningReed(T plant, int type) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path + (plant.isPlantBaby() ? "_baby" : "") + (type == 1 ? "_outline.png" : type == 2 ? "_emissive.png" : ".png"));
    }

    public static <T extends ColdSnapdragon> ResourceLocation coldSnapdragon(T plant, int type) {
        var path = getDefaultType(plant);
        return plant(path + "/" + path /*+ (plant.isPlantBaby() ? "_baby" : "")*/ + (type == 1 ? "_glow.png" : type == 2 ? "_emissive.png" : ".png"));
    }


    public static ResourceLocation BROWNCOAT = zombie("browncoat/browncoat.png");
    public static ResourceLocation IMP = zombie("imp/imp.png");
}
