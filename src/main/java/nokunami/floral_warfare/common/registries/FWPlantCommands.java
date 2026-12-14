package nokunami.floral_warfare.common.registries;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.plantCommands.PlantCommand;
import nokunami.floral_warfare.common.plantCommands.PlantSitCommand;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPlantCommands {

    public static final DeferredRegister<PlantCommand> COMMANDS = DeferredRegister.create(FWRegistries.Keys.PLANT_COMMAND, FWID);

    public static final DeferredHolder<PlantCommand, PlantCommand> SIT = COMMANDS.register("sit_command", PlantSitCommand::new);

    public static void register(IEventBus eventBus) { COMMANDS.register(eventBus); }
}
