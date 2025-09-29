package nokunami.floral_warfare.common.entity.ai;

public enum PlantMood {
    IS_MOOD("is_mood", 0),
    IS_HAPPY("is_happy", 1),
    IS_VERY_HAPPY("is_very_happy", 2),
    IS_SAD("is_sad", -1),
    IS_DEPRESSED("is_depressed", -2);

    private final String name;
    private final int value;

    PlantMood(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String string() {
        return name;
    }
    public int value() {
        return value;
    }
}
