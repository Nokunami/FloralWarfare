package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.registries.FWRegistries;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static nokunami.floral_warfare.common.registries.FWRegistries.Keys.PLANT_FAMILY;

public class PlantFamily {
    private final ChatFormatting textColor;
    private final TagKey<EntityType<?>> tagKey;
    private final TagKey<DamageType> damageWeak;
    private final TagKey<DamageType> damageResist;
    private final TagKey<DamageType> damageImmune;
    @Nullable
    private String descriptionId;
    @Nullable
    private Component description;
    private Consumer<AbstractPlant> pathFinding;
    private ThunderHit thunderHit;
    private boolean shouldDefaultToThunderHit = true;
    private BiomeTick biomeTick;

    public PlantFamily(ChatFormatting color, TagKey<EntityType<?>> tag, TagKey<DamageType> weak, TagKey<DamageType> resist, TagKey<DamageType> immune) {
        textColor = color;
        tagKey = tag;
        damageWeak = weak;
        damageResist = resist;
        damageImmune = immune;
    }

    public static final PlantFamily FALL_BACK_FAMILY = new PlantFamily(ChatFormatting.WHITE, null, null, null, null);

    public ChatFormatting getTextColor() { return textColor; }
    public boolean is(Entity entity) { return tagKey != null && entity.getType().is(tagKey); }
    public TagKey<DamageType> damageWeakToTag() { return damageWeak; }
    public TagKey<DamageType> damageResistanceTag() { return damageResist; }
    public TagKey<DamageType> damageImmunityTag() { return damageImmune; }
    public Consumer<AbstractPlant> pathFinding() { return pathFinding; }
    public void thunderHit(AbstractPlant plant, ServerLevel level, LightningBolt lightningBolt) {
        if (thunderHit != null)
            thunderHit.thunderHit(plant, level, lightningBolt);
    }
    public boolean shouldDefaultToThunderHit() { return shouldDefaultToThunderHit; }
    public void biomeTick(AbstractPlant plant, Holder<Biome> biome) { if (biomeTick != null) biomeTick.tick(plant, biome); }

    public PlantFamily setPathfindingMalus(Consumer<AbstractPlant> finding) {
        pathFinding = finding;
        return this;
    }

    public PlantFamily setThunderHit(ThunderHit hit) {
        thunderHit = hit;
        return this;
    }

    public PlantFamily shouldDefaultToThunderHit(boolean hit) {
        shouldDefaultToThunderHit = hit;
        return this;
    }

    public PlantFamily biomeTick(BiomeTick tick) {
        biomeTick = tick;
        return this;
    }

    public boolean isWeakTo(DamageSource source) {
        return (!(source.is(FWDamageTags.PLANT_IMMUNE) || source.is(FWDamageTags.PLANT_RESIST)) && source.is(FWDamageTags.PLANT_WEAK))
                || source.is(damageWeakToTag()) && !(source.is(damageResistanceTag()) || source.is(damageImmunityTag()));
    }
    public boolean isResistantTo(DamageSource source) { return source.is(damageResistanceTag()); }
    public boolean isImmuneTo(DamageSource source) {
        return source.is(damageImmunityTag()) || source.is(FWDamageTags.PLANT_IMMUNE);
    }

    public static List<PlantFamily> getFamilyForTag(Entity entity) {
        List<PlantFamily> list = new ArrayList<>();
        var entries = RegistryManager.ACTIVE.getRegistry(PLANT_FAMILY).getEntries().stream().filter(e -> e.getValue().is(entity));
        entries.forEach(p -> list.add(p.getValue()));
        return list;
    }

    public String getDescriptionId() {
        var makeDescriptionId = RegistryManager.ACTIVE.getRegistry(FWRegistries.PLANT_FAMILY).getKey(this);
        return descriptionId == null ? descriptionId = Util.makeDescriptionId("plant_family", makeDescriptionId) : descriptionId;
    }

    public Component getDescription() {
        return description == null ? description = Component.translatable(getDescriptionId()) : description;
    }

    public void addTooltip(List<Component> tooltip) {
        tooltip.add(getDescription().copy().withStyle(ChatFormatting.BOLD).withStyle(getTextColor()));
    }

    public void addAlmanacText(List<AlmanacText> tooltip) {
        tooltip.add(AlmanacText.component(getDescription().copy().withStyle(ChatFormatting.BOLD).withStyle(getTextColor()))
                .setDropShadow(true));
    }

    // ------ [ UTILITY ]

    public static boolean weakTo(@NotNull AbstractPlant plant, DamageSource source) {
        List<DamageSource> list = new ArrayList<>();
        plant.getPlantFamily().forEach(f -> {
            if (f.isWeakTo(source)) list.add(source);
        });
        return list.stream().findAny().isPresent();
    }

    public static boolean resistantTo(@NotNull AbstractPlant plant, DamageSource source) {
        List<DamageSource> list = new ArrayList<>();
        plant.getPlantFamily().forEach(f -> {
            if (source.is(FWDamageTags.PLANT_RESIST) || f.isResistantTo(source)) list.add(source);
        });
        return list.stream().findAny().isPresent();
    }

    public static boolean immuneTo(@NotNull AbstractPlant plant, DamageSource source) {
        List<DamageSource> list = new ArrayList<>();
        plant.getPlantFamily().forEach(f -> {
            if (f.isImmuneTo(source)) list.add(source);
        });
        return list.stream().findAny().isPresent();
    }

    public static boolean shouldDefaultThunderHit(@NotNull AbstractPlant plant) {
        List<PlantFamily> list = new ArrayList<>();
        plant.getPlantFamily().forEach(f -> {
            if (f.shouldDefaultToThunderHit()) list.add(f);
        });
        return list.stream().findAny().isPresent();
    }

    public static void setPathfinding(AbstractPlant plant) {
        plant.getPlantFamily().forEach(family -> {
            if (family.pathFinding() != null)
                family.pathFinding().accept(plant);
        });
    }

    public interface ThunderHit { void thunderHit(AbstractPlant plant, ServerLevel level, LightningBolt lightningBolt); }
    public interface BiomeTick { void tick(AbstractPlant plant, Holder<Biome> biome); }
}