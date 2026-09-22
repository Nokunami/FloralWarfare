package nokunami.floral_warfare.common.gardenOps.rewrite;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;
import nokunami.floral_warfare.common.registries.FWRegistries;

import java.util.List;

public class RaidReward {
    // smth smth

    public void save(CompoundTag tag) {
    }

    public void load(CompoundTag tag) {
    }

    public static void save(List<RaidReward> rewards, CompoundTag tag) {
        if (rewards != null && !rewards.isEmpty()) {
            var objectiveTags = new ListTag();
            rewards.forEach(o -> {
                CompoundTag tagInList = new CompoundTag();
                o.save(tagInList);
                objectiveTags.add(tagInList);
            });
            tag.put("RaidObjective", objectiveTags);
        }
    }
    public static void load(List<RaidReward> rewards, CompoundTag tag) {
        var objectiveTags = (ListTag) tag.get("RaidObjective");
        if (objectiveTags != null) {
            objectiveTags.forEach(tagInList -> {
                CompoundTag o = (CompoundTag) tagInList;
                var id = ((CompoundTag) tagInList).getString("ObjectiveId");
                var reward = FWRegistries.raidReward().getValue(ResourceLocation.parse(id));
                if (reward != null) {
                    reward.load(o);
                    rewards.add(reward);
                }
            });
        }
    }
}