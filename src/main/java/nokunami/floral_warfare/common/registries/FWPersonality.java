package nokunami.floral_warfare.common.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.NewRegistryEvent;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.Personality;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.FWResLoc;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWPersonality {
    public static final ResourceLocation PERSONALITY_RL = FWResLoc("personality");
    public static final ResourceKey<Registry<Personality>> PERSONALITY_KEY = ResourceKey.createRegistryKey(FWResLoc("personality"));
//    public static RegistryBuilder<Personality> PERSONALITY_REGISTRY = new RegistryBuilder<Personality>()
//            .setName(FWResLoc("personality")).setDefaultKey(FWResLoc("mood")).setMaxID(256);
//    public static Supplier<IForgeRegistry<Personality>> PERSONALITY = null;

    @SubscribeEvent
    public static void customRegistry(NewRegistryEvent event) {
        event.create(new RegistryBuilder<Personality>().setName(FWResLoc("personality")));
    }

    public static final DeferredRegister<Personality> PERSONALITY = DeferredRegister.create(PERSONALITY_RL, FWID);

    public static final RegistryObject<Personality> MOOD = PERSONALITY.register("mood",
            () -> new Personality("mood"));

    public static final RegistryObject<Personality> CHEERFUL = PERSONALITY.register("cheerful",
            () -> new Personality("cheerful"));

    public static final RegistryObject<Personality> COURAGEOUS = PERSONALITY.register("courageous",
            () -> new Personality("courageous"));

    public static final RegistryObject<Personality> DETERMINED = PERSONALITY.register("determined",
            () -> new Personality("determined"));

    public static final RegistryObject<Personality> INSECURE = PERSONALITY.register("insecure",
            () -> new Personality("insecure"));

    public static final RegistryObject<Personality> NARCISSISTIC = PERSONALITY.register("narcissistic",
            () -> new Personality("narcissistic"));

    public static final RegistryObject<Personality> NEUROTIC = PERSONALITY.register("neurotic",
            () -> new Personality("neurotic"));

    public static final RegistryObject<Personality> SAGE = PERSONALITY.register("sage",
            () -> new Personality("sage", new Personality.PersonalityTraits.Builder().exclusive().build()));

    public static void register(IEventBus eventBus) {
        PERSONALITY.register(eventBus);
    }
}
