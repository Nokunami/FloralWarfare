package nokunami.floral_warfare.common.entity.plants;

import net.minecraftforge.common.IExtensibleEnum;

import java.util.Arrays;
import java.util.Objects;

public enum PlantPose implements IExtensibleEnum {
    SPAWN("spawn"),
    STAND("stand"),
    SIT("sit"),
    UN_SIT("un_sit"),
    SLEEPING("sleeping"),
    SLEEP("sleep"),
    WAKING_UP("waking_up"),
    DYING("dying"),
    REVIVED("revived"),
    HIDING("hiding"),
    UNHIDE("unhide"),
    FUSE("fuse"),
    DE_FUSED("de_fused"),
    TRANSFORMING("transforming"),
    TRANSFORMED("transformed"),
    ;

    final String id;
    PlantPose(String poseId) { id = poseId; }

    public String getId() { return id; }

    public boolean isSit() { return this == SIT || this == UN_SIT; }

    public static PlantPose getAsString(String poseId) {
        return Arrays.stream(values()).filter(e -> Objects.equals(e.id, poseId)).findAny().orElse(STAND);
    }

    public static PlantPose create(String name, String poseId) {
        throw new IllegalStateException("Enum not extended");
    }
}