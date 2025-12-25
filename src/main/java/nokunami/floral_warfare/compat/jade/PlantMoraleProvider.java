package nokunami.floral_warfare.compat.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.sprout.Sprout;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlantMoraleProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof BasePlant plant) {
            if (plant instanceof Sprout sprout) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.sprout_age", "Age: %s", Math.round((float) sprout.getSproutAge() /20)));
            final Personality personality = plant.getRawPersonality();
            if (pressedShiftKey) {
                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_shift", "%s | pId: %s", personality.getDescription(), plant.getPersonality()));
                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_pos", "Positive In: %s Ex: %s | Combat In: %s Ex: %s", personality.getPosI(), personality.getPosCombatI(), personality.getPosE(), personality.getPosCombatE()));
                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality_neg", "Negative In: %s Ex: %s | Combat In: %s Ex: %s", personality.getNegI(), personality.getNegCombatI(), personality.getNegE(), personality.getNegCombatE()));
                if (plant.getTempMorale() > 0) {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", plant.getMorale()).append(CommonComponents.SPACE)
                        .append(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s", plant.getTempMorale()).withStyle(ChatFormatting.YELLOW)));
                }
                else iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", plant.getMorale()));
            } else {
                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.personality", "%s", personality.getDescription()));
            }

        }
    }

    @Override
    public ResourceLocation getUid() {
        return JadeIdentifier.FW_PLANT_MORAL;
    }
}