package nokunami.floral_warfare.common.almanac;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import nokunami.floral_warfare.common.registries.FWAlmanacEntries;
import nokunami.floral_warfare.common.registries.FWRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class AlmanacHelper {

    @Nullable
    public static AbstractAlmanacEntry getEntry(ResourceLocation identifier) {
        return FWRegistries.almanacEntries().getValue(identifier);
    }

    public static void learned(Player player) {
        if (player != null) {
        }
    }
}
