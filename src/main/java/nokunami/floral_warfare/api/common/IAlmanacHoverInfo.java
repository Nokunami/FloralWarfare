package nokunami.floral_warfare.api.common;

import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;

import java.util.List;

public interface IAlmanacHoverInfo {

    void displayInfo(Player player, List<AlmanacText> textList);
}
