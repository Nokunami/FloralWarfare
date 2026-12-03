package nokunami.floral_warfare.client.cosmetic;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;

import java.util.ArrayList;
import java.util.List;

public class CachedCosmeticOffsets {
    private CosmeticOffset.BakedStep[] bakedSteps = new CosmeticOffset.BakedStep[0];
    private int cachedGen = -1;
    private EntityType<?> last;

    public CosmeticOffset.BakedStep[] resolve(EntityType<?> type, ResourceLocation cosmetic) {
        if (cachedGen == CosmeticOffsetLoader.count && type == last) return bakedSteps;

        List<CosmeticOffset.BakedStep> out = new ArrayList<>();
        for (CosmeticOffset.RawStep s : CosmeticOffsetLoader.INST.get(cosmetic, type).steps()) {
            if (s instanceof CosmeticOffset.RawStep.PoseStep p) {
                out.add(new CosmeticOffset.BakedStep.BakedPose(p.o()));
            } else if (s instanceof CosmeticOffset.RawStep.BoneStep b) {
//                ModelPart part = bones.getBone(b.s());
//                if (part == null) {
//                    FloralWarfare.LOGGER.warn("{}: part on '{}' on {}", cosmetic, b.s(), type);
//                }
            }
        }
        bakedSteps = out.toArray(CosmeticOffset.BakedStep[]::new);
        cachedGen = CosmeticOffsetLoader.count;
        last = type;
        return bakedSteps;
    }
}
