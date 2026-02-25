package nokunami.floral_warfare.common.gardenOps.raidGroup;

import net.minecraft.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.registries.FWGardenRaiders;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

import static nokunami.floral_warfare.common.registries.FWCustomRegistries.GARDEN_RAID_ENTRY_KEY;

public class RaidGroup {
    private final List<RaidGroup> list = new ArrayList<>();
    private final List<AbstractRaiderInstance> raidGroups = new ArrayList<>();
    String id;
    private int waveAmount;
    private final Item flag;

    public RaidGroup() {
        this(FWItems.ZombieItems.BRAIN_FLAG);
    }
    public RaidGroup(Supplier<Item> flagItem) {
        list.add(this);
        flag = flagItem.get();
    }

    public RaidGroup add(AbstractRaiderInstance instance) {
        raidGroups.add(instance);
        return this;
    }

    public List<RaidGroup> getRaidGroups() {
        return list;
    }

    public List<AbstractRaiderInstance> getEntries() {
        return raidGroups;
    }

    public String getOrCreateDescriptionId() {
        if (this.id == null) {
            this.id = Util.makeDescriptionId("raid_group", RegistryManager.ACTIVE.getRegistry(GARDEN_RAID_ENTRY_KEY).getKey(this));
        }
        return this.id;
    }

    public static RaidGroup getGroupById(String string) {
        var i = RegistryManager.ACTIVE.getRegistry(GARDEN_RAID_ENTRY_KEY).getEntries();
        var e = i.stream().filter(p -> Objects.equals(p.getValue().getOrCreateDescriptionId(), string)).findAny();
        if (e.isPresent()) return e.get().getValue();
        return FWGardenRaiders.TEST.get();
    }

    public ItemStack getFlagItem() {
        return new ItemStack(flag);
    }
}
