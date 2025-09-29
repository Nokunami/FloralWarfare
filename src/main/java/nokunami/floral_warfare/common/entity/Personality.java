package nokunami.floral_warfare.common.entity;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.registries.FWPersonality;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static nokunami.floral_warfare.common.registries.FWPersonality.PERSONALITY_KEY;

public class Personality {
    public static final List<Personality> PERSONALITIES = new ArrayList<>();
    public static final Map<String, Personality> PERSONALITY_MAP = new IdentityHashMap<>();
    public final String id;
    public PersonalityTraits traits;
    private String descriptionId;

    public Personality(String id, PersonalityTraits traits) {
        this.id = id;
        this.traits = traits;
        PERSONALITIES.add(this);
    }

    public Personality(String id) {
        this(id, new PersonalityTraits.Builder().build());
    }

    public static String randomId(RandomSource randomSource) {
        var personality = RegistryManager.ACTIVE.getRegistry(PERSONALITY_KEY).getEntries();
        if (personality.stream().findAny().isPresent() && personality.stream().noneMatch(p -> p.getValue().traits.isExclusive()))
            return personality.stream().toList().get(randomSource.nextIntBetweenInclusive(0, personality.size())).getKey().location().toString();
        return FWPersonality.MOOD.getKey().location().toString();
    }

    public static Personality randomIdr(RandomSource randomSource) {
        var personality = RegistryManager.ACTIVE.getRegistry(PERSONALITY_KEY).getEntries();
        if (personality.stream().findAny().isPresent() && personality.stream().noneMatch(p -> p.getValue().traits.isExclusive()))
            return personality.stream().toList().get(randomSource.nextIntBetweenInclusive(0, personality.size()-1)).getValue();
        return FWPersonality.MOOD.get();
    }

    public static Personality getPersonality(String id) {
        var personality = RegistryManager.ACTIVE.getRegistry(PERSONALITY_KEY).getEntries();
        if (personality.stream().findFirst().filter(p -> p.getValue().id.equals(id)).isPresent())
            return personality.stream().findFirst().filter(p -> p.getValue().id.equals(id)).get().getValue();
        return FWPersonality.MOOD.get();
    }

    public static <T>Collector<T, ? , T> collector() {
        return Collectors.collectingAndThen(Collectors.toList(), l -> {
            if (l.size() != 1) {
                throw new IllegalStateException();
            }
            return l.get(0);
        });
    }

    public Component getDescription() {
        return Component.translatable(this.getDescriptionId());
    }

    public String toString() {
        return RegistryManager.ACTIVE.getRegistry(PERSONALITY_KEY).getKey(this).getPath();
    }

    protected String getOrCreateDescriptionId() {
        if (this.descriptionId == null) {
            this.descriptionId = Util.makeDescriptionId("personality", RegistryManager.ACTIVE.getRegistry(PERSONALITY_KEY).getKey(this));
        }

        return this.descriptionId;
    }

    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }

    public String getDescriptionId(Personality personality) {
        return this.getDescriptionId();
    }

    public static class PersonalityTraits {
        float positiveModifier;
        float negativeModifier;
        float positiveOverride;
        float negativeOverride;
//        boolean positiveOverride;
//        boolean negativeOverride;
        boolean exclusive;

        public PersonalityTraits(Builder builder) {
            positiveModifier = builder.positiveModifier;
            negativeModifier = builder.negativeModifier;
            positiveOverride = builder.positiveOverride;
            negativeOverride = builder.negativeOverride;
            exclusive = builder.exclusive;
        }

        public float getPositiveModifier() {
            return positiveModifier;
        }

        public float getNegativeModifier() {
            return negativeModifier;
        }

        public float getPositiveOverride() {
            return positiveOverride;
        }

        public float getNegativeOverride() {
            return negativeOverride;
        }

//        public boolean getPositiveOverride() {
//            return positiveOverride;
//        }
//
//        public boolean getNegativeOverride() {
//            return negativeOverride;
//        }

        public boolean isExclusive() {
            return exclusive;
        }

        public static class Builder {
            float positiveModifier = 1;
            float negativeModifier = 1;
            float positiveOverride;
            float negativeOverride;
            boolean exclusive;

            public Builder positiveModifier(float value) {
                positiveModifier = value;
                return this;
            }

            public Builder negativeModifier(float value) {
                negativeModifier = value;
                return this;
            }

            public Builder positiveOverride(float value) {
                positiveOverride = value;
                return this;
            }

            public Builder negativeOverride(float value) {
                negativeOverride = value;
                return this;
            }

            public Builder exclusive() {
                exclusive = true;
                return this;
            }

            public PersonalityTraits build() {
                return new PersonalityTraits(this);
            }
        }
    }
}
