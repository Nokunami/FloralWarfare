package nokunami.floral_warfare.common.registries;

import com.google.common.collect.ImmutableSet;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPoiTypes {
    public static final DeferredRegister<PoiType> POI_TYPE = DeferredRegister.create(ForgeRegistries.POI_TYPES, FWID);

    public static final RegistryObject<PoiType> GARDEN = POI_TYPE.register("garden",
            () -> new PoiType(getBlockStates(FWBlocks.GARDEN_BEACON.get()), 0, 1));


    private static Set<BlockState> getBlockStates(Block pBlock) {
        return ImmutableSet.copyOf(pBlock.getStateDefinition().getPossibleStates());
    }

    public static void  register(IEventBus eventBus) {
        POI_TYPE.register(eventBus);
    }
}
