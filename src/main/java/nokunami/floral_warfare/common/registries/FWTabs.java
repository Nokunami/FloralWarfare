package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWTabs {
    public static final DeferredRegister<CreativeModeTab> TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FWID);

    public static final RegistryObject<CreativeModeTab> FW_ITEMS_TAB = TAB.register("floral_warfare_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.GARDENING_SHOVEL.get()))
                    .title(Component.translatable("itemGroup.floral_warfare.items"))
                    .displayItems((parameters, output) -> {
                        FWItems.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept);
                        output.accept(FWItems.SEED_PACKET.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> FW_PLANTS_TAB = TAB.register("floral_warfare_plants_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.SUN.get()))
                    .title(Component.translatable("itemGroup.floral_warfare.plants"))
                    .displayItems((parameters, output) ->
                            FWItems.PlantSeedPackets.ITEM.getEntries().stream().map(RegistryObject::get).filter(i -> i != FWItems.SEED_PACKET.get()).forEach(output::accept)
                    ).build());

    public static final RegistryObject<CreativeModeTab> FW_ZOMBIES_TAB = TAB.register("floral_warfare_zombies_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()))
                    .title(Component.translatable("itemGroup.floral_warfare.zombies"))
                    .displayItems((parameters, output) -> FWItems.ZombieItems.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept)).build());

    public static void register(IEventBus eventBus) {
        TAB.register(eventBus);
    }
}
