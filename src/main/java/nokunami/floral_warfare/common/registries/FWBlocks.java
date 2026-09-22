package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlocks {
    public static final DeferredRegister<Block> BLOCK = DeferredRegister.create(ForgeRegistries.BLOCKS, FWID);

    public static final RegistryObject<Block> ZEN_BEACON = BLOCK.register("zen_beacon", ZenBeaconBlock::new);
    public static final RegistryObject<Block> GARDEN_POT = BLOCK.register("garden_pot", GardenPotBlock::new);
    public static final RegistryObject<Block> DIRT_GARDEN_POT = BLOCK.register("dirt_garden_pot", () -> new FilledPotBlock(PotInteraction.DIRT, true));
    public static final RegistryObject<Block> WATER_GARDEN_POT = BLOCK.register("water_garden_pot", () -> new FilledPotBlock(PotInteraction.WATER, false));
    public static final RegistryObject<Block> SENTRY_POT = BLOCK.register("sentry_pot", GardenPotBlock::new);
    public static final RegistryObject<Block> DIRT_SENTRY_POT = BLOCK.register("dirt_sentry_pot", () -> new FilledPotBlock(PotInteraction.DIRT, true));
    public static final RegistryObject<Block> WATER_SENTRY_POT = BLOCK.register("water_sentry_pot", () -> new FilledPotBlock(PotInteraction.WATER, false));
//    public static final RegistryObject<Block> COLLECTORS_POT = BLOCK.register("collectors_pot", CollectorsPotBlock::new);

    public static final RegistryObject<Block> AGED_BRICKS = BLOCK.register("aged_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS).mapColor(MapColor.COLOR_BROWN)));
    public static final RegistryObject<StairBlock> AGED_BRICK_STAIRS = BLOCK.register("aged_brick_stairs",
            () -> new StairBlock(() -> AGED_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(FWBlocks.AGED_BRICKS.get())));
    public static final RegistryObject<SlabBlock> AGED_BRICK_SLAB = BLOCK.register("aged_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(FWBlocks.AGED_BRICKS.get())));

    public static final RegistryObject<CropBlock> MITO_FLORA = BLOCK.register("mito_flora",
            () -> new MitoFloraBlock(BlockBehaviour.Properties.copy(Blocks.CARROTS)));

    public static void register(IEventBus eventBus) { BLOCK.register(eventBus); }
}
