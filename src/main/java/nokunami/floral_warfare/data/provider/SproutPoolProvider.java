package nokunami.floral_warfare.data.provider;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.TagKey;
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
import java.util.function.Supplier;

public abstract class SproutPoolProvider implements DataProvider {
    private final PackOutput.PathProvider pathProvider;
    private final ExistingFileHelper existingFileHelper;
    private final Function<EntityType<?>, ResourceLocation> intrinsic;
    private final Map<ResourceLocation, List<SproutPool>> pools = new LinkedHashMap<>();

    public SproutPoolProvider(PackOutput output, ExistingFileHelper helper) {
        pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "sprout_pools");
        existingFileHelper = helper;
        intrinsic = ForgeRegistries.ENTITY_TYPES::getKey;
    }

    protected abstract void addPools();

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput cache) {
        pools.clear();
        addPools();

        List<CompletableFuture<?>> futures = new ArrayList<>();
        for (var entry : pools.entrySet()) {
            ResourceLocation fileId = entry.getKey();
            Path path = pathProvider.json(fileId);

            for (SproutPool pool : entry.getValue()) {
                if (pool.getId().left().isPresent()) {
                    ResourceLocation entityId = pool.getId().left().get();
                    if (!ForgeRegistries.ENTITY_TYPES.containsKey(entityId)) {
                        throw new IllegalStateException(
                                "Sprout pool file " + fileId + " references non-existent entity type: " + entityId
                        );
                    }
                }
                // Tag references aren't validated here — tag contents aren't guaranteed to exist
                // at datagen time (they can come from other datapacks loaded later), so we skip
                // eagerly checking tag membership and leave that to ExistingFileHelper below.
            }

            existingFileHelper.trackGenerated(fileId, PackType.SERVER_DATA, ".json", "sprout_pool");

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

        public PoolBuilder addOptional(EntityType<?> plant) { return add(intrinsic.apply(plant), false, 1); }
        public PoolBuilder addOptional(EntityType<?> plant, float weight) { return add(intrinsic.apply(plant), false, weight); }

        public PoolBuilder add(Supplier<? extends EntityType<?>> plant) { return add(intrinsic.apply(plant.get()), true, 1); }
        public PoolBuilder add(Supplier<? extends EntityType<?>> plant, float weight) { return add(intrinsic.apply(plant.get()), true, weight); }

        public PoolBuilder add(EntityType<?> plant) { return add(intrinsic.apply(plant), true, 1); }
        public PoolBuilder add(EntityType<?> plant, float weight) { return add(intrinsic.apply(plant), true, weight); }

        private PoolBuilder add(ResourceLocation id, boolean required, float weight) {
            target.add(new SproutPool(Either.left(id), required, weight)); return this;
        }

        public PoolBuilder addOptionalTag(TagKey<EntityType<?>> tag) { return addTag(tag, false, 1); }
        public PoolBuilder addOptionalTag(TagKey<EntityType<?>> tag, float weight) { return addTag(tag, false, weight); }

        public PoolBuilder addTag(TagKey<EntityType<?>> tag) { return addTag(tag, true, 1); }
        public PoolBuilder addTag(TagKey<EntityType<?>> tag, float weight) { return addTag(tag, true, weight); }

        private PoolBuilder addTag(TagKey<EntityType<?>> tag, boolean required, float weight) {
            target.add(new SproutPool(Either.right(tag), required, weight)); return this;
        }
    }
}