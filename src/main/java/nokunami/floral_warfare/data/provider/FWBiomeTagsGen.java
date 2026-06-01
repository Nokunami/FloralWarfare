package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.tag.FWBiomeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWBiomeTagsGen extends BiomeTagsProvider {

    public FWBiomeTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modId, @Nullable ExistingFileHelper helper) {
        super(output, provider, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(FWBiomeTags.COLD_BIOMES).addTags(Tags.Biomes.IS_COLD);
        tag(FWBiomeTags.HOT_BIOMES).addTags(Tags.Biomes.IS_HOT);
    }
}