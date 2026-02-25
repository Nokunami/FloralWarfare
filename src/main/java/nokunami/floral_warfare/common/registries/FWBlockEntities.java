package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, FWID);

    public static final RegistryObject<BlockEntityType<ZenBeaconBlockEntity>> ZEN_BEACON = BLOCK.register("zen_beacon",
            () -> BlockEntityType.Builder.of(ZenBeaconBlockEntity::new, FWBlocks.ZEN_BEACON.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK.register(eventBus);
    }
}
