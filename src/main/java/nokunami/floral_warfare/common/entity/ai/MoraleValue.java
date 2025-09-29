package nokunami.floral_warfare.common.entity.ai;

public enum MoraleValue {
    ABSOLUTE_CINEMA(15),
    VERY_HAPPI(5),
    HAPPI(1),
    SADGE(-1),
    VERY_SADGE(-5),
    DEPRESSION(-15),
    ;

    private final float value;

    MoraleValue(float value) {
        this.value = value;
    }

    public float value() {
        return value;
    }
}
