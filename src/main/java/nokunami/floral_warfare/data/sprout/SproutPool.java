package nokunami.floral_warfare.data.sprout;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

import java.util.List;

public class SproutPool {

    public static final Codec<Either<ResourceLocation, TagKey<EntityType<?>>>> ID_OR_TAG_CODEC = Codec.STRING.comapFlatMap(
            s -> {
                if (s.startsWith("#")) {
                    ResourceLocation loc = ResourceLocation.tryParse(s.substring(1));
                    if (loc == null) return DataResult.error(() -> "Invalid tag id: " + s);
                    return DataResult.success(Either.right(TagKey.create(Registries.ENTITY_TYPE, loc)));
                } else {
                    ResourceLocation loc = ResourceLocation.tryParse(s);
                    if (loc == null) return DataResult.error(() -> "Invalid entity id: " + s);
                    return DataResult.success(Either.left(loc));
                }
            },
            either -> either.map(ResourceLocation::toString, tag -> "#" + tag.location())
    );

    public static final Codec<SproutPool> CODEC = RecordCodecBuilder.create(instance -> instance.group(
//            ResourceLocation.CODEC.fieldOf("id").forGetter(SproutPool::getId),
            ID_OR_TAG_CODEC.fieldOf("id").forGetter(SproutPool::getId),
            Codec.BOOL.optionalFieldOf("required", false).forGetter(SproutPool::isRequired),
            Codec.FLOAT.fieldOf("weight").forGetter(SproutPool::getWeight)
    ).apply(instance, SproutPool::new));

    public static final Codec<List<SproutPool>> LIST_CODEC = CODEC.listOf();

    private final Either<ResourceLocation, TagKey<EntityType<?>>> id;
    private final boolean required;
    private final float weight;
    private ResourceLocation file;

    public SproutPool(Either<ResourceLocation, TagKey<EntityType<?>>> id, boolean required, float weight) {
        this.id = id;
        this.required = required;
        this.weight = weight;
    }

    public Either<ResourceLocation, TagKey<EntityType<?>>> getId() { return id; }
    public boolean isRequired() { return required; }
    public float getWeight() { return weight; }

    public ResourceLocation getFile() { return file; }
    public void setFile(ResourceLocation file) { this.file = file; }
}
