package nokunami.floral_warfare.common.registries;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.Personality;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWCustomRegistries.PERSONALITY_RL;

public class FWPersonalities {

    public static final DeferredRegister<Personality> PERSONALITY = DeferredRegister.create(PERSONALITY_RL, FWID);

    public static final RegistryObject<Personality> DEFAULT = register("default", new Personality.Traits());
    public static final RegistryObject<Personality> MOOD = register("mood", new Personality.Traits());
    public static final RegistryObject<Personality> CHEERFUL = register("cheerful", new Personality.Traits().cheerful().pos(1, 1.15));
    public static final RegistryObject<Personality> COURAGEOUS = register("courageous", new Personality.Traits().posCombat(1.1, 1.2).negCombat(0.9, 0.85));
    public static final RegistryObject<Personality> DETERMINED = register("determined", new Personality.Traits().neg(0.25, 0.25));
    public static final RegistryObject<Personality> INSECURE = register("insecure", new Personality.Traits().pos(0.25, 1).neg(1.15, 1.15));
    public static final RegistryObject<Personality> NARCISSISTIC = register("narcissistic", new Personality.Traits().pos(1.35, 0.75).neg(0.5, 0.5));
    public static final RegistryObject<Personality> NEUROTIC = register("neurotic", new Personality.Traits().pos(0.85, 0.85).neg(1.05, 1.05));


//    public static final TestPersonality MOOD = new TestPersonality("mood", new TestPersonality.Traits());
//    public static final TestPersonality CHEERFUL = new TestPersonality("cheerful", new TestPersonality.Traits()
//            .pos(1, 1.15));
//    public static final TestPersonality COURAGEOUS = new TestPersonality("courageous", new TestPersonality.Traits()
//            .posCombat(1.1, 1.2).negCombat(0.9, 0.85));
//    public static final TestPersonality DETERMINED = new TestPersonality("determined", new TestPersonality.Traits()
//            .neg(0.25));
//    public static final TestPersonality INSECURE = new TestPersonality("insecure", new TestPersonality.Traits()
//            .pos(0.25, 1).neg(1.15));
//    public static final TestPersonality NARCISSISTIC = new TestPersonality("narcissistic", new TestPersonality.Traits()
//            .pos(1.35, 0.75).neg(0.5));
//    public static final TestPersonality NEUROTIC = new TestPersonality("neurotic", new TestPersonality.Traits()
//            .pos(0.85).neg(1.05));

    public static RegistryObject<Personality> register(String id, Personality.Traits personality) {
        return PERSONALITY.register(id, () -> new Personality(personality));
    }

    public static void register(IEventBus eventBus) { PERSONALITY.register(eventBus); }
}
