package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.FilledPotBlock;
import nokunami.floral_warfare.common.block.GardenPotBlock;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlocks {
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(ForgeRegistries.BLOCKS, FWID);

    public static final RegistryObject<Block> ZEN_BEACON = BLOCK.register("zen_beacon", ZenBeaconBlock::new);
    public static final RegistryObject<Block> GARDEN_POT = BLOCK.register("garden_pot", GardenPotBlock::new);
    public static final RegistryObject<Block> DIRT_GARDEN_POT = BLOCK.register("dirt_garden_pot", () -> new FilledPotBlock(PotInteraction.DIRT, true));
    public static final RegistryObject<Block> WATER_GARDEN_POT = BLOCK.register("water_garden_pot", () -> new FilledPotBlock(PotInteraction.WATER, false));
//    public static final RegistryObject<Block> COLLECTORS_POT = BLOCK.register("collectors_pot", CollectorsPotBlock::new);

    public static void register(IEventBus eventBus) { BLOCK.register(eventBus); }
}
