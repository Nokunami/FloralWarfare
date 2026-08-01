package nokunami.floral_warfare.data.sprout;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class SproutPool {
    public static final Codec<SproutPool> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("id").forGetter(SproutPool::getId),
            Codec.BOOL.optionalFieldOf("required", false).forGetter(SproutPool::isRequired),
            Codec.FLOAT.fieldOf("weight").forGetter(SproutPool::getWeight)
    ).apply(instance, SproutPool::new));

    public static final Codec<List<SproutPool>> LIST_CODEC = CODEC.listOf();

    private final ResourceLocation id;
    private final boolean required;
    private final float weight;
    private ResourceLocation file;

    public SproutPool(ResourceLocation id, boolean required, float weight) {
        this.id = id;
        this.required = required;
        this.weight = weight;
    }

    public ResourceLocation getId() { return id; }
    public boolean isRequired() { return required; }
    public float getWeight() { return weight; }

    public ResourceLocation getFile() { return file; }
    public void setFile(ResourceLocation file) { this.file = file; }
}
