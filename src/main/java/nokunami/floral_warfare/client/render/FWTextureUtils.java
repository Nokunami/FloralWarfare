package nokunami.floral_warfare.client.render;

import net.minecraft.resources.ResourceLocation;

import static nokunami.floral_warfare.FloralWarfare.id;

public class FWTextureUtils {
    private static ResourceLocation entity(String path) { return id("textures/entity/" + path); }
    private static ResourceLocation projectile(String path) { return entity("projectile/" + path); }
    private static ResourceLocation plant(String path) { return entity("plants/" + path); }
    private static ResourceLocation zombie(String path) { return entity("zombies/" + path); }

    public static ResourceLocation[] SUN_ORB = {
            id("textures/entity/sun_orb_core.png"),
            id("textures/entity/sun_orb_emissive.png")
    };
    public static ResourceLocation PEA_PROJECTILE = projectile("cabbage_projectile.png");
    public static ResourceLocation CABBAGE_PROJECTILE = projectile("cabbage_projectile.png");
    public static ResourceLocation KERNEL_PROJECTILE = projectile("kernel_projectile.png");
    public static ResourceLocation[] MELON_PROJECTILE = {
            projectile("winter_melon_projectile.png"),
            projectile("melon_projectile.png")
    };
    public static ResourceLocation ELECTRO_PEA_PROJECTILE = projectile("electro_pea_projectile.png");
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
            plant("peashooter/peashooter_blink.png")
    };
    public static ResourceLocation SUNFLOWER = plant("sunflower/sunflower.png");
//    public static List<ResourceLocation> sunflower() {
//        return List.of(
//                FWResLoc("textures/entity/plants/sunflower/sunflower.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_base.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_base_blink.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sad.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sad_blink.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_base_sun_0.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_base_sun_1.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sad_sun_0.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sad_sun_1.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sleep_0.png"),
//                FWResLoc("textures/entity/plants/sunflower/sunflower_sleep_1.png")
//        );
//    }
    public static ResourceLocation sunflower(int value) {
        return switch (value) {
            case 1 -> plant("sunflower/sunflower_base.png");
            case 2 -> plant("sunflower/sunflower_base_blink.png");
            case 3 -> plant("sunflower/sunflower_sad.png");
            case 4 -> plant("sunflower/sunflower_sad_blink.png");
            case 5 -> plant("sunflower/sunflower_base_sun_0.png");
            case 6 -> plant("sunflower/sunflower_base_sun_1.png");
            case 7 -> plant("sunflower/sunflower_sad_sun_0.png");
            case 8 -> plant("sunflower/sunflower_sad_sun_1.png");
            case 9 -> plant("sunflower/sunflower_sleep_0.png");
            case 10 -> plant("sunflower/sunflower_sleep_1.png");
            case 11 -> plant("sunflower/sunflower_dying.png");
            default -> plant("sunflower/sunflower.png");
        };
    }
    public static ResourceLocation CHERRY_BOMB = plant("cherry_bomb/cherry_bomb.png");
    public static ResourceLocation[] WALL_NUT = {
            plant("wall_nut/wall_nut_shell.png"),
            plant("wall_nut/wall_nut_shell_damaged.png"),
            plant("wall_nut/wall_nut_shell_heavily_damaged.png")
    };
    public static ResourceLocation POTATO_MINE = plant("potato_mine/potato_mine.png");
    public static ResourceLocation[] SNOW_PEA = {
            plant("snow_pea/snow_pea.png"),
            plant("snow_pea/snow_pea_blink.png")
    };
    public static ResourceLocation CHOMPER = plant("chomper/chomper.png");
    public static ResourceLocation[] REPEATER = {
            plant("repeater/repeater.png"),
            plant("repeater/repeater_blink.png")
    };

    public static ResourceLocation[] PUFF_SHROOM = {
            plant("puff_shroom/puff_shroom.png"),
            plant("puff_shroom/puff_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] PUFF_SHROOM_AIL = {
            plant("puff_shroom/puff_shroom_toxic.png"),
            plant("puff_shroom/puff_shroom_toxic_eyes_closed.png")
    };
    public static ResourceLocation[] SUN_SHROOM = {
            plant("sun_shroom/sun_shroom.png"),
            plant("sun_shroom/sun_shroom_eyes_closed.png"),
            plant("sun_shroom/sun_shroom_sleep.png")
    };
    public static ResourceLocation[] FUME_SHROOM = {
            plant("fume_shroom/fume_shroom.png"),
            plant("fume_shroom/fume_shroom_eyes_closed.png"),
            plant("fume_shroom/fume_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] FUME_SHROOM_AIL = {
            plant("fume_shroom/fume_shroom_toxic.png"),
            plant("fume_shroom/fume_shroom_toxic_eyes_closed.png"),
            plant("fume_shroom/fume_shroom_toxic_eyes_closed.png")
    };
    public static ResourceLocation GRAVE_BUSTER = plant("grave_buster/grave_buster.png");
    public static ResourceLocation HYPNO_SHROOM = plant("hypno_shroom/hypno_shroom.png");
    public static ResourceLocation[] SCAREDY_SHROOM = {
            plant("scaredy_shroom/scaredy_shroom.png"),
            plant("scaredy_shroom/scaredy_shroom_eyes_closed.png"),
            plant("scaredy_shroom/scaredy_shroom_sleep.png")
    };
    public static ResourceLocation[] ICE_SHROOM = {
            plant("ice_shroom/ice_shroom.png"),
            plant("ice_shroom/ice_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] DOOM_SHROOM = {
            plant("doom_shroom/doom_shroom.png"),
            plant("doom_shroom/doom_shroom_eyes_closed.png"),
            plant("doom_shroom/doom_shroom_emissive.png")
    };

    public static ResourceLocation LILY_PAD = plant("lily_pad/lily_pad.png");
    public static ResourceLocation SQUASH = plant("squash/squash.png");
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
            plant("plantern/plantern_core_eyes_closed.png")
    };
    public static ResourceLocation PLANTERN_EMISSIVE = plant("plantern/plantern_emissive.png");
    public static ResourceLocation CACTUS = plant("cactus/cactus.png");
    public static ResourceLocation SPLIT_PEA = plant("split_pea/split_pea.png");
    public static ResourceLocation STARFRUIT = plant("starfruit/starfruit.png");
    public static ResourceLocation[] PUMPKIN = {
            plant("pumpkin/pumpkin.png"),
            plant("pumpkin/pumpkin_damaged.png"),
            plant("pumpkin/pumpkin_heavily_damaged.png")
    };
    public static ResourceLocation MAGNET_SHROOM = plant("magnet_shroom/magnet_shroom.png");

    public static ResourceLocation[] CABBAGE_PULT = {
            plant("cabbage_pult/cabbage_pult.png"),
            plant("cabbage_pult/cabbage_pult_eyes_closed.png")
    };
    public static ResourceLocation FLOWER_POT = plant("flower_pot/flower_pot.png");
    public static ResourceLocation[] KERNEL_PULT = {
            plant("kernel_pult/kernel_pult.png"),
            plant("kernel_pult/kernel_pult_eyes_closed.png")
    };
    public static ResourceLocation COFFEE_BEAN = plant("coffee_bean/coffee_bean.png");
    public static ResourceLocation GARLIC = plant("garlic/garlic.png");
    public static ResourceLocation UMBRELLA_LEAF = plant("umbrella_leaf/umbrella_leaf.png");
    public static ResourceLocation MARIGOLD = plant("marigold/marigold.png");
    public static ResourceLocation[] MELON_PULT = {
            plant("melon_pult/melon_pult.png"),
            plant("melon_pult/melon_pult_blink.png")
    };

    public static ResourceLocation GATLING_PEA = plant("gatling_pea/gatling_pea.png");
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
    public static ResourceLocation[] CATTAIL = {
            plant("cattail/cattail.png"),
            plant("cattail/cattail_blink.png"),
    };
    public static ResourceLocation[] WINTER_MELON = {
            plant("winter_melon/winter_melon.png"),
            plant("winter_melon/winter_melon_blink.png")
    };
    public static ResourceLocation GOLD_MAGNET = plant("gold_magnet/gold_magnet.png");
    public static ResourceLocation SPIKEROCK = plant("spikerock/spikerock.png");
    public static ResourceLocation COB_CANNON = plant("cob_cannon/cob_cannon.png");

    public static ResourceLocation[] EXPLODE_O_NUT = {
            plant("explode_o_nut/explode_o_nut_shell.png"),
            plant("explode_o_nut/explode_o_nut_shell_damaged.png"),
            plant("explode_o_nut/explode_o_nut_shell_heavily_damaged.png")
    };

    public static ResourceLocation FIRE_PEA = plant("fire_pea/fire_pea.png");
    public static ResourceLocation FIRE_PEA_EMISSIVE = plant("fire_pea/fire_pea_emissive.png");
    public static ResourceLocation[] FIRE_PEA_FIRE = {
            plant("fire_pea/fire_pea_flame_0.png"),
            plant("fire_pea/fire_pea_flame_1.png"),
            plant("fire_pea/fire_pea_flame_2.png"),
            plant("fire_pea/fire_pea_flame_3.png"),
            plant("fire_pea/fire_pea_flame_4.png"),
            plant("fire_pea/fire_pea_flame_5.png"),
            plant("fire_pea/fire_pea_flame_6.png"),
            plant("fire_pea/fire_pea_flame_7.png"),
    };
    public static ResourceLocation ELECTRO_PEA = plant("electro_pea/electro_pea.png");
    public static ResourceLocation ELECTRO_PEA_OUTLINE = plant("electro_pea/electro_pea_outline.png");
    public static ResourceLocation ELECTRO_PEA_EMISSIVE = plant("electro_pea/electro_pea_emissive.png");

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
            id("textures/entity/special/scatter_tail/scatter_tail.png"),
            id("textures/entity/special/scatter_tail/scatter_tail_eyes_closed.png"),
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



    public static ResourceLocation BROWNCOAT = zombie("browncoat/browncoat.png");
}
