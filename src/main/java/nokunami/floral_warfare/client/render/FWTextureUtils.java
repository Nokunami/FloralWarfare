package nokunami.floral_warfare.client.render;

import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import static nokunami.floral_warfare.FloralWarfare.FWResLoc;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class FWTextureUtils {
    public int texCode(BasePlant entity, int value) {
        if (value == 2) {
            return !entity.isPlantAlive() ? 4 : entity.isPlantSleeping() ? (entity.blink ? 3 : 2) : entity.getMood(IS_DEPRESSED) ? 4 : entity.getMood(IS_SAD) ? 1 : 0;
        } else if (value == 1) {
            return entity.getMood(IS_DEPRESSED) ? 2 : entity.getMood(IS_SAD) ? 1 : 0;
        } else {
            return entity.isPlantSleeping() || entity.blink ? 1 : 0;
        }
    }

    public static ResourceLocation eyes(String location, int value, int shouldBlink) {
        String base = value == 2 ? "_depressed" : value == 1 ? "_sad" : "_base";
        String blink = shouldBlink == 1 ? "_blink.png" : ".png";
        return FWResLoc("textures/entity/" + location + base + blink);
    }

    public static ResourceLocation mouth(String location, int value) {
        String base = value == 4 ? "_frown" :  value == 3 ? "_sleep_1" :  value == 2 ? "_sleep_0" : value == 1 ? "_sad" : "_base";
        return FWResLoc("textures/entity/" + location + base + ".png");
    }

    public static ResourceLocation[] SUN_ORB = {
            FWResLoc("textures/entity/sun_orb_core.png"),
            FWResLoc("textures/entity/sun_orb_emissive.png")
    };
    public static ResourceLocation CABBAGE_PROJECTILE = FWResLoc("textures/entity/projectile/cabbage_projectile.png");
    public static ResourceLocation ELECTRO_PEA_PROJECTILE = FWResLoc("textures/entity/projectile/electro_pea_projectile.png");
    public static ResourceLocation STINGER_PROJECTILE = FWResLoc("textures/entity/projectile/stinger_projectile.png");
    public static ResourceLocation PUMPKAT = FWResLoc("textures/entity/projectile/pumpkat_projectile.png");
    public static ResourceLocation PUMPKAT_SEED = FWResLoc("textures/entity/projectile/pumpkat_seed_projectile.png");

    public static ResourceLocation SPROUT = FWResLoc("textures/entity/plants/sprout.png");
    public static ResourceLocation PEA_SPROUT = FWResLoc("textures/entity/plants/pea_sprout.png");
    public static ResourceLocation SUN_SPROUT = FWResLoc("textures/entity/plants/sun_sprout.png");
    public static ResourceLocation LATENT_SPROUT = FWResLoc("textures/entity/plants/latent_sprout.png");
    public static ResourceLocation SHROOM_SPROUT = FWResLoc("textures/entity/plants/shroom_sprout.png");

    public static ResourceLocation PEASHOOTER = FWResLoc("textures/entity/plants/peashooter/peashooter.png");

    public static ResourceLocation sunflower(int value) {
        return FWResLoc("textures/entity/plants/sunflower/sunflower" + TextureStateValue.getTextureState(value));
    }

//    public static ResourceLocation[] SUNFLOWER = {
//            FWResLoc("textures/entity/plants/sunflower/sunflower.png"),
//            FWResLoc("textures/entity/plants/sunflower/sunflower_blink.png"),
//            FWResLoc("textures/entity/plants/sunflower/sunflower_sleep_0.png"),
//            FWResLoc("textures/entity/plants/sunflower/sunflower_sleep_1.png"),
//            FWResLoc("textures/entity/plants/sunflower/sunflower_dying.png"),
//    };
public static ResourceLocation SUNFLOWER = FWResLoc("textures/entity/plants/sunflower/sunflower.png");

    public static ResourceLocation CHERRY_BOMB = FWResLoc("textures/entity/plants/cherry_bomb/cherry_bomb.png");
    public static ResourceLocation[] WALL_NUT = {
            FWResLoc("textures/entity/plants/wall_nut/wall_nut_shell.png"),
            FWResLoc("textures/entity/plants/wall_nut/wall_nut_shell_damaged.png"),
            FWResLoc("textures/entity/plants/wall_nut/wall_nut_shell_heavily_damaged.png")
    };
    public static ResourceLocation POTATO_MINE = FWResLoc("textures/entity/plants/potato_mine/potato_mine.png");
    public static ResourceLocation SNOWPEA = FWResLoc("textures/entity/plants/snowpea/snowpea.png");
    public static ResourceLocation CHOMPER = FWResLoc("textures/entity/plants/chomper/chomper.png");
    public static ResourceLocation REPEATER = FWResLoc("textures/entity/plants/repeater/repeater.png");

    public static ResourceLocation[] PUFF_SHROOM = {
            FWResLoc("textures/entity/plants/puff_shroom/puff_shroom.png"),
            FWResLoc("textures/entity/plants/puff_shroom/puff_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] PUFF_SHROOM_AIL = {
            FWResLoc("textures/entity/plants/puff_shroom/puff_shroom_toxic.png"),
            FWResLoc("textures/entity/plants/puff_shroom/puff_shroom_toxic_eyes_closed.png")
    };
    public static ResourceLocation[] SUN_SHROOM = {
            FWResLoc("textures/entity/plants/sun_shroom/sun_shroom.png"),
            FWResLoc("textures/entity/plants/sun_shroom/sun_shroom_eyes_closed.png"),
            FWResLoc("textures/entity/plants/sun_shroom/sun_shroom_sleep.png")
    };
    public static ResourceLocation[] FUME_SHROOM = {
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom.png"),
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom_eyes_closed.png"),
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] FUME_SHROOM_AIL = {
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom_toxic.png"),
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom_toxic_eyes_closed.png"),
            FWResLoc("textures/entity/plants/fume_shroom/fume_shroom_toxic_eyes_closed.png")
    };
    public static ResourceLocation GRAVE_BUSTER = FWResLoc("textures/entity/plants/grave_buster/grave_buster.png");
    public static ResourceLocation HYPNO_SHROOM = FWResLoc("textures/entity/plants/hypno_shroom/hypno_shroom.png");
    public static ResourceLocation[] SCAREDY_SHROOM = {
            FWResLoc("textures/entity/plants/scaredy_shroom/scaredy_shroom.png"),
            FWResLoc("textures/entity/plants/scaredy_shroom/scaredy_shroom_eyes_closed.png"),
            FWResLoc("textures/entity/plants/scaredy_shroom/scaredy_shroom_sleep.png")
    };
    public static ResourceLocation[] ICE_SHROOM = {
            FWResLoc("textures/entity/plants/ice_shroom/ice_shroom.png"),
            FWResLoc("textures/entity/plants/ice_shroom/ice_shroom_eyes_closed.png")
    };
    public static ResourceLocation[] DOOM_SHROOM = {
            FWResLoc("textures/entity/plants/doom_shroom/doom_shroom.png"),
            FWResLoc("textures/entity/plants/doom_shroom/doom_shroom_eyes_closed.png"),
            FWResLoc("textures/entity/plants/doom_shroom/doom_shroom_emissive.png")
    };

    public static ResourceLocation LILY_PAD = FWResLoc("textures/entity/plants/lily_pad/lily_pad.png");
    public static ResourceLocation SQUASH = FWResLoc("textures/entity/plants/squash/squash.png");
    public static ResourceLocation THREEPEATER = FWResLoc("textures/entity/plants/threepeater/threepeater.png");
    public static ResourceLocation TANGLE_KELP = FWResLoc("textures/entity/plants/tangle_kelp/tangle_kelp.png");
    public static ResourceLocation JALAPENO = FWResLoc("textures/entity/plants/jalapeno/jalapeno.png");
    public static ResourceLocation SPIKEWEED = FWResLoc("textures/entity/plants/spikeweed/spikeweed.png");
    public static ResourceLocation TORCHWOOD = FWResLoc("textures/entity/plants/touchwood/touchwood.png");
    public static ResourceLocation[] TALL_NUT = {
            FWResLoc("textures/entity/plants/tall_nut/tall_nut.png"),
            FWResLoc("textures/entity/plants/tall_nut/tall_nut_damaged.png"),
            FWResLoc("textures/entity/plants/tall_nut/tall_nut_heavily_damaged.png")
    };

    public static ResourceLocation SEA_SHROOM = FWResLoc("textures/entity/plants/sea_shroom/sea_shroom.png");
    public static ResourceLocation[] PLANTERN = {
            FWResLoc("textures/entity/plants/plantern/plantern_base.png"),
            FWResLoc("textures/entity/plants/plantern/plantern_core.png"),
            FWResLoc("textures/entity/plants/plantern/plantern_core_eyes_closed.png")
    };
    public static ResourceLocation PLANTERN_EMISSIVE = FWResLoc("textures/entity/plants/plantern/plantern_emissive.png");
    public static ResourceLocation CACTUS = FWResLoc("textures/entity/plants/cactus/cactus.png");
    public static ResourceLocation SPLIT_PEA = FWResLoc("textures/entity/plants/split_pea/split_pea.png");
    public static ResourceLocation STARFRUIT = FWResLoc("textures/entity/plants/starfruit/starfruit.png");
    public static ResourceLocation[] PUMPKIN = {
            FWResLoc("textures/entity/plants/pumpkin/pumpkin.png"),
            FWResLoc("textures/entity/plants/pumpkin/pumpkin_damaged.png"),
            FWResLoc("textures/entity/plants/pumpkin/pumpkin_heavily_damaged.png")
    };
    public static ResourceLocation MAGNET_SHROOM = FWResLoc("textures/entity/plants/magnet_shroom/magnet_shroom.png");

    public static ResourceLocation[] CABBAGE_PULT = {
            FWResLoc("textures/entity/plants/cabbage_pult/cabbage_pult.png"),
            FWResLoc("textures/entity/plants/cabbage_pult/cabbage_pult_blink.png")
    };
    public static ResourceLocation FLOWER_POT = FWResLoc("textures/entity/plants/flower_pot/flower_pot.png");
    public static ResourceLocation KERNEL_PULT = FWResLoc("textures/entity/plants/kernel_pult/kernel_pult.png");
    public static ResourceLocation COFFEE_BEAN = FWResLoc("textures/entity/plants/coffee_bean/coffee_bean.png");
    public static ResourceLocation GARLIC = FWResLoc("textures/entity/plants/garlic/garlic.png");
    public static ResourceLocation UMBRELLA_LEAF = FWResLoc("textures/entity/plants/umbrella_leaf/umbrella_leaf.png");
    public static ResourceLocation MARIGOLD = FWResLoc("textures/entity/plants/marigold/marigold.png");
    public static ResourceLocation MELON_PULT = FWResLoc("textures/entity/plants/melon_pult/melon_pult.png");

    public static ResourceLocation GATLING_PEA = FWResLoc("textures/entity/plants/gatling_pea/gatling_pea.png");
    public static ResourceLocation TWIN_SUNFLOWER = FWResLoc("textures/entity/plants/twin_sunflower/twin_sunflower.png");
    public static ResourceLocation GLOOM_SHROOM = FWResLoc("textures/entity/plants/gloom_shroom/gloom_shroom.png");
    public static ResourceLocation[] CATTAIL = {
            FWResLoc("textures/entity/plants/cattail/cattail.png"),
            FWResLoc("textures/entity/plants/cattail/cattail_blink.png"),
    };
    public static ResourceLocation WINTER_MELON = FWResLoc("textures/entity/plants/winter_melon/winter_melon.png");
    public static ResourceLocation GOLD_MAGNET = FWResLoc("textures/entity/plants/gold_magnet/gold_magnet.png");
    public static ResourceLocation SPIKEROCK = FWResLoc("textures/entity/plants/spikerock/spikerock.png");
    public static ResourceLocation COB_CANNON = FWResLoc("textures/entity/plants/cob_cannon/cob_cannon.png");

    public static ResourceLocation[] EXPLODE_O_NUT = {
            FWResLoc("textures/entity/plants/explode_o_nut/explode_o_nut_shell.png"),
            FWResLoc("textures/entity/plants/explode_o_nut/explode_o_nut_shell_damaged.png"),
            FWResLoc("textures/entity/plants/explode_o_nut/explode_o_nut_shell_heavily_damaged.png")
    };

    public static ResourceLocation FIREPEA = FWResLoc("textures/entity/plants/firepea/firepea.png");
    public static ResourceLocation FIREPEA_EMISSIVE = FWResLoc("textures/entity/plants/firepea/firepea_emissive.png");
    public static ResourceLocation[] FIREPEA_FIRE = {
            FWResLoc("textures/entity/plants/firepea/firepea_flame_0.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_1.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_2.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_3.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_4.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_5.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_6.png"),
            FWResLoc("textures/entity/plants/firepea/firepea_flame_7.png"),
    };
    public static ResourceLocation ELECTRO_PEA = FWResLoc("textures/entity/plants/electro_pea/electro_pea.png");
    public static ResourceLocation ELECTRO_PEA_OUTLINE = FWResLoc("textures/entity/plants/electro_pea/electro_pea_outline.png");
    public static ResourceLocation ELECTRO_PEA_EMISSIVE = FWResLoc("textures/entity/plants/electro_pea/electro_pea_emissive.png");

    public static ResourceLocation[] CURENDULA = {
            FWResLoc("textures/entity/plants/curendula/curendula.png"),
            FWResLoc("textures/entity/plants/curendula/curendula_eyes_closed.png"),
            FWResLoc("textures/entity/plants/curendula/curendula_glow.png")
    };

    public static ResourceLocation FROST_PEA = FWResLoc("textures/entity/plants/frost_pea/frost_pea.png");

    public static ResourceLocation[] PUMP_CATTAIL = {
            FWResLoc("textures/entity/special/pump_cattail/pump_cattail.png"),
            FWResLoc("textures/entity/special/pump_cattail/pump_cattail_blink.png"),
    };



    public static ResourceLocation BROWNCOAT = FWResLoc("textures/entity/zombies/browncoat/browncoat.png");
}
