package nokunami.floral_warfare.data.sprout;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import nokunami.floral_warfare.FloralWarfare;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SproutPoolLoader extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = new Gson();
    private static List<SproutPool> ENTRIES = List.of();

    public SproutPoolLoader() { super(GSON, "sprout_pools"); /* reads data/<namespace>/sprout_pools/*.json */ }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> jsons, ResourceManager manager, ProfilerFiller profiler) {
        List<SproutPool> combined = new ArrayList<>();

        for (var entry : jsons.entrySet()) {
            ResourceLocation fileId = entry.getKey();

            SproutPool.LIST_CODEC.parse(JsonOps.INSTANCE, entry.getValue())
                    .resultOrPartial(err -> FloralWarfare.LOGGER.error("Failed to parse sprout pool file {}: {}", fileId, err))
                    .ifPresent(pools -> {
                        for (SproutPool pool : pools) {
                            pool.setFile(fileId);
                        }
                        combined.addAll(pools);
                    });
        }

        ENTRIES = List.copyOf(combined);
    }

    public static List<SproutPool> getPools() {
        return ENTRIES;
    }

    public static Optional<SproutPool> getPool(ResourceLocation id) {
        return ENTRIES.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}