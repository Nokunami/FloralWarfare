package nokunami.floral_warfare.api.event;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.Event;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;

import java.util.List;

public class GatherAlmanacTooltipsEvent extends Event {
    Entity entity;
    Player player;
    AlmanacTexts almanacTexts;

    public GatherAlmanacTooltipsEvent(Entity tooltipsInfoProvider, Player view, AlmanacTexts texts) {
        entity = tooltipsInfoProvider;
        player = view;
        almanacTexts = texts;
    }

    public Entity getEntity() { return entity; }

    public Player getPlayer() { return player; }

    public AlmanacTexts getAlmanacTexts() { return almanacTexts; }

}
