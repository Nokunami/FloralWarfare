package nokunami.floral_warfare.api.common;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.List;

@Deprecated
public interface IAlmanacHoverInfo {

    default void displayInfo(Player player, List<Component> tooltip) { }
}
