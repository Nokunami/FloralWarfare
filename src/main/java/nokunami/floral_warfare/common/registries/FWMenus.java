package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.inventory.menu.ZenBeaconMenu;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(BuiltInRegistries.MENU, FWID);

    public static final DeferredHolder<MenuType<?>, MenuType<ZenBeaconMenu>> ZEN_BEACON_MENU = MENUS.register("zen_beacon_menu",
            () -> IMenuTypeExtension.create(ZenBeaconMenu::new));

    public static void register(IEventBus eventBus) { MENUS.register(eventBus); }
}
