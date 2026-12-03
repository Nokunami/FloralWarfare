package nokunami.floral_warfare.client.cosmetic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.ExtraCodecs;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CosmeticOffset {
//    private final Either<ResourceLocation, TagKey<EntityType<?>>> id;
//    private final Optional<Vector3f> translation;
//    private final Optional<Vector3f> rotation;
//    private final Optional<Float> scale;
//
//    public CosmeticOffset(Either<ResourceLocation, TagKey<EntityType<?>>> id, Optional<Vector3f> translation, Optional<Vector3f> rotation, Optional<Float> scale) {
//        this.id = id;
//        this.translation = translation;
//        this.rotation = rotation;
//        this.scale = scale;
//    }
//
//    public Either<ResourceLocation, TagKey<EntityType<?>>> id() { return id; }
//    private Optional<Vector3f> translation() { return translation; }
//    private Optional<Vector3f> rotation() { return rotation; }
//    private Optional<Float> scale() { return scale; }
//
//    public static final Codec<CosmeticOffset> CODEC = RecordCodecBuilder.create(i -> i.group(
//            ID_OR_TAG_CODEC.fieldOf("id").forGetter(CosmeticOffset::id),
//            ExtraCodecs.VECTOR3F.optionalFieldOf("translation").forGetter(CosmeticOffset::translation),
//            ExtraCodecs.VECTOR3F.optionalFieldOf("rotation").forGetter(CosmeticOffset::rotation),
//            Codec.FLOAT.optionalFieldOf("scale").forGetter(CosmeticOffset::scale)
//    ).apply(i, CosmeticOffset::new));

    public record Offset(float tx, float ty, float tz, Quaternionf rotation, float scale) {
        public static final Offset IDENTITY = new Offset(0, 0, 0, new Quaternionf(), 1);

        public Offset then(Offset n) {
            var t = new Vector3f(n.tx, n.ty, n.tz).mul(scale).rotate(rotation).add(tx, ty, tz);
            return new Offset(t.x, t.y, t.z, new Quaternionf(rotation).mul(n.rotation), scale * n.scale);
        }
    }

    public record OffsetTransform(Optional<Vector3f> translation, Optional<Vector3f> rotation, Optional<Float> scale) {
        public static final Codec<OffsetTransform> CODEC = RecordCodecBuilder.create(i -> i.group(
                ExtraCodecs.VECTOR3F.optionalFieldOf("translation").forGetter(OffsetTransform::translation),
                ExtraCodecs.VECTOR3F.optionalFieldOf("rotation").forGetter(OffsetTransform::rotation),
                Codec.FLOAT.optionalFieldOf("scale").forGetter(OffsetTransform::scale)
        ).apply(i, OffsetTransform::new));

        public Offset bake(Offset base) {
            float tx = base.tx, ty = base.ty, tz = base.tz;
            if (translation.isPresent()) {
                var t = translation.get();
                tx = t.x / 16;
                ty = t.y / 16;
                tz = t.x / 16;
            }
            var rot = base.rotation;
            if (rotation.isPresent()) {
                var r = rotation.get();
                rot = new Quaternionf().rotationXYZ(
                        (float) Math.toRadians(r.z),
                        (float) Math.toRadians(r.z),
                        (float) Math.toRadians(r.z)
                );
            }
            return new Offset(tx, ty, tz, rot, scale.orElse(base.scale));
        }
    }

    public record BoneRef(String partName, String method) {
        public static final Codec<BoneRef> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.STRING.fieldOf("modelPart").forGetter(BoneRef::partName),
                Codec.STRING.optionalFieldOf("method", "translateAndRotate")
//                        .validate(m -> m.equals("translateAndRotate") ? DataResult.success(m) : DataResult.error(() -> "unknown method: " + m))
                        .forGetter(BoneRef::method)
        ).apply(i, BoneRef::new));
    }

    public sealed interface AnchorStep {
        record Pose(OffsetTransform ot) implements AnchorStep {}
        record Bone(BoneRef br) implements AnchorStep {}

        Codec<AnchorStep> CODEC = Codec.either(BoneRef.CODEC, OffsetTransform.CODEC).xmap(
                e -> e.<AnchorStep>map(Bone::new, Pose::new),
                s -> s instanceof Bone b ? Either.left(b.br) : Either.right(((Pose) s).ot)
        );
    }

    public record AnchorEntry(Optional<List<AnchorStep>> anchor, Optional<OffsetTransform> ot) {
        public static final Codec<AnchorEntry> CODEC = RecordCodecBuilder.create(i -> i.group(
                AnchorStep.CODEC.listOf().optionalFieldOf("anchor").forGetter(AnchorEntry::anchor),
                OffsetTransform.CODEC.optionalFieldOf("offset").forGetter(AnchorEntry::ot)
        ).apply(i, AnchorEntry::new));
    }

    public static final Codec<Map<String, AnchorEntry>> FILE_CODEC = Codec.unboundedMap(Codec.STRING, AnchorEntry.CODEC);

    public sealed interface RawStep {
        record PoseStep(Offset o) implements RawStep {}
        record BoneStep(String s) implements RawStep {}
    }

    public record AnchorDef(List<RawStep> steps) {
        public static final AnchorDef EMPTY = new AnchorDef(List.of());
    }

    sealed interface BakedStep {
        void apply(PoseStack poseStack);

        record BakedPose(Offset o) implements BakedStep {
            public void apply(PoseStack poseStack) {
                poseStack.translate(o.tx, o.ty, o.tz);
                poseStack.mulPose(o.rotation);
                poseStack.scale(o.scale, o.scale, o.scale);
            }
        }

        record BakedBone(ModelPart part) implements BakedStep {
            public void apply(PoseStack poseStack) { part.translateAndRotate(poseStack); }
        }
    }
}