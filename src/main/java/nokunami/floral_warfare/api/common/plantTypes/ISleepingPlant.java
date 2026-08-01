package nokunami.floral_warfare.api.common.plantTypes;

public interface ISleepingPlant {

    boolean isPlantSleeping();
    void setPlantSleeping(boolean sleep);

    /**
     * Returns whether entity should start sleep goal
     * */
    boolean sleepingConditions();

    default void onSleepStart() { setPlantSleeping(true); }
    default void onSleepStop() { setPlantSleeping(false); }
}
