package nokunami.floral_warfare.common.entity;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.api.common.IPersonality;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWPersonalities;
import nokunami.floral_warfare.common.registries.FWRegistries;

import java.util.*;
import java.util.stream.Collectors;

import static nokunami.floral_warfare.common.registries.FWRegistries.Keys.PERSONALITY;

public class Personality {
    public static final List<Personality> PERSONALITIES = new ArrayList<>();
    public static final Map<String, Personality> PERSONALITY_MAP = new IdentityHashMap<>();
    String id;
    private final double posInMul;
    private final double posExMul;
    private final double negInMul;
    private final double negExMul;
    private final double posInCombatMul;
    private final double posExCombatMul;
    private final double negInCombatMul;
    private final double negExCombatMul;
    private final boolean cheerful;

    public static final Personality NULL = new Personality(new Traits());

    public Personality(Traits builder) {
        posInMul = builder.posInMul;
        posExMul = builder.posExMul;
        negInMul = builder.negInMul;
        negExMul = builder.negExMul;
        posInCombatMul = builder.posInCombatMul;
        posExCombatMul = builder.posExCombatMul;
        negInCombatMul = builder.negInCombatMul;
        negExCombatMul = builder.negExCombatMul;
        cheerful = builder.cheerful;
        PERSONALITIES.add(this);
    }

    public String getId() { return id; }

    public double getPosI() { return posInMul; }
    public double getPosE() { return posExMul; }

    public double getNegI() { return negInMul; }
    public double getNegE() { return negExMul; }

    public double getPosCombatI() { return posInCombatMul; }
    public double getPosCombatE() { return posExCombatMul; }

    public double getNegCombatI() { return negInCombatMul; }
    public double getNegCombatE() { return negExCombatMul; }

    public boolean isCheerful() {
        return cheerful;
    }

    public double additionalConditions(BasePlant plant) {
        return 0;
    }

    public boolean interaction(BasePlant plant) {
        return false;
    }

    public boolean getOverall(int type) {
        double pos = (getPosI() + getPosE() + getPosCombatI() + getPosCombatE()) / 4;
        double neg = (getNegI() + getNegE() + getNegCombatI() + getNegCombatE()) / 4;
        return type == 1 ? pos > neg : pos < neg;
    }

    public boolean getOverallPositive() {
        double pos = (getPosI() + getPosE() + getPosCombatI() + getPosCombatE()) / 4;
        double neg = (getNegI() + getNegE() + getNegCombatI() + getNegCombatE()) / 4;
        return pos >= neg;
    }
    public boolean getOverallNegative() {
        double pos = (getPosI() + getPosE() + getPosCombatI() + getPosCombatE()) / 4;
        double neg = (getNegI() + getNegE() + getNegCombatI() + getNegCombatE()) / 4;
        return pos <= neg;
    }

    public Component getDescription() { return Component.translatable(getDescriptionId()); }

    public String toString() { return FWRegistries.personalities().getKey(this).getPath(); }

    public String get() { return FWRegistries.personalities().getKey(this).getPath(); }
    public String getWithNamespace() {
        ResourceLocation rl = RegistryManager.ACTIVE.getRegistry(PERSONALITY).getKey(this);
        return rl.getNamespace() != null ? rl.getNamespace() : "test" + "." + rl.getPath();
    }

    public String getOrCreateDescriptionId() {
        return id == null ? Util.makeDescriptionId("personality", FWRegistries.personalities().getKey(this)) : id;
    }

    public String getDescriptionId() { return getOrCreateDescriptionId(); }

    protected static Set<Map.Entry<ResourceKey<Personality>, Personality>> getAvailablePersonalities() {
        return FWRegistries.personalities().getEntries().stream().filter(p -> p.getValue() != FWPersonalities.DEFAULT.get()).collect(Collectors.toSet());
    }

    public static void setRandom(BasePlant plant) {
        var i = getAvailablePersonalities().stream().toList();
//        setPersonality(plant, plant.getRandom().nextIntBetweenInclusive(0, i.size() - 1));
        plant.setPersonalityId(i.get(Math.min(plant.getRandom().nextIntBetweenInclusive(0, i.size() - 1), i.size() - 1)).getValue().getOrCreateDescriptionId());
    }

    public static void setRandomPositive(BasePlant plant) {
//        var i = getAvailablePersonalities().stream().filter(p -> p.getValue().getOverallPositive()).toList();
//        setPersonality(plant, plant.getRandom().nextIntBetweenInclusive(0, i.stream().toList().size() - 1));

        var i = getAvailablePersonalities().stream().filter(p -> p.getValue().getOverallPositive()).toList();
        plant.setPersonalityId(i.get(Math.min(plant.getRandom().nextIntBetweenInclusive(0, i.size() - 1), i.size() - 1)).getValue().getOrCreateDescriptionId());
    }

    public static void setRandomNegative(BasePlant plant) {
//        var i = getAvailablePersonalities().stream().filter(p -> p.getValue().getOverallNegative()).toList();
//        setPersonality(plant, plant.getRandom().nextIntBetweenInclusive(0, i.stream().toList().size() - 1));

        var i = getAvailablePersonalities().stream().filter(p -> p.getValue().getOverallNegative()).toList();
        plant.setPersonalityId(i.get(Math.min(plant.getRandom().nextIntBetweenInclusive(0, i.size() - 1), i.size() - 1)).getValue().getOrCreateDescriptionId());
    }

    public static void setPersonality(BasePlant plant, int value) {
        var i = getAvailablePersonalities();
        var l = i.stream().toList();
        plant.setPersonalityId(l.get(Math.min(value, l.size() - 1)).getValue().getOrCreateDescriptionId());
    }

    public static <T extends IPersonality> Personality getPersonality(T plant) {
        var i = FWRegistries.personalities().getEntries();
        var e = i.stream().filter(p -> Objects.equals(p.getValue().getOrCreateDescriptionId(), plant.getPersonalityId())).findAny();
        if (e.isPresent()) return e.get().getValue();
        return FWPersonalities.MOOD.get();
    }

    public static Personality getPersonality(String personalityString) {
        var i = FWRegistries.personalities().getEntries();
        var e = i.stream().filter(p -> Objects.equals(p.getValue().getOrCreateDescriptionId(), personalityString)).findAny();
        if (e.isPresent()) return e.get().getValue();
        return FWPersonalities.MOOD.get();
    }

    public static class Traits {
        private double posInMul = 1;
        private double posExMul = 1;
        private double negInMul = 1;
        private double negExMul = 1;
        private double posInCombatMul = 1;
        private double posExCombatMul = 1;
        private double negInCombatMul = 1;
        private double negExCombatMul = 1;
        private boolean cheerful = false;

        public static Traits zero() {
            return new Traits()
                    .pos(0, 0)
                    .posCombat(0, 0)
                    .neg(0, 0)
                    .negCombat(0, 0);
        }

        public Traits pos(double posIn, double posEx) {
            posInMul = posIn;
            posExMul = posEx;
            return this;
        }

        public Traits posCombat(double combatPosIn, double combatPosEx) {
            posInCombatMul = combatPosIn;
            posExCombatMul = combatPosEx;
            return this;
        }

        public Traits neg(double negIn, double negEx) {
            negInMul = negIn;
            negExMul = negEx;
            return this;
        }

        public Traits negCombat(double combatNegIn, double combatNegEx) {
            negInCombatMul = combatNegIn;
            negExCombatMul = combatNegEx;
            return this;
        }

        public Traits cheerful() {
            cheerful = true;
            return this;
        }

//        public TestPersonality build() {
//            return new TestPersonality(this);
//        }
    }
}
