package nokunami.floral_warfare.client;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Targeting;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.IPersonality;
import nokunami.floral_warfare.api.common.ai.IBeneficialTargeting;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.event.GatherAlmanacTooltipsEvent;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.registries.FWPersonalities;
import nokunami.floral_warfare.ids.AlmanacTooltip;

import static nokunami.floral_warfare.common.almanac.AlmanacTextProperties.textProperties;

public class AlmanacTooltips {

    public static void defaultPlantTooltips(GatherAlmanacTooltipsEvent event) {
        var entity = event.getEntity();
        var player = event.getPlayer();
        var tooltip = event.getAlmanacTexts();
        boolean creative = player.isCreative();
        boolean shift = player.isSecondaryUseActive();

//        if (entity instanceof AbstractPlant plant) {
//            var name = Component.empty().append(plant.getName()).withStyle();
//            if (plant.hasCustomName()) name.copy().withStyle(ChatFormatting.ITALIC);
//            tooltip.add(name);
//            boolean creative = player.isCreative();
//            boolean shift = player.isSecondaryUseActive();
//            boolean hasAbsorption = plant.getAbsorptionAmount() > 0;

//            var normalHealth = Component.translatableWithFallback(FWId.AlmanacTooltip.health, "%s/%s", Math.round(plant.getHealth()), Math.round(plant.getMaxHealth())).withStyle(TextStyles.BROWN);
//            var detailedHealth = Component.translatableWithFallback(FWId.AlmanacTooltip.healthDev, "%s/%s", plant.getHealth(), plant.getMaxHealth()).withStyle(TextStyles.BROWN);
//            var absorption = Component.translatableWithFallback(FWId.AlmanacTooltip.absorption, "(%s)", shift ? plant.getAbsorptionAmount() : Math.round(plant.getAbsorptionAmount()))
//                    .withStyle(ChatFormatting.GOLD).withStyle(ChatFormatting.BOLD);
//            var normalHp = hasAbsorption ? normalHealth.append(CommonComponents.SPACE).append(absorption) : normalHealth;
//            var detailedHp = hasAbsorption ? detailedHealth.append(CommonComponents.SPACE).append(absorption) : detailedHealth;
//
//            tooltip.add(shift ? detailedHp : normalHp);
//            plant.getPlantFamily().forEach(p -> p.addTooltip(tooltip));
//            if (plant instanceof IPersonality p) p.addToAlmanacTooltip(tooltip, shift);

//            var levelString = FWId.AlmanacTooltip.experience;
//            if (plant.getExp() >= plant.getMaxLevel()) levelString = FWId.AlmanacTooltip.maxLevel;
//
//            if (plant.getMaxLevel() > 0 && plant.getExp() > 0) tooltip.add(Component.translatableWithFallback(levelString, "Exp: %s", plant.getExp()));
//            if (plant.getActTick() != plant.getDefaultDelay())
//                tooltip.add(Component.translatableWithFallback(FWId.AlmanacTooltip.actDelay, "Action time: %s (%s)", Math.round(plant.getActTick() / 20), plant.getActTick()));

//            if (creative) {
//                if (plant.getTarget() != null)
//                    tooltip.add(Component.translatableWithFallback(FWId.AlmanacTooltip.plantTarget, "Target: %s", plant.getTarget().getName()).withStyle(TextStyles.BROWN));
//                if (plant.getAllyTarget() != null)
//                    tooltip.add(Component.translatableWithFallback(FWId.AlmanacTooltip.plantAllyTarget, "Ally Target: %s", plant.getAllyTarget().getName()).withStyle(TextStyles.BROWN));
//            }
//        }
        defaultName(tooltip, entity);
        defaultHealth(tooltip, entity, shift);
        defaultPlantFamily(tooltip, entity);
        defaultPersonality(tooltip, entity, shift);
        defaultPlantExp(tooltip, entity);
        defaultPlantAction(tooltip, entity, creative);
        defaultTarget(tooltip, entity, creative);
        defaultAllyTarget(tooltip, entity, creative);
        defaultSolarBank(tooltip, entity);
        defaultMultiHead(tooltip, entity, creative);
    }

    public static void defaultName(AlmanacTexts texts, Entity entity) {
        var name = Component.empty().append(entity.getName()).withStyle();
        if (entity.hasCustomName()) name.copy().withStyle(ChatFormatting.ITALIC);
        texts.add(name, textProperties().hideShadow());
    }

    public static void defaultHealth(AlmanacTexts texts, Entity entity, boolean hasShiftDown) {
        if (entity instanceof LivingEntity living) {
            boolean hasAbsorption = living.getAbsorptionAmount() > 0;

            var normalHealth = Component.translatable(AlmanacTooltip.health.id(), Math.round(living.getHealth()), Math.round(living.getMaxHealth()));
            var detailedHealth = Component.translatable(AlmanacTooltip.healthDev.id(), living.getHealth(), living.getMaxHealth());
            var absorption = Component.translatable(AlmanacTooltip.absorption.id(), hasShiftDown ? living.getAbsorptionAmount() : Math.round(living.getAbsorptionAmount()))
                    .withStyle(ChatFormatting.GOLD).withStyle(ChatFormatting.BOLD);
            var normalHp = hasAbsorption ? normalHealth.append(CommonComponents.SPACE).append(absorption) : normalHealth;
            var detailedHp = hasAbsorption ? detailedHealth.append(CommonComponents.SPACE).append(absorption) : detailedHealth;

            texts.add(hasShiftDown ? detailedHp : normalHp, textProperties().hideShadow());
        }
    }

    public static void defaultPlantFamily(AlmanacTexts texts, Entity entity) {
        if (entity instanceof AbstractPlant plant)
            plant.getPlantFamily().forEach(family -> texts.add(family.getDescription().copy().withStyle(ChatFormatting.BOLD).withStyle(family.getTextColor())));
    }

    public static void defaultPersonality(AlmanacTexts texts, Entity entity, boolean hasShiftDown) {
        if (entity instanceof IPersonality iPersonality) {
            if (!iPersonality.isPersonality(FWPersonalities.DEFAULT.get())) {
                var personalityDetailed = Component.translatableWithFallback("jade.floral_warfare.personality_detailed", "%s | Morale: %s", iPersonality.getPersonality().getDescription(), iPersonality.getAllMorale());
                var personality = Component.translatableWithFallback("jade.floral_warfare.personality", "%s", iPersonality.getPersonality().getDescription());
                texts.add(hasShiftDown ? personalityDetailed : personality, textProperties().hideShadow());
                if (hasShiftDown && iPersonality.getTempMorale() > 0)
                    texts.add(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s Temp Morale", iPersonality.getTempMorale()).withStyle(ChatFormatting.YELLOW), textProperties().hideShadow());
            }
        }
    }

    public static void defaultPlantExp(AlmanacTexts texts, Entity entity) {
        if (entity instanceof AbstractPlant plant) {
            var levelString = AlmanacTooltip.experience.id();
            if (plant.getExp() >= plant.getMaxLevel()) levelString = AlmanacTooltip.maxLevel.id();

            if (plant.getMaxLevel() > 0 && plant.getExp() > 0) texts.add(Component.translatable(levelString, plant.getExp()), textProperties().hideShadow());
        }
    }

    public static void defaultPlantAction(AlmanacTexts texts, Entity entity, boolean isCreative) {
        if (entity instanceof AbstractPlant plant) {
            if (plant.getActTick() != plant.getDefaultDelay())
                texts.add(Component.translatable(AlmanacTooltip.actDelay.id(), Math.round(plant.getActTick() / 20), plant.getActTick()), textProperties().hideShadow());
            if (isCreative)
                texts.add(Component.translatable(AlmanacTooltip.actionState.id(), plant.getActionState()), textProperties().hideShadow());
        }
    }

    public static void defaultTarget(AlmanacTexts texts, Entity entity, boolean isCreative) {
        if (entity instanceof Targeting targeting && isCreative) {
            if (targeting.getTarget() != null)
                texts.add(Component.translatable(AlmanacTooltip.plantTarget.id(), targeting.getTarget().getName()), textProperties().hideShadow());
        }
    }

    public static void defaultAllyTarget(AlmanacTexts texts, Entity entity, boolean isCreative) {
        if (entity instanceof IBeneficialTargeting targeting && isCreative) {
            if (targeting.getAllyTarget() != null)
                texts.add(Component.translatable(AlmanacTooltip.plantAllyTarget.id(), targeting.getAllyTarget().getName()), textProperties().hideShadow());
        }
    }

    public static void defaultSolarBank(AlmanacTexts texts, Entity entity) {
        if (entity instanceof ISolarPower power)
            texts.add(Component.translatable(AlmanacTooltip.solarBank.id(), power.getBank().getSolarBank()), textProperties().hideShadow());
    }

    public static void defaultMultiHead(AlmanacTexts texts, Entity entity, boolean isCreative) {
        if (entity instanceof IMultiHeadedEntity multiHead) {
            for (PlantPartEntity head : multiHead.getAllHeads()) {
                if (head != null) {
                    defaultPlantFamily(texts, head);
                    defaultPlantAction(texts, head, isCreative);
                    defaultTarget(texts, head, isCreative);
                    defaultAllyTarget(texts, head, isCreative);
                }
            }
        }
    }
}
