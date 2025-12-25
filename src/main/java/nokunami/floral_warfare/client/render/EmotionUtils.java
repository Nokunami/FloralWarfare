package nokunami.floral_warfare.client.render;

import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.PlantPersonality;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;
import static nokunami.floral_warfare.common.entity.ai.PlantPersonality.*;

public class EmotionUtils {

//    public static float calculateMorale(AbstractPlant plant, float value, MoraleEventType type) {
//        final PlantPersonality personality = getPlantPersonality(plant);
//        float multiplier = 1;
//        boolean ex = type == EXTRINSIC;
//        if (value > -1) {
//            if (plant.getTarget() != null)
//                if (personality == COURAGEOUS) multiplier = ex ? 1.5F : 1.15F;
//
//            switch (personality) {
//                case CHEERFUL -> multiplier = ex ? 1.5F : multiplier;
////                case DETERMINED -> multiplier = 1.05F;
//                case INSECURE -> multiplier = 0.25F;
//                case NARCISSISTIC -> multiplier = ex ? 0 : 1.75F;
//                case NEUROTIC -> multiplier = 0.8F;
//            }
//        } else if (value < 0) {
//            if (plant.getTarget() != null)
//                if (personality == COURAGEOUS) multiplier = ex ? 0 : 0.9F;
//
//            switch (personality) {
////                        case CHEERFUL -> multiplier = 1;
//                case DETERMINED -> multiplier = 0.25F;
//                case INSECURE -> multiplier = 1.25F;
//                case NARCISSISTIC -> multiplier = 0.25F;
//                case NEUROTIC -> multiplier = 1.1F;
//                case SAGE -> multiplier = 0;
//            }
//        }
//        return value * multiplier;
//    }

    public static float calculateMorale1(BasePlant plant, float value, MoraleEventType type) {
        double multiplier = 1;
        boolean ex = type == EXTRINSIC;
        if (value > -1) {
            if (plant.getTarget() != null && combatPersonality(plant, false))
                multiplier = ex ? plant.getRawPersonality().getPosCombatE() : plant.getRawPersonality().getPosCombatI();
            else multiplier = ex ? plant.getRawPersonality().getPosE() : plant.getRawPersonality().getPosI();
        } else if (value < 0) {
            if (plant.getTarget() != null && combatPersonality(plant, true))
                multiplier = ex ? plant.getRawPersonality().getNegCombatE() : plant.getRawPersonality().getNegCombatI();
            else multiplier = ex ? plant.getRawPersonality().getNegE() : plant.getRawPersonality().getNegI();
        }
        return (float) (value * multiplier + plant.getRawPersonality().additionalConditions(plant));
    }

    public static boolean combatPersonality(BasePlant plant, boolean negative) {
        return !negative ? (plant.getRawPersonality().getPosCombatI() != 1 || plant.getRawPersonality().getPosCombatE() != 1) :
                (plant.getRawPersonality().getNegCombatI() != 1 || plant.getRawPersonality().getNegCombatE() != 1);
    }

    public static boolean isFeelingSad(BasePlant plant) {
        return plant.getMood(IS_SAD) || plant.getMood(IS_DEPRESSED);
    }

    public static boolean isFeelingHappy(BasePlant plant) {
        return plant.getMood(IS_HAPPY) || plant.getMood(IS_VERY_HAPPY);
    }

    public static boolean isMoodOppositeExtremes(BasePlant plant) {
        return plant.getMood(IS_VERY_HAPPY) || plant.getMood(IS_DEPRESSED);
    }

    public static boolean isMoodOpposite(BasePlant plant) {
        return plant.getMood(IS_HAPPY) || plant.getMood(IS_SAD);
    }

//    public static @NotNull PlantPersonality getPlantPersonality(AbstractPlant plant) {
//        PlantPersonality personality;
//        personality = switch (plant.getPlantPersonalityId()) {
//            case 1 -> CHEERFUL;
//            case 2 -> COURAGEOUS;
//            case 3 -> DETERMINED;
//            case 4 -> INSECURE;
//            case 5 -> NARCISSISTIC;
//            case 6 -> NEUROTIC;
//            case 7 -> SAGE;
//            default -> MOOD;
//        };
//        return personality;
//    }

    public static @NotNull PlantPersonality getPlantPersonality(int personality) {
        return switch (personality) {
            case 1 -> CHEERFUL;
            case 2 -> COURAGEOUS;
            case 3 -> DETERMINED;
            case 4 -> INSECURE;
            case 5 -> NARCISSISTIC;
            case 6 -> NEUROTIC;
            case 7 -> SAGE;
            default -> MOOD;
        };
    }

    public static boolean moodInteraction(BasePlant plant) {
        int random = plant.getRandom().nextIntBetweenInclusive(0, 10);
        if (plant.getMood(PlantMood.IS_DEPRESSED)) return false;
        else if (plant.getMood(PlantMood.IS_SAD)) return plant.getRandom().nextBoolean();

        return true;
    }

    public static boolean personalityInteraction(BasePlant plant) {
//        int random = plant.getRandom().nextIntBetweenInclusive(0, 10);
//        if (plant.getPlantPersonality(PlantPersonality.NARCISSISTIC.id())) {
//            int i = Math.max(0, Math.min(random, 3));
//            return i == 0;
//        } else if (plant.getPlantPersonality(PlantPersonality.INSECURE.id()) || plant.getPlantPersonality(PlantPersonality.NEUROTIC.id())) {
//            int i = Math.max(0, Math.min(random, 1));
//            return i == 0;
//        }
        return true;
    }
}
