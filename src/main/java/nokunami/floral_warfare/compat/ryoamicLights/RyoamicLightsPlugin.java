package nokunami.floral_warfare.compat.ryoamicLights;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.thinkingstudio.ryoamiclights.api.DynamicLightHandlers;

import static nokunami.floral_warfare.config.FWConfig.client;

public class RyoamicLightsPlugin {

    private static final String RYOAMIC = "ryoamiclights";

    public static void init() {
        if (FMLEnvironment.dist != Dist.CLIENT) return;

        if (ModList.get().isLoaded(RYOAMIC)) {
            registerHandlers();
        }
    }

    /** Here we register our dynamic light handlers. */
    public static void registerHandlers() {
        int maxBrightness = client().dynamicLightsConfig.sunProducingBrightness.get();

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Misc.SUN_ORB.get(), sun -> 6);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), p -> 6);

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.SUNFLOWER.get(), p -> getLight(p, maxBrightness));
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.SUN_SHROOM.get(), p -> getLight(p, maxBrightness));

//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.TORCHWOOD.get(), p -> p.isWet() ? 0 : 10);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.PLANTERN.get(), p -> 15);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.TWIN_SUNFLOWER.get(), p -> getLight(p, maxBrightness));

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.FIRE_PEA.get(), p -> p.isWet() ? 0 : 10);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.ELECTRO_PEA.get(), p -> 8);
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.MENDING_SUNFLOWER.get(), sunProducingEntityHandler(null));
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.MENDING_SUNFLOWER.get(), p -> (int) (p.brightnessLayer * maxBrightness));

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.CURENDULA.get(), p -> getLight(p, maxBrightness));
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.Plants.SOLAR_PEA.get(), p -> 15);
    }

    private static int getLight(BasePlant plant, int maxValue) {
        return switch (client().dynamicLightsConfig.sunLightQuality) {
            case OFF -> 0;
            case SIMPLE -> maxValue;
//            case FANCY -> (int) (plant.brightnessLayer * maxValue);
            case FANCY -> (int) (plant.getBrightness() * maxValue);
        };
    }
}
