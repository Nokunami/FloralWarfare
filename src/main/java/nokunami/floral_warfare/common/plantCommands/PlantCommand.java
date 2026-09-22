package nokunami.floral_warfare.common.plantCommands;

import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWRegistries;

import javax.annotation.Nullable;
import java.util.List;

public class PlantCommand {
    String id;

    public PlantCommand() { }

    public void onUse(Level level, Player player, InteractionHand hand, ItemStack stack) { }

    @Nullable
    public ResourceLocation getKey() { return FWRegistries.plantCommands().getKey(this); }
    public String getOrCreateDescriptionId() { return id != null ? id : Util.makeDescriptionId("raid_group", FWRegistries.plantCommands().getKey(this)); }
    public Component getDescription() { return Component.translatable(getOrCreateDescriptionId()); }

    public void save(CompoundTag tag) {
        if (getKey() != null)
            tag.putString("Id", getKey().toString());
    }
    public void load(CompoundTag tag) { }

    public static void addToList(List<PlantCommand> commands, Tag tag) {
//        CompoundTag o = (CompoundTag) tagInList;
        var id = ((CompoundTag) tag).getString("Id");
//        var id = tag.getString("Id");
        var command = FWRegistries.plantCommands().getValue(ResourceLocation.parse(id));
        if (command != null) {
            command.load((CompoundTag) tag);
            commands.add(command);
        }
    }
}