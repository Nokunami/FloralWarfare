package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.common.entity.ai.PlantMoralEventType;

public interface PlantMoralEventHandler {
    void onMoralEventFrom(PlantMoralEventType type, Entity target);
}
