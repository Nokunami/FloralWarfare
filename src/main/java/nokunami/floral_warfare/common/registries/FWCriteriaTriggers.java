package nokunami.floral_warfare.common.registries;

import net.minecraft.advancements.CriteriaTriggers;
import nokunami.floral_warfare.common.advancements.critereon.PacketedPlantTrigger;
import nokunami.floral_warfare.common.advancements.critereon.TamePlantTrigger;

public class FWCriteriaTriggers {
    public static TamePlantTrigger TAME_PLANT = new TamePlantTrigger();
    public static PacketedPlantTrigger PACKET_PLANT = new PacketedPlantTrigger();

    public static void register() {
        CriteriaTriggers.register(TAME_PLANT);
    }
}
