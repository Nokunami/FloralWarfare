package nokunami.floral_warfare.common.registries;

import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;
import nokunami.floral_warfare.common.inventory.menu.ZenBeaconMenu;

import java.awt.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, FWID);

    public static final RegistryObject<MenuType<ZenBeaconMenu>> ZEN_BEACON_MENU = MENUS.register("zen_beacon_menu",
            () -> IForgeMenuType.create(ZenBeaconMenu::new));

    public static void register(IEventBus eventBus) { MENUS.register(eventBus); }
}
