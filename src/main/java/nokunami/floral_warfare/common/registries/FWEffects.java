package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.effect.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWEffects {
    public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, FWID);

    public static final DeferredHolder<MobEffect, MobEffect> CHILLED_EFFECT = EFFECT.register("chilled", ChilledEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> FREEZE_EFFECT = EFFECT.register("frozen", FrozenEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> HYPNOTIZED = EFFECT.register("hypnotized", HypnotizedEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> AILMENT = EFFECT.register("ailment", AilmentEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> FLORAL_CHEER = EFFECT.register("floral_cheer", FloralCheerEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> CURENDULAS_BLESSINGS = EFFECT.register("curendulas_blessings", CurendulasBlessingsEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> Z_SIGNAL = EFFECT.register("z_signal", ZSignalEffect::new);
    public static final DeferredHolder<MobEffect, MobEffect> BUTTERED = EFFECT.register("buttered", ButteredEffect::new);

    public static void register(IEventBus eventBus) {
        EFFECT.register(eventBus);
    }
}
