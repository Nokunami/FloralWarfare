package nokunami.floral_warfare.data.provider;

import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.data.sprout.SproutPool;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public abstract class SproutPoolProvider implements DataProvider {
    private final PackOutput.PathProvider pathProvider;
    private final ExistingFileHelper existingFileHelper;
    private final Function<EntityType<?>, ResourceLocation> intrinsicIdGetter;
    private final Map<ResourceLocation, List<SproutPool>> pools = new LinkedHashMap<>();

    protected SproutPoolProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "sprout_pools");
        this.existingFileHelper = existingFileHelper;
        this.intrinsicIdGetter = ForgeRegistries.ENTITY_TYPES::getKey;
    }

    protected abstract void addPools();

    @Override
    public CompletableFuture<?> run(@NotNull CachedOutput cache) {
        pools.clear();
        addPools();

        List<CompletableFuture<?>> futures = new ArrayList<>();
        for (var entry : pools.entrySet()) {
            ResourceLocation fileId = entry.getKey();
            Path path = pathProvider.json(fileId);

            for (SproutPool pool : entry.getValue()) {
                ResourceLocation id = pool.getId();
                if (!ForgeRegistries.ENTITY_TYPES.containsKey(id)) {
                    throw new IllegalStateException(
                            "Sprout pool file " + fileId + " references non-existent entity type: " + id
                    );
                }
            }

            existingFileHelper.trackGenerated(fileId, PackType.SERVER_DATA, ".json", "sprout_pools");

            var json = SproutPool.LIST_CODEC.encodeStart(JsonOps.INSTANCE, entry.getValue())
                    .getOrThrow(false, err -> {
                        throw new IllegalStateException("Failed to encode sprout pool file " + fileId + ": " + err);
                    });
            futures.add(DataProvider.saveStable(cache, json, path));
        }
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override public @NotNull String getName() { return "Sprout Pools"; }

    protected PoolBuilder pool(ResourceLocation fileId) { return new PoolBuilder(pools.computeIfAbsent(fileId, k -> new ArrayList<>())); }

    public class PoolBuilder {
        private final List<SproutPool> target;

        PoolBuilder(List<SproutPool> target) { this.target = target; }

        public PoolBuilder add(EntityType<?> value) {
            return add(intrinsicIdGetter.apply(value), false, 1);
        }

        public PoolBuilder add(EntityType<?> value, float weight) {
            return add(intrinsicIdGetter.apply(value), false, weight);
        }

        public PoolBuilder add(EntityType<?> value, boolean required, float weight) {
            return add(intrinsicIdGetter.apply(value), required, weight);
        }

        public PoolBuilder addRequired(EntityType<?> value, float weight) {
            return add(value, true, weight);
        }

        public PoolBuilder add(ResourceLocation id, float weight) {
            target.add(new SproutPool(id, false, weight));
            return this;
        }

        public PoolBuilder add(ResourceLocation id, boolean required, float weight) {
            target.add(new SproutPool(id, required, weight));
            return this;
        }
    }
}