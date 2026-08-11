package nokunami.floral_warfare.common.statusBuff;

import com.google.common.collect.Maps;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.registries.FWRegistries;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Supplier;

public class BuffStatus {
    private final Map<Attribute, AttributeModifier> attributeModifiers = Maps.newHashMap();
    private final MobEffectCategory category;
    private final int color;
    @Nullable
    private String descriptionId;
    private Supplier<BuffStatusInstance.FactorData> factorDataFactory = () -> null;

    public BuffStatus(MobEffectCategory pCategory) { this(pCategory, 16777215); }
    public BuffStatus(MobEffectCategory pCategory, int pColor) {
        category = pCategory;
        color = pColor;
//        initClient();
    }

    public Optional<BuffStatusInstance.FactorData> createFactorData() {
        return Optional.ofNullable(factorDataFactory.get());
    }

    public void applyEffectTick(LivingEntity livingEntity, int amp) {
    }

    public void applyInstantenousEffect(Entity source, Entity indirectSource, LivingEntity livingEntity, int amp, double health) {
    }

    public boolean isDurationEffectTick(int pDuration, int pAmplifier) { return true; }

    public boolean isInstantenous() { return false; }

    protected String getOrCreateDescriptionId() {
        return descriptionId == null ? descriptionId = Util.makeDescriptionId("buff_status", FWRegistries.statusEffects().getKey(this)) : descriptionId;
    }
    public String getDescriptionId() { return getOrCreateDescriptionId(); }
    public Component getDisplayName() { return Component.translatable(getDescriptionId()); }

    public MobEffectCategory getCategory() { return category; }
    public int getColor() { return color; }
    public Map<Attribute, AttributeModifier> getAttributeModifiers() { return attributeModifiers; }
    public boolean isBeneficial() { return category == MobEffectCategory.BENEFICIAL; }

    public BuffStatus addAttributeModifier(Attribute pAttribute, String pUuid, double pAmount, AttributeModifier.Operation pOperation) {
        AttributeModifier attributemodifier = new AttributeModifier(UUID.fromString(pUuid), this::getDescriptionId, pAmount, pOperation);
        attributeModifiers.put(pAttribute, attributemodifier);
        return this;
    }

    public void removeAttributeModifiers(LivingEntity livingEntity, AttributeMap attributeMap, int amp) {
        for(Map.Entry<Attribute, AttributeModifier> entry : attributeModifiers.entrySet()) {
            AttributeInstance attributeinstance = attributeMap.getInstance(entry.getKey());
            if (attributeinstance != null) {
                attributeinstance.removeModifier(entry.getValue());
            }
        }
    }

    public void addAttributeModifiers(LivingEntity livingEntity, AttributeMap attributeMap, int amp) {
        for(Map.Entry<Attribute, AttributeModifier> entry : attributeModifiers.entrySet()) {
            AttributeInstance attributeinstance = attributeMap.getInstance(entry.getKey());
            if (attributeinstance != null) {
                AttributeModifier attributemodifier = entry.getValue();
                attributeinstance.removeModifier(attributemodifier);
                attributeinstance.addPermanentModifier(new AttributeModifier(attributemodifier.getId(), getDescriptionId() + " " + amp, getAttributeModifierValue(amp, attributemodifier), attributemodifier.getOperation()));
            }
        }
    }

    public double getAttributeModifierValue(int amp, AttributeModifier modifier) { return modifier.getAmount() * (double) (amp + 1); }

    public List<ItemStack> getCurativeItems() {
        ArrayList<ItemStack> ret = new ArrayList<>();
        ret.add(new ItemStack(Items.MILK_BUCKET));
        return ret;
    }

    public int getSortOrder(BuffStatusInstance instance) { return getColor(); }
}