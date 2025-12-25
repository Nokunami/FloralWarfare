package nokunami.floral_warfare.common.entity.ai;

public enum PlantSleepingState {
    START_SLEEP,
    IS_SLEEPING,
    AWAKE,
    UNABLE_TO_SLEEP // is either caffeinated or has more than 1 solar bank (sun producing plants)
}