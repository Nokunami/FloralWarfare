package nokunami.floral_warfare.common.entity.ai;

public interface PlantMoralEventType {
    PlantMoralEventType ZOMBIE_DEFEATED = register("zombie_defeated");
    PlantMoralEventType ENEMY_DEFEATED = register("enemy_defeated");
    PlantMoralEventType PLANT_HURT = register("plant_hurt");
    PlantMoralEventType PLANT_KILLED = register("plant_killed");
    PlantMoralEventType PLANT_GROW = register("plant_grow");
    PlantMoralEventType PLANT_GROWTH = register("plant_growth");
    PlantMoralEventType PET = register("pet");

    static PlantMoralEventType register(final String pKey) {
        return new PlantMoralEventType() {
            public String toString() {
                return pKey;
            }
        };
    }
}