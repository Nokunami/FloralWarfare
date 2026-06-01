package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class PlantFamily {
    private final int textColor;
    private final TagKey<EntityType<?>> tagKey;
    private final TagKey<DamageType> damageWeak;
    private final TagKey<DamageType> damageResist;
    private final TagKey<DamageType> damageImmune;

    public PlantFamily(int color, TagKey<EntityType<?>> tag, TagKey<DamageType> weak, TagKey<DamageType> resist, TagKey<DamageType> immune) {
        textColor = color;
        tagKey = tag;
        damageWeak = weak;
        damageResist = resist;
        damageImmune = immune;
    }

    public int getTextColor() { return textColor; }
    public boolean is(Entity entity) { return entity.getType().is(tagKey); }
    public TagKey<DamageType> damageWeakToTag() { return damageWeak; }
    public TagKey<DamageType> damageResistanceTag() { return damageResist; }
    public TagKey<DamageType> damageImmunityTag() { return damageImmune; }
}