package nokunami.floral_warfare.common.network.syncher;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingState;

public class FWEntityDataSerializers {
    public static final EntityDataSerializer<PlantSleepingState> SLEEPING_STATE = EntityDataSerializer.simpleEnum(PlantSleepingState.class);

    static {
        EntityDataSerializers.registerSerializer(SLEEPING_STATE);
    }
}
