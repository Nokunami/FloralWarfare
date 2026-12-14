package nokunami.floral_warfare.common.registries;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.statusBuff.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBuffStatuses {
    public static final DeferredRegister<BuffStatus> STATUS_EFFECT = DeferredRegister.create(FWRegistries.Keys.STATUS_EFFECT, FWID);

    public static final DeferredHolder<BuffStatus, BuffStatus> TEST = STATUS_EFFECT.register("test", () -> new BuffStatus(MobEffectCategory.BENEFICIAL));
    public static final DeferredHolder<BuffStatus, BuffStatus> TEST1 = STATUS_EFFECT.register("test1",
            () -> new BuffStatus(MobEffectCategory.BENEFICIAL)
                    .addAttributeModifier(Attributes.ARMOR, "7107DE5E-7CE8-4030-940E-514C1F160890", 6, AttributeModifier.Operation.ADD_VALUE));
    public static final DeferredHolder<BuffStatus, BuffStatus> BUTTERED = STATUS_EFFECT.register("buttered", ButteredBuffStatus::new);
    public static final DeferredHolder<BuffStatus, BuffStatus> CHILLED = STATUS_EFFECT.register("chilled", ChilledBuffStatus::new);
    public static final DeferredHolder<BuffStatus, BuffStatus> FROZEN = STATUS_EFFECT.register("frozen", FrozenBuffStatus::new);
    public static final DeferredHolder<BuffStatus, BuffStatus> HYPNOTIZED = STATUS_EFFECT.register("hypnotized", HypnotizedBuffStatus::new);
    public static final DeferredHolder<BuffStatus, BuffStatus> SPOOKED = STATUS_EFFECT.register("spooked", SpookedBuffStatus::new);

    public static void register(IEventBus eventBus) { STATUS_EFFECT.register(eventBus); }
}
