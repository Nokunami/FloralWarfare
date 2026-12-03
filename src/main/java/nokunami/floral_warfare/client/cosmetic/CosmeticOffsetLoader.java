package nokunami.floral_warfare.client.cosmetic;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.FloralWarfare;

import javax.annotation.Nullable;
import java.util.*;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.client.cosmetic.CosmeticOffset.FILE_CODEC;

public class CosmeticOffsetLoader extends SimpleJsonResourceReloadListener {
    public static final CosmeticOffsetLoader INST = new CosmeticOffsetLoader();
    public static volatile int count = 0;

    private volatile Map<ResourceLocation, Map<EntityType<?>, CosmeticOffset.AnchorDef>> defs = Map.of();

    public CosmeticOffsetLoader() { super(new Gson(), "cosmetic"); }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> jsonMap, ResourceManager manager, ProfilerFiller profiler) {
        Map<ResourceLocation, Map<EntityType<?>, CosmeticOffset.AnchorDef>> result = new HashMap<>();

        jsonMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(entry -> {
            ResourceLocation id = entry.getKey();
            String path = id.getPath();
            int firstSlash = path.indexOf('/');
            String fileName = path.substring(path.lastIndexOf('/') + 1);
            if (firstSlash < 0 || !fileName.endsWith("offset")) return;

            ResourceLocation cosmetic = fwId(id.getNamespace(), path.substring(0, firstSlash));

            FILE_CODEC.parse(JsonOps.INSTANCE, entry.getValue())
                    .resultOrPartial(err -> FloralWarfare.LOGGER.error("Invalid offset file {}: {}", id, err))
                    .ifPresent(entries -> {
                        CosmeticOffset.AnchorEntry def = entries.get("default");
                        Map<EntityType<?>, CosmeticOffset.AnchorDef> perMob = result.computeIfAbsent(cosmetic, k -> new HashMap<>());

                        entries.forEach((key, e) -> {
                            if (key.equals("default")) return;
                            ResourceLocation typeId = ResourceLocation.tryParse(key);
                            if (typeId == null || !ForgeRegistries.ENTITY_TYPES.containsKey(typeId)) {
                                FloralWarfare.LOGGER.warn("{}: unknown entity type {}", id, key);
                                return;
                            }
                            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(typeId);
                            perMob.put(type, build(e, def));
                        });
                    });
        });

        defs = result;
        count++;
        FloralWarfare.LOGGER.info("Loaded offsets for {} cosmetics", result.size());
    }

    private static CosmeticOffset.AnchorDef build(CosmeticOffset.AnchorEntry e, @Nullable CosmeticOffset.AnchorEntry def) {
        Optional<List<CosmeticOffset.AnchorStep>> anchor = e.anchor().isPresent() ? e.anchor() : def != null ? def.anchor() : Optional.empty();
        Optional<CosmeticOffset.OffsetTransform> offset = e.anchor().isPresent() ? e.ot() : def != null ? def.ot() : Optional.empty();

        List<CosmeticOffset.RawStep> steps = new ArrayList<>();
        for (CosmeticOffset.AnchorStep s : anchor.orElse(List.of())) {
            if (s instanceof CosmeticOffset.AnchorStep.Pose p)
                steps.add(new CosmeticOffset.RawStep.PoseStep(p.ot().bake(CosmeticOffset.Offset.IDENTITY)));
            else if (s instanceof CosmeticOffset.AnchorStep.Bone b)
                steps.add(new CosmeticOffset.RawStep.BoneStep(b.br().partName()));
        }
        offset.ifPresent(o -> steps.add(new CosmeticOffset.RawStep.PoseStep(o.bake(CosmeticOffset.Offset.IDENTITY))));
        return new CosmeticOffset.AnchorDef(fold(steps));
    }

    static List<CosmeticOffset.RawStep> fold(List<CosmeticOffset.RawStep> in) {
        List<CosmeticOffset.RawStep> out = new ArrayList<>();
        for (CosmeticOffset.RawStep s : in) {
            if (s instanceof CosmeticOffset.RawStep.PoseStep p && !out.isEmpty() && out.get(out.size() - 1) instanceof CosmeticOffset.RawStep.PoseStep prev) {
                out.set(out.size() - 1, new CosmeticOffset.RawStep.PoseStep(prev.o().then(p.o())));
            } else {
                out.add(s);
            }
        }
        return out;
    }

    public CosmeticOffset.AnchorDef get(ResourceLocation cosmetic, EntityType<?> type) {
        Map<EntityType<?>, CosmeticOffset.AnchorDef> perMob = defs.get(cosmetic);
        return perMob == null ? CosmeticOffset.AnchorDef.EMPTY : perMob.getOrDefault(type, CosmeticOffset.AnchorDef.EMPTY);
    }
}
