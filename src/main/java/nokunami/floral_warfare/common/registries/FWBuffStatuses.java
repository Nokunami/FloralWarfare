package nokunami.floral_warfare.common.registries;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.statusBuff.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBuffStatuses {
    public static final DeferredRegister<BuffStatus> STATUS_EFFECT = DeferredRegister.create(FWRegistries.Keys.STATUS_EFFECT, FWID);

    public static final RegistryObject<BuffStatus> TEST = STATUS_EFFECT.register("test", () -> new BuffStatus(MobEffectCategory.BENEFICIAL));
    public static final RegistryObject<BuffStatus> TEST1 = STATUS_EFFECT.register("test1",
            () -> new BuffStatus(MobEffectCategory.BENEFICIAL)
                    .addAttributeModifier(Attributes.ARMOR, "7107DE5E-7CE8-4030-940E-514C1F160890", 6, AttributeModifier.Operation.ADDITION));
    public static final RegistryObject<BuffStatus> BUTTERED = STATUS_EFFECT.register("buttered", ButteredBuffStatus::new);
    public static final RegistryObject<BuffStatus> CHILLED = STATUS_EFFECT.register("chilled", ChilledBuffStatus::new);
    public static final RegistryObject<BuffStatus> FROZEN = STATUS_EFFECT.register("frozen", FrozenBuffStatus::new);
    public static final RegistryObject<BuffStatus> HYPNOTIZED = STATUS_EFFECT.register("hypnotized", HypnotizedBuffStatus::new);
    public static final RegistryObject<BuffStatus> SPOOKED = STATUS_EFFECT.register("spooked", SpookedBuffStatus::new);

    public static void register(IEventBus eventBus) { STATUS_EFFECT.register(eventBus); }
}
