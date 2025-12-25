package nokunami.floral_warfare;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import nokunami.floral_warfare.compat.ryoamicLights.SunLightQuality;

@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FWClientConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.EnumValue<SunLightQuality> SUN_PRODUCING_LIGHT_QUALITY = BUILDER.translation("config.floral_warfare.dynamic_lights_sun_light_quality").defineEnum("sunPlantLightQuality", SunLightQuality.FANCY);
    private static final ForgeConfigSpec.IntValue SUN_PRODUCING_LIGHT_BRIGHTNESS = BUILDER.translation("config.floral_warfare.0dynamic_lights_sun_light_brightness").defineInRange("sunPlantLightBrightness", 15, 0, 15);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static SunLightQuality sunPlantLightQuality = SunLightQuality.FANCY;
    public static int sunPlantLightBrightness = 15;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        sunPlantLightQuality = SUN_PRODUCING_LIGHT_QUALITY.get();
        sunPlantLightBrightness = SUN_PRODUCING_LIGHT_BRIGHTNESS.get();
    }
}