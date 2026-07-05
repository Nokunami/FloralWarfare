package nokunami.floral_warfare.common.almanac;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import nokunami.floral_warfare.common.capability.almanacEntries.LearnedAlmanacEntries;
import nokunami.floral_warfare.common.capability.almanacEntries.LearnedAlmanacEntriesCap;
import nokunami.floral_warfare.common.registries.FWAlmanacEntries;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class AlmanacHelper {
    public static final Supplier<IForgeRegistry<AbstractAlmanacEntry>> REGISTRY = FWAlmanacEntries.ENTRIES.makeRegistry(() -> new RegistryBuilder<AbstractAlmanacEntry>().disableSaving().disableOverrides());

    @Nullable
    public static AbstractAlmanacEntry getEntry(ResourceLocation identifier) {
        return REGISTRY.get().getValue(identifier);
    }

    public static void learned(Player player) {
        if (player != null) {
        }
    }
}
