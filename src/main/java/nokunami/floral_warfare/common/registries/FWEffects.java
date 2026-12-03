package nokunami.floral_warfare.common.registries;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.effect.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWEffects {
    public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FWID);

    public static final RegistryObject<MobEffect> CHILLED_EFFECT = EFFECT.register("chilled", ChilledEffect::new);
    public static final RegistryObject<MobEffect> FREEZE_EFFECT = EFFECT.register("frozen", FrozenEffect::new);
    public static final RegistryObject<MobEffect> HYPNOTIZED = EFFECT.register("hypnotized", HypnotizedEffect::new);
    public static final RegistryObject<MobEffect> AILMENT = EFFECT.register("ailment", AilmentEffect::new);
    public static final RegistryObject<MobEffect> FLORAL_CHEER = EFFECT.register("floral_cheer", FloralCheerEffect::new);
    public static final RegistryObject<MobEffect> CURENDULAS_BLESSINGS = EFFECT.register("curendulas_blessings", CurendulasBlessingsEffect::new);
    public static final RegistryObject<MobEffect> Z_SIGNAL = EFFECT.register("z_signal", ZSignalEffect::new);
    public static final RegistryObject<MobEffect> BUTTERED = EFFECT.register("buttered", ButteredEffect::new);
    public static final RegistryObject<MobEffect> INV_TP_EFFECT = EFFECT.register("inv_tp", InvTpEffect::new);

    public static void register(IEventBus eventBus) {
        EFFECT.register(eventBus);
    }
}
