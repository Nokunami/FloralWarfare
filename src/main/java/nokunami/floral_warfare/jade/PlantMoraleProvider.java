package nokunami.floral_warfare.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.ai.PlantPersonality;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import static nokunami.floral_warfare.client.render.EmotionUtils.getPlantPersonality;

public enum PlantMoraleProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof AbstractPlant plant) {
            final PlantPersonality personality = getPlantPersonality(plant);
            iTooltip.add(Component.translatable("jade.floral_warfare.plant_personality." + personality.string()));
            if (pressedShiftKey) {
                iTooltip.add(Component.literal("pId: " + plant.getPlantPersonalityId()));
                if (plant.getTempMorale() > 0) {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", plant.getMorale()).append(CommonComponents.SPACE)
                        .append(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s", plant.getTempMorale()).withStyle(ChatFormatting.YELLOW)));
                }
                else iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_morale", "Plant Morale: %s", plant.getMorale()));
            }

        }
    }

    @Override
    public ResourceLocation getUid() {
        return JadeIdentifier.FW_PLANT_MORAL;
    }
}