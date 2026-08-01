package nokunami.floral_warfare.common.network.syncher;

import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingState;
import nokunami.floral_warfare.common.entity.ai.goal.plants.SunProducerPriority;
import nokunami.floral_warfare.common.entity.plants.PlantPose;

public class FWEntityDataSerializers {
    public static final EntityDataSerializer<PlantSleepingState> SLEEPING_STATE = EntityDataSerializer.simpleEnum(PlantSleepingState.class);
    public static final EntityDataSerializer<PlantPose> PLANT_POSE = EntityDataSerializer.simpleEnum(PlantPose.class);
    public static final EntityDataSerializer<SunProducerPriority> SUN_PRIORITY = EntityDataSerializer.simpleEnum(SunProducerPriority.class);
    public static final EntityDataSerializer<ActionState> ACTION_STATE = EntityDataSerializer.simpleEnum(ActionState.class);

    static {
        EntityDataSerializers.registerSerializer(SLEEPING_STATE);
        EntityDataSerializers.registerSerializer(PLANT_POSE);
        EntityDataSerializers.registerSerializer(SUN_PRIORITY);
        EntityDataSerializers.registerSerializer(ACTION_STATE);
    }
}
