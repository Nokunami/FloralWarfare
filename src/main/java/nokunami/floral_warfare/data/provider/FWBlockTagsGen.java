package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.tag.FWBlockTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWBlockTagsGen extends BlockTagsProvider {

    public FWBlockTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper helper) {
        super(output, lookupProvider, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(FWBlockTags.BLOCK_PLANT_TELEPORT_BLACKLIST)
                .add(Blocks.LAVA, Blocks.LAVA_CAULDRON);
        tag(FWBlockTags.LAND_PLANTABLE)
                .addTag(BlockTags.DIRT)
                .addTag(BlockTags.SAND)
                .addTag(BlockTags.BASE_STONE_OVERWORLD)
        ;
        tag(FWBlockTags.REPRODUCIBLE_POT)
                .add(FWBlocks.GARDEN_POT.get(), FWBlocks.DIRT_GARDEN_POT.get(), FWBlocks.WATER_GARDEN_POT.get())
        ;
        tag(FWBlockTags.POTS)
                .add(FWBlocks.GARDEN_POT.get(), FWBlocks.DIRT_GARDEN_POT.get(), FWBlocks.WATER_GARDEN_POT.get())
                .add(FWBlocks.SENTRY_POT.get(), FWBlocks.DIRT_SENTRY_POT.get(), FWBlocks.WATER_SENTRY_POT.get())
        ;
        tag(BlockTags.MINEABLE_WITH_PICKAXE).addTag(FWBlockTags.POTS);
    }
}
