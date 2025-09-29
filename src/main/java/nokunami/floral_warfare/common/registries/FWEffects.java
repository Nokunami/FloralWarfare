package nokunami.floral_warfare.common.registries;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.effect.AilmentEffect;
import nokunami.floral_warfare.common.effect.ChilledEffect;
import nokunami.floral_warfare.common.effect.FrozenEffect;
import nokunami.floral_warfare.common.effect.HypnotizedEffect;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWEffects {
    public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FWID);

    public static final RegistryObject<MobEffect> CHILLED_EFFECT = EFFECT.register("chilled", ChilledEffect::new);
    public static final RegistryObject<MobEffect> FREEZE_EFFECT = EFFECT.register("frozen", FrozenEffect::new);
    public static final RegistryObject<MobEffect> HYPNOTIZED = EFFECT.register("hypnotized", HypnotizedEffect::new);
    public static final RegistryObject<MobEffect> AILMENT = EFFECT.register("ailment", AilmentEffect::new);

    public static void register(IEventBus eventBus) {
        EFFECT.register(eventBus);
    }
}
