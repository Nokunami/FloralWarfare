package nokunami.floral_warfare.api.common;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.registries.FWPersonalities;

import java.util.List;

public interface IPersonality {

    float getMorale();
    void setMorale(float morale);

    float getTempMorale();
    void setTempMorale(float morale);

    default float getAllMorale() { return getMorale() + getTempMorale(); }

    default boolean getMood(PlantMood mood) {
        return switch (mood) {
            case IS_VERY_HAPPY -> getAllMorale() >= 50;
            case IS_HAPPY -> getAllMorale() >= 20;
            case IS_MOOD -> getAllMorale() >= 0 && getAllMorale() < 20;
            case IS_SAD -> getAllMorale() < 0;
            case IS_DEPRESSED -> getAllMorale() <= -15;
        };
    }

    void setPersonalityId(String id);
    String getPersonalityId();
    default Personality getPersonality() { return Personality.getPersonality(this); }
    default boolean isPersonality(Personality personality) { return Personality.getPersonality(this) == personality; }

    default void addToAlmanacTooltip(List<AlmanacText> almanacTexts, boolean hasShiftDown) {
        if (!isPersonality(FWPersonalities.DEFAULT.get())) {
            if (hasShiftDown)
                almanacTexts.add(AlmanacText.component(Component.translatableWithFallback("jade.floral_warfare.personality_detailed", "%s | Morale: %s", getPersonality().getDescription(), getAllMorale())));
            else
                almanacTexts.add(AlmanacText.component(Component.translatableWithFallback("jade.floral_warfare.personality", "%s", getPersonality().getDescription())));
            if (hasShiftDown && getTempMorale() > 0)
                almanacTexts.add(AlmanacText.component(Component.translatableWithFallback("jade.floral_warfare.temp_morale", "+%s Temp Morale", getTempMorale()).withStyle(ChatFormatting.YELLOW)).setDropShadow(true));
        }
    }
}
