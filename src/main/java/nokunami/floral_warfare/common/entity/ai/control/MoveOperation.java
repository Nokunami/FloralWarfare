package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraftforge.common.IExtensibleEnum;

public enum MoveOperation implements IExtensibleEnum {
    WAIT,
    MOVE_TO,
    STRAFE,
    JUMPING;

    public static MoveOperation create(String id) {
        throw new IllegalStateException("Enum not extended");
    }
}
