package nokunami.floral_warfare.common.entity.ai;

public enum PlantEmotion {
    MOOD("mood", 0),
    ANGER("anger", 3),
    AWE("awe", 3),
    CALM("calm", 1),
    DISAPPOINTMENT("disappointment", 2),
    DISGUST("disgust", -1),
    EMBARRASSMENT("embarrassment", -1),
    ENVY("envy", -1),
    EXCITEMENT("excitement", -1),
    FEAR("fear", -2),
    HAPPY("happy", 1),
    JOY("disgust", -1),
    SAD("sad", 2),
    SHAME("disgust", -1),
    ;

    private final String name;
    private final int value;

    PlantEmotion(String name, int value) {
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
