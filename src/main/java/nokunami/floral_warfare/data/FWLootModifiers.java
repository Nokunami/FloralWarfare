package nokunami.floral_warfare.data;

import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.data.loot.FWLoot;
import nokunami.floral_warfare.data.loot.WheatSeedsConverterModifier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWLootModifiers {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZER = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, FWID);

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> ADD_ITEM = LOOT_MODIFIER_SERIALIZER
            .register("add_item", FWLoot.CODEC);
    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> ADD_FARM_ITEM = LOOT_MODIFIER_SERIALIZER
            .register("add_farm_item", WheatSeedsConverterModifier.CODEC);

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZER.register(eventBus);
    }
}
