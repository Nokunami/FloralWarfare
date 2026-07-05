package nokunami.floral_warfare.common.entity.ai.goal.plants;

import nokunami.floral_warfare.common.entity.plants.PlantPose;

import java.util.Arrays;
import java.util.Objects;

public enum SunProducerPriority {
    PLAYER("player"), HEALING("healing"), ACCUMULATE_OR_DONATE_OR_NONE("accumulate");

    final String id;
    SunProducerPriority(String poseId) { id = poseId; }

    public String getId() { return id; }

    public static SunProducerPriority getAsString(String poseId) {
        return Arrays.stream(values()).filter(e -> Objects.equals(e.id, poseId)).findAny().orElse(PLAYER);
    }

//    public static SunProducerPriority create(String name, String poseId) {
//        throw new IllegalStateException("Enum not extended");
//    }
}