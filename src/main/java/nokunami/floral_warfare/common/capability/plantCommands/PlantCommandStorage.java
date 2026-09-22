package nokunami.floral_warfare.common.capability.plantCommands;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.common.plantCommands.PlantCommand;
import nokunami.floral_warfare.common.plantCommands.PlantSitCommand;

import java.util.ArrayList;
import java.util.List;

public class PlantCommandStorage {
    private final List<PlantCommand> commands = new ArrayList<>();
    private int selected;

    public PlantCommandStorage() { commands.add(new PlantSitCommand()); }

    public static PlantCommandStorage instance(Entity entity) {
        var cap = entity.getCapability(PlantCommandStorageCap.CAP);
        var opt = cap.resolve();
        if (cap.isPresent()) return opt.orElseGet(PlantCommandStorage::new);
        return new PlantCommandStorage();
    }

    public List<PlantCommand> getCommands() { return commands; }
    public PlantCommand getSelected() { return commands.get(Mth.clamp(selected, 0, commands.size())); }

    public void save(CompoundTag tag) {
        var list = new ListTag();
        commands.forEach(plantCommand -> {
            var commandTag = new CompoundTag();
            plantCommand.save(commandTag);
            list.add(commandTag);
        });
        tag.put("Commands", list);
        tag.putInt("Selected", selected);
    }
    public void load(CompoundTag tag) {
        var list = tag.get("Commands");
        if (list != null) {
            ((ListTag) list).forEach(tagInList -> PlantCommand.addToList(commands, tagInList));
        }
        selected = tag.getInt("Selected");
    }
}