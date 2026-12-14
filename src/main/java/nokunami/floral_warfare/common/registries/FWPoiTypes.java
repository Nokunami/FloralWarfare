package nokunami.floral_warfare.common.registries;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;

import java.util.Set;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPoiTypes {
    public static final DeferredRegister<PoiType> POI_TYPE = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, FWID);

    private static final Supplier<Set<BlockState>> BEACON = () -> ImmutableList.of(FWBlocks.ZEN_BEACON.get())
            .stream()
            .flatMap((block) -> block.getStateDefinition().getPossibleStates().stream())
            .filter((state) -> state.getValue(ZenBeaconBlock.HALF) == DoubleBlockHalf.LOWER)
            .collect(ImmutableSet.toImmutableSet());

    private static Set<BlockState> getBlockStates(Block pBlock) {
        return ImmutableSet.copyOf(pBlock.getStateDefinition().getPossibleStates());
    }

    public static final DeferredHolder<PoiType, PoiType> GARDEN = POI_TYPE.register("garden",
            () -> new PoiType(BEACON.get(), 0, 1));

    public static void  register(IEventBus eventBus) { POI_TYPE.register(eventBus); }
}
