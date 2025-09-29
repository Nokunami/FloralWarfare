package nokunami.floral_warfare.common.network.syncher;

import net.minecraft.network.syncher.EntityDataSerializer;
import nokunami.floral_warfare.common.entity.ai.PlantPersonality;

public class FWEntityDataSerializers {
    public static final EntityDataSerializer<PlantPersonality> PLANT_PERSONALITY = EntityDataSerializer.simpleEnum(PlantPersonality.class);;
}
