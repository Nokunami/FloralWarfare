package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, FWID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ZenBeaconBlockEntity>> ZEN_BEACON = BLOCK.register("zen_beacon",
            () -> BlockEntityType.Builder.of(ZenBeaconBlockEntity::new, FWBlocks.ZEN_BEACON.get()).build(null));

    public static void register(IEventBus eventBus) { BLOCK.register(eventBus); }
}
