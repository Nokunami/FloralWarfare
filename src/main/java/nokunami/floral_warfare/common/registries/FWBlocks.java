package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.block.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWBlocks {
    public static final DeferredRegister.Blocks BLOCK = DeferredRegister.createBlocks(FWID);

    public static final DeferredBlock<Block> ZEN_BEACON = BLOCK.register("zen_beacon", ZenBeaconBlock::new);
    public static final DeferredBlock<Block> GARDEN_POT = BLOCK.register("garden_pot", GardenPotBlock::new);
    public static final DeferredBlock<Block> DIRT_GARDEN_POT = BLOCK.register("dirt_garden_pot", () -> new FilledPotBlock(PotInteraction.DIRT, true));
    public static final DeferredBlock<Block> WATER_GARDEN_POT = BLOCK.register("water_garden_pot", () -> new FilledPotBlock(PotInteraction.WATER, false));
    public static final DeferredBlock<Block> SENTRY_POT = BLOCK.register("sentry_pot", GardenPotBlock::new);
    public static final DeferredBlock<Block> DIRT_SENTRY_POT = BLOCK.register("dirt_sentry_pot", () -> new FilledPotBlock(PotInteraction.DIRT, true));
    public static final DeferredBlock<Block> WATER_SENTRY_POT = BLOCK.register("water_sentry_pot", () -> new FilledPotBlock(PotInteraction.WATER, false));
//    public static final RegistryObject<Block> COLLECTORS_POT = BLOCK.register("collectors_pot", CollectorsPotBlock::new);

    public static final DeferredBlock<Block> AGED_BRICKS = BLOCK.register("aged_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(MapColor.COLOR_BROWN)));
    public static final DeferredBlock<StairBlock> AGED_BRICK_STAIRS = BLOCK.register("aged_brick_stairs",
            () -> new StairBlock(AGED_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(FWBlocks.AGED_BRICKS.get())));
    public static final DeferredBlock<SlabBlock> AGED_BRICK_SLAB = BLOCK.register("aged_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(FWBlocks.AGED_BRICKS.get())));

    public static final DeferredBlock<CropBlock> MITO_FLORA = BLOCK.register("mito_flora",
            () -> new MitoFloraBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS)));

    public static void register(IEventBus eventBus) { BLOCK.register(eventBus); }
}
