package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.ids.InteractionIds;

public interface IUpgradePlant {

    default void getDataFromUpgradePacket(AbstractPlant plant) { }

    default boolean extraUpgradeConditions(Player player, AbstractPlant plant) { return true; }

    default void upgradeFailedMsg(Player player, int i) {
        player.displayClientMessage(Component.translatableWithFallback(
                        InteractionIds.upgradePlant,
                        "%s needs to be planted on %s",
                        getUpgradedPlant().getDescription(),
                        getPreUpgradePlant().getDescription()).withStyle(ChatFormatting.RED),
                true);
    }

    EntityType<?> getPreUpgradePlant();

    EntityType<?> getUpgradedPlant();
}
