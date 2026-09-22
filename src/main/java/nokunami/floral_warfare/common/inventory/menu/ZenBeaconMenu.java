package nokunami.floral_warfare.common.inventory.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWMenus;
import org.jetbrains.annotations.NotNull;

public class ZenBeaconMenu extends AbstractContainerMenu {
    private final ContainerData container;
    public final ZenBeaconBlockEntity zenBeacon;
    public final Level level;

    public ZenBeaconMenu(int id, Inventory inventory, FriendlyByteBuf buf) {
        this(id, inventory, new SimpleContainerData(0), inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public ZenBeaconMenu(int id, Inventory inventory, ContainerData containerData, BlockEntity block) {
        super(FWMenus.ZEN_BEACON_MENU.get(), id);
        zenBeacon = (ZenBeaconBlockEntity) block;
        level = inventory.player.level();
        container = containerData;
    }

    @Override public @NotNull ItemStack quickMoveStack(@NotNull Player player, int pIndex) { return null; }

    @Override public boolean stillValid(@NotNull Player player) {
        return stillValid(ContainerLevelAccess.create(level, zenBeacon.getBlockPos()), player, FWBlocks.ZEN_BEACON.get());
    }
}