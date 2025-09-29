package nokunami.floral_warfare.client.render;

import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.ai.PlantPersonality;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;
import static nokunami.floral_warfare.common.entity.ai.PlantPersonality.*;

public class EmotionUtils {

    public static float calculateMorale(AbstractPlant plant, float value, MoraleEventType type) {
        final PlantPersonality personality = getPlantPersonality(plant);
        float multiplier = 1;
        boolean ex = type == EXTRINSIC;
        if (value > -1) {
            if (plant.getTarget() != null)
                if (personality == COURAGEOUS) multiplier = ex ? 1.5F : 1.15F;

            switch (personality) {
                case CHEERFUL -> multiplier = ex ? 1.5F : multiplier;
//                case DETERMINED -> multiplier = 1.05F;
                case INSECURE -> multiplier = 0.25F;
                case NARCISSISTIC -> multiplier = ex ? 0 : 1.75F;
                case NEUROTIC -> multiplier = 0.8F;
            }
        } else if (value < 0) {
            if (plant.getTarget() != null)
                if (personality == COURAGEOUS) multiplier = ex ? 0 : 0.9F;

            switch (personality) {
//                        case CHEERFUL -> multiplier = 1;
                case DETERMINED -> multiplier = 0.25F;
                case INSECURE -> multiplier = 1.25F;
                case NARCISSISTIC -> multiplier = 0.25F;
                case NEUROTIC -> multiplier = 1.1F;
                case SAGE -> multiplier = 0;
            }
        }
        return value * multiplier;
    }

    public static boolean isFeelingSad(AbstractPlant plant) {
        return plant.getMood(IS_SAD) || plant.getMood(IS_DEPRESSED);
    }

    public static boolean isFeelingHappy(AbstractPlant plant) {
        return plant.getMood(IS_HAPPY) || plant.getMood(IS_VERY_HAPPY);
    }

    public static boolean isMoodOppositeExtremes(AbstractPlant plant) {
        return plant.getMood(IS_VERY_HAPPY) || plant.getMood(IS_DEPRESSED);
    }

    public static boolean isMoodOpposite(AbstractPlant plant) {
        return plant.getMood(IS_HAPPY) || plant.getMood(IS_SAD);
    }

    public static @NotNull PlantPersonality getPlantPersonality(AbstractPlant plant) {
        PlantPersonality personality;
        personality = switch (plant.getPlantPersonalityId()) {
            case 1 -> CHEERFUL;
            case 2 -> COURAGEOUS;
            case 3 -> DETERMINED;
            case 4 -> INSECURE;
            case 5 -> NARCISSISTIC;
            case 6 -> NEUROTIC;
            case 7 -> SAGE;
            default -> MOOD;
        };
        return personality;
    }
}
