package nokunami.floral_warfare.common.inventory.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.registries.FWMenus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ZenBeaconMenu extends AbstractContainerMenu {
    public final ZenBeaconBlockEntity zenBeacon;
    public final Level level;

    public ZenBeaconMenu(int id, Inventory inventory, FriendlyByteBuf buf) {
        this(id, inventory, inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public ZenBeaconMenu(int id, Inventory inventory, BlockEntity block) {
        super(FWMenus.ZEN_BEACON_MENU.get(), id);
        zenBeacon = (ZenBeaconBlockEntity) block;
        level = inventory.player.level();
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int pIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }
}
