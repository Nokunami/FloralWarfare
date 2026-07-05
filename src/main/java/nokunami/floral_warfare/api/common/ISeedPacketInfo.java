package nokunami.floral_warfare.api.common;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface ISeedPacketInfo {

    void seedPacketList(Player player, List<Component> textList, ItemStack stack);
}