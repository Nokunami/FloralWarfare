package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.PoiTypeTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.registries.FWPoiTypes;
import nokunami.floral_warfare.common.tag.FWPoiTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWPoiTypeTagsGen extends PoiTypeTagsProvider {

    public FWPoiTypeTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, completableFuture, modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(FWPoiTags.GARDEN_POI).add(FWPoiTypes.GARDEN.getKey());
    }
}
