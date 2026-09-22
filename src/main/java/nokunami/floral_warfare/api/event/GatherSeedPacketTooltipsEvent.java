package nokunami.floral_warfare.api.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.Event;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;

public class GatherSeedPacketTooltipsEvent extends Event {
    Entity entity;
    Player player;
    AlmanacTexts almanacTexts;
    ItemStack packetStack;

    public GatherSeedPacketTooltipsEvent(Entity tooltipsInfoProvider, Player view, AlmanacTexts texts, ItemStack stack) {
        entity = tooltipsInfoProvider;
        player = view;
        almanacTexts = texts;
        packetStack = stack;
    }

    public Entity getEntity() { return entity; }

    public Player getPlayer() { return player; }

    public AlmanacTexts getAlmanacTexts() { return almanacTexts; }

    public ItemStack getPacketStack() { return packetStack; }

}
