package nokunami.floral_warfare.common.gardenOps.raidGroup;

import net.minecraft.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryManager;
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
    private int waveAmount = 5;
    private final Supplier<Item> flag;
    private int baseBudget;
    private double raidBudgetMultiplier = 2;
    private double bonusRaidBudget = 1;

    public static final RaidGroup FALLBACK = new RaidGroup()
            .add(DefaultRaiderInstances.BROWNCOAT)
            .add(DefaultRaiderInstances.CONEHEAD)
            .add(DefaultRaiderInstances.BUCKETHEAD);

    public RaidGroup() {
        this(FWItems.ZombieItems.BRAIN_FLAG);
    }
    public RaidGroup(Supplier<Item> flagItem) {
        this(flagItem, 5, 20);
    }
    public RaidGroup(Supplier<Item> flagItem, int waves, int budget) {
        this(flagItem, waves, budget, 2, 3);
    }
    public RaidGroup(Supplier<Item> flagItem, int waves, int budget, double budgetRaidLevelMultiplier, double bonusBudget) {
        list.add(this);
        waveAmount = waves;
        flag = flagItem;
        baseBudget = budget;
        this.raidBudgetMultiplier = budgetRaidLevelMultiplier;
        bonusRaidBudget = bonusBudget;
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
        if (id == null) {
            id = Util.makeDescriptionId("raid_group", RegistryManager.ACTIVE.getRegistry(GARDEN_RAID_ENTRY_KEY).getKey(this));
        }
        return id;
    }

    public static RaidGroup getGroupById(String string) {
        var i = RegistryManager.ACTIVE.getRegistry(GARDEN_RAID_ENTRY_KEY).getEntries();
        var e = i.stream().filter(p -> Objects.equals(p.getValue().getOrCreateDescriptionId(), string)).findAny();
        if (e.isPresent()) return e.get().getValue();
        return FALLBACK;
    }

    public int getWaveAmount() { return waveAmount; }
    public ItemStack getFlagItem() { return new ItemStack(flag.get()); }
    public int getBaseBudget() { return baseBudget; }
    public double getRaidBudgetMultiplier() { return raidBudgetMultiplier; }
    public double getBonusRaidBudget() { return bonusRaidBudget; }
}
