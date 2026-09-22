package nokunami.floral_warfare.common.registries;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.almanac.TestAlmanacEntry;
import nokunami.floral_warfare.common.plantCommands.PlantCommand;
import nokunami.floral_warfare.common.plantCommands.PlantSitCommand;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPlantCommands {

    public static final DeferredRegister<PlantCommand> COMMANDS = DeferredRegister.create(FWRegistries.Keys.PLANT_COMMAND, FWID);

    public static final RegistryObject<PlantCommand> SIT = COMMANDS.register("sit_command", PlantSitCommand::new);

    public static void register(IEventBus eventBus) { COMMANDS.register(eventBus); }
}
