package nokunami.floral_warfare;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

import java.util.function.Supplier;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.IntValue SUNFLOWER_COST = BUILDER.comment("Test Sunflower Sun Cost").defineInRange("sunflowerSunCost", 2, 0, Integer.MAX_VALUE);

    static final ForgeConfigSpec SPEC = BUILDER.build();

//    public static int sunflowerCost = 2;
    public static Supplier<Integer> sunflowerCost = () -> 2;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        sunflowerCost = SUNFLOWER_COST;
    }
}
