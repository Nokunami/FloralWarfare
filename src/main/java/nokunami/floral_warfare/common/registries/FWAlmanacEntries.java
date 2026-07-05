package nokunami.floral_warfare.common.registries;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.almanac.TestAlmanacEntry;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWAlmanacEntries {

    public static final DeferredRegister<AbstractAlmanacEntry> ENTRIES = DeferredRegister.create(FWCustomRegistries.ALMANAC_ENTRY_KEY, FWID);

    public static final RegistryObject<AbstractAlmanacEntry> TEST_SUNFLOWER = ENTRIES.register("test_sunflower", TestAlmanacEntry::new);

    public static void register(IEventBus eventBus) {
        ENTRIES.register(eventBus);
    }
}
