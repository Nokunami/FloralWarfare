package nokunami.floral_warfare.data;

import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import nokunami.floral_warfare.data.loot.FWLoot;
import nokunami.floral_warfare.data.loot.WheatSeedsConverterModifier;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZER = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, FWID);

    public static final Supplier<MapCodec<FWLoot>> ADD_ITEM = LOOT_MODIFIER_SERIALIZER.register("add_item", () -> FWLoot.MAP_CODEC);
    public static final Supplier<MapCodec<WheatSeedsConverterModifier>> ADD_FARM_ITEM = LOOT_MODIFIER_SERIALIZER.register("add_farm_item", () -> WheatSeedsConverterModifier.MAP_CODEC);

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZER.register(eventBus);
    }
}
