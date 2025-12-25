package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.GardenBeaconBlock;
import nokunami.floral_warfare.common.block.GardenPotBlock;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlocks {
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(ForgeRegistries.BLOCKS, FWID);

    public static final RegistryObject<Block> GARDEN_BEACON = BLOCK.register("garden_beacon", GardenBeaconBlock::new);
    public static final RegistryObject<Block> GARDEN_POT = BLOCK.register("garden_pot",
            () -> new GardenPotBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN)));
//    public static final RegistryObject<Block> COLLECTORS_POT = BLOCK.register("collectors_pot", CollectorsPotBlock::new);

    public static void register(IEventBus eventBus) {
        BLOCK.register(eventBus);
    }
}
