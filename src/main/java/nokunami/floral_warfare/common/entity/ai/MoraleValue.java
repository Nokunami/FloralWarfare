package nokunami.floral_warfare.common.entity.ai;

import net.minecraftforge.common.IExtensibleEnum;

public enum MoraleValue implements IExtensibleEnum {
    ABSOLUTE_CINEMA(2F),
    VERY_HAPPI(0.5F),
    HAPPI(0.25F),
    SADGE(-0.5F),
    VERY_SADGE(-1),
    DEPRESSION(-2.5F),
    ;

    private final float value;
    MoraleValue(float moraleValue) { value = moraleValue; }
    public float value() { return value; }

    public static MoraleValue create(String id, float moraleValue) {
        throw new IllegalStateException("Enum not extended");
    }
}
