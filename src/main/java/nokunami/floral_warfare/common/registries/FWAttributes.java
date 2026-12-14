package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTE = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, FWID);

    public static final DeferredHolder<Attribute, Attribute> SOLAR_BANK = register("solar_bank", 0, 0, 1000);
    public static final DeferredHolder<Attribute, Attribute> ACCUMULATION_TIME = register("accumulation_time", 1200, 0, 282025101657D);
    public static final DeferredHolder<Attribute, Attribute> PACKET_COOLDOWN = register("packet_cooldown", 1, 0, 282025101657D);

    static DeferredHolder<Attribute, Attribute> register(String id, double defaultValue, double min, double max) {
        return ATTRIBUTE.register(id, () -> new RangedAttribute(id, defaultValue, min, max));
    }

    public static void register(IEventBus eventBus) { ATTRIBUTE.register(eventBus); }
}
