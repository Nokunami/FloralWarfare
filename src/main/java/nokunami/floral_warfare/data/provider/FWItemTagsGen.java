package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.tag.FWItemTags;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWItemTagsGen extends ItemTagsProvider {
    public FWItemTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> tags, String modId, @Nullable ExistingFileHelper helper) {
        super(output, lookupProvider, tags, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(FWItemTags.MAGNETIC_ITEMS)
                .addTag(FWItemTags.BUCKETS)
                .addOptionalTag(FWItemTags.ALEXS_CAVES_MAGNETIC)
        ;
        tag(FWItemTags.CONES)
                .add(
                        FWItems.ZombieItems.SAFETY_CONE.get()/*,
                        FWItems.ZombieItems.MONUMENTAL_CONE.get(),
                        FWItems.ZombieItems.PIRATE_CONE.get(),
                        FWItems.ZombieItems.ROWDY_CONE.get()*/
                )
        ;
        tag(FWItemTags.BUCKETS)
                .add(
                        FWItems.ZombieItems.STAINED_BUCKET.get()/*,
                        FWItems.ZombieItems.SACRED_BUCKET.get(),
                        FWItems.ZombieItems.PIRATE_BUCKET.get(),
                        FWItems.ZombieItems.TOUGH_BUCKET.get()*/
                )
        ;
        tag(FWItemTags.WATERING_CANS)
                .add(
                        FWItems.WATERING_CAN.get(),
                        FWItems.GOLDEN_WATERING_CAN.get()
                )
        ;
    }
}
