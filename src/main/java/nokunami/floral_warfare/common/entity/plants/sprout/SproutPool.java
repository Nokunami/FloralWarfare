package nokunami.floral_warfare.common.entity.plants.sprout;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class SproutPool {
    private static final Codec<SproutPool> FULL_CODEC = RecordCodecBuilder.create(
            inst -> inst.group(
                    ExtraCodecs.TAG_OR_ELEMENT_ID.fieldOf("id").forGetter(SproutPool::elementOrTag),
                    Codec.FLOAT.optionalFieldOf("chance", 1F).forGetter(sproutPool -> sproutPool.chance),
                    Codec.BOOL.optionalFieldOf("required", Boolean.TRUE).forGetter(sproutPool -> sproutPool.required))
                    .apply(inst, SproutPool::new));
    public static final Codec<SproutPool> CODEC = Codec.either(ExtraCodecs.TAG_OR_ELEMENT_ID, FULL_CODEC).xmap(
            (either) -> either.map(
                    loc -> new SproutPool(loc, 1, true),
                    sproutPool -> sproutPool),
            sproutPool -> sproutPool.required ? Either.left(sproutPool.elementOrTag()) : Either.right(sproutPool));
    private final ResourceLocation id;
    private final float chance;
    private final boolean tag;
    private final boolean required;

    private SproutPool(ResourceLocation plantId, float chanceToSpawn, boolean isTag, boolean isRequired) {
        id = plantId;
        chance = chanceToSpawn;
        tag = isTag;
        required = isRequired;
    }

    private SproutPool(ExtraCodecs.TagOrElementLocation tagId, float chanceToSpawn, boolean isRequired) {
        id = tagId.id();
        chance = chanceToSpawn;
        tag = tagId.tag();
        required = isRequired;
    }

    private ExtraCodecs.TagOrElementLocation elementOrTag() {
        return new ExtraCodecs.TagOrElementLocation(id, tag);
    }

    public static SproutPool element(ResourceLocation elementLocation, float chance) {
        return new SproutPool(elementLocation, chance, false, true);
    }

    public static SproutPool optionalElement(ResourceLocation elementLocation, float chance) {
        return new SproutPool(elementLocation, chance, false, false);
    }

    public static SproutPool add(ResourceLocation tagLocation, float chance) {
        return new SproutPool(tagLocation, chance, true, true);
    }

    public static SproutPool optionalTag(ResourceLocation tagLocation, float chance) {
        return new SproutPool(tagLocation, chance, true, false);
    }

    public <T> boolean build(SproutPool.Lookup<T> pLookup, Consumer<T> pConsumer) {
        if (tag) {
            Collection<T> collection = pLookup.tag(id);
            if (collection == null) return !required;
            collection.forEach(pConsumer);
        } else {
            T t = pLookup.element(id);
            if (t == null) return !required;
            pConsumer.accept(t);
        }
        return true;
    }

    public void visitRequiredDependencies(Consumer<ResourceLocation> visitor) {
        if (tag && required) visitor.accept(id);
    }

    public void visitOptionalDependencies(Consumer<ResourceLocation> visitor) {
        if (tag && !required) visitor.accept(id);
    }

    public boolean verifyIfPresent(Predicate<ResourceLocation> elementPredicate, Predicate<ResourceLocation> tagPredicate) {
        return !required || (tag ? tagPredicate : elementPredicate).test(id);
    }

    public String toString() {
        StringBuilder stringbuilder = new StringBuilder();
        if (tag) stringbuilder.append('#');

        stringbuilder.append(id);
        if (!required) stringbuilder.append('?');

        return stringbuilder.toString();
    }

    public ResourceLocation getId() { return id; }
    public boolean isRequired() { return required; }
    public boolean isTag() { return tag; }

    public interface Lookup<T> {
        @Nullable T element(ResourceLocation pElementLocation);
        @Nullable Collection<T> tag(ResourceLocation pTagLocation);
    }
}
