package nokunami.floral_warfare.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import nokunami.floral_warfare.data.provider.FWDamageTypesGen;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class DatapackEntriesBuilder extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.DAMAGE_TYPE, FWDamageTypesGen::bootstrap);

    public DatapackEntriesBuilder(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, Set<String> modIds) {
        super(output, registries, BUILDER, modIds);
    }
}
