package nokunami.floral_warfare.api.common;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

@Deprecated
public interface ISeedPacketInfo {

    default void seedPacketList(Player player, List<Component> textList, ItemStack stack) { }
}