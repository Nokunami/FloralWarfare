package nokunami.floral_warfare.common.registries;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.critereon.PlayerTrigger;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.advancements.critereon.PacketedPlantTrigger;
import nokunami.floral_warfare.common.advancements.critereon.TamePlantTrigger;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWCriteriaTriggers {
    public static TamePlantTrigger TAME_PLANT = new TamePlantTrigger();
    public static PacketedPlantTrigger PACKET_PLANT = new PacketedPlantTrigger();
    public static PlayerTrigger Z_SIGNAL = new PlayerTrigger(FloralWarfare.fwId("z_signal"));

    public static void register() {
        CriteriaTriggers.register(TAME_PLANT);
    }
}
