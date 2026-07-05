package nokunami.floral_warfare.compat.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlantWellbeingProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof AbstractPlant plant) {
            if (plant instanceof BasePlant basePlant) {
                final Personality personality = basePlant.getPersonality();
                boolean hasPersonality = basePlant.isTamed();
                if (iPluginConfig.get(FWIdentifiers.Jade.FW_PLANT_PERSONALITY_DEBUG)) {
                    if (hasPersonality) {
                        if (pressedShiftKey) {
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_shift", "%s | pId: %s", personality.getDescription(), basePlant.getPersonalityId()));
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_pos", "Positive In: %s Ex: %s | Combat In: %s Ex: %s", personality.getPosI(), personality.getPosCombatI(), personality.getPosE(), personality.getPosCombatE()));
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_neg", "Negative In: %s Ex: %s | Combat In: %s Ex: %s", personality.getNegI(), personality.getNegCombatI(), personality.getNegE(), personality.getNegCombatE()));
                            if (basePlant.getTempMorale() > 0) {
                                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", basePlant.getMorale()).append(CommonComponents.SPACE)
                                        .append(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s", basePlant.getTempMorale()).withStyle(ChatFormatting.YELLOW)));
                            } else
                                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", basePlant.getMorale()));
                        } else {
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality", "%s", personality.getDescription()));
                        }
                    } else {
                        iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.debug_no_personality", "No Personality (Mood)"));
                    }
                }
                if (hasPersonality) {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality", "%s", personality.getDescription()));
                    if (pressedShiftKey) {
                        if (basePlant.getTempMorale() > 0) {
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", basePlant.getMorale()).append(CommonComponents.SPACE)
                                    .append(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s", basePlant.getTempMorale()).withStyle(ChatFormatting.YELLOW)));
                        } else
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", basePlant.getMorale()));
                    }
                }
            }

        }
    }

    @Override
    public ResourceLocation getUid() {
        return FWIdentifiers.Jade.FW_PLANT_MORAL;
    }
}