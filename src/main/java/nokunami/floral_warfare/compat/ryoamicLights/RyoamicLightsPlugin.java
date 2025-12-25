package nokunami.floral_warfare.compat.ryoamicLights;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import nokunami.floral_warfare.FWClientConfig;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.thinkingstudio.ryoamiclights.api.DynamicLightHandlers;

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
        int maxBrightness = FWClientConfig.sunPlantLightBrightness;

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUN.get(), sun -> 6);
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUNFLOWER.get(), sunProducingEntityHandler(null));
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUN_SHROOM.get(), sunProducingEntityHandler(null));

//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUNFLOWER.get(), p -> (int) (p.brightnessLayer * maxBrightness));
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUNFLOWER.get(), p -> getLight(p, maxBrightness));
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUN_SHROOM.get(), p -> (int) (p.brightnessLayer * maxBrightness));
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.SUN_SHROOM.get(), p -> getLight(p, maxBrightness));

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.TORCHWOOD.get(), p -> p.isWet() ? 0 : 10);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.PLANTERN.get(), p -> 15);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.FIRE_PEA.get(), p -> p.isWet() ? 0 : 10);
        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.ELECTRO_PEA.get(), p -> 8);
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.MENDING_SUNFLOWER.get(), sunProducingEntityHandler(null));
//        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.MENDING_SUNFLOWER.get(), p -> (int) (p.brightnessLayer * maxBrightness));

        DynamicLightHandlers.registerDynamicLightHandler(FWEntityTypes.CURENDULA.get(), p -> getLight(p, maxBrightness));
    }

    private static int getLight(BasePlant plant, int maxValue) {
        return switch (FWClientConfig.sunPlantLightQuality) {
            case OFF -> 0;
            case SIMPLE -> maxValue;
            case FANCY -> (int) (plant.brightnessLayer * maxValue);
        };
    }
}
