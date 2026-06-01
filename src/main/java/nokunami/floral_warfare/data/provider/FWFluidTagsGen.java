package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.tag.FWFluidTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static nokunami.floral_warfare.compat.ModCheck.alexsCavesRL;

public class FWFluidTagsGen extends FluidTagsProvider {

    public FWFluidTagsGen(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pProvider, modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(FWFluidTags.FLUID_PLANT_TELEPORT_BLACKLIST)
                .add(Fluids.LAVA)
                .addOptional(alexsCavesRL("acid"));
    }
}