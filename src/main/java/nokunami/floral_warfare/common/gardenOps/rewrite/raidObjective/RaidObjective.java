package nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective;

import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;
import nokunami.floral_warfare.common.registries.FWRegistries;

import javax.annotation.Nullable;
import java.util.List;

public class RaidObjective {
    String id;
    @Nullable BlockPos pos;

    @Nullable public BlockPos getPos() { return pos; }
    
    public void save(CompoundTag tag) {
//        if (getKey() != null)
//            tag.putString("ObjectiveId", getKey().toString());
        if (pos != null) {
            tag.putInt("ObjectivePosX", pos.getX());
            tag.putInt("ObjectivePosY", pos.getY());
            tag.putInt("ObjectivePosZ", pos.getZ());
        }
    }
    
    public void load(CompoundTag tag) {
        if (tag.contains("ObjectivePosX", 99) && tag.contains("ObjectivePosY", 99) && tag.contains("ObjectivePosZ", 99)) {
            pos = new BlockPos(tag.getInt("ObjectivePosX"), tag.getInt("ObjectivePosY"), tag.getInt("ObjectivePosZ"));
        }
    }

    public void tick(FWRaid raid) {
    }

//    @Nullable public ResourceLocation getKey() { return FWRegistries.raidObjective().getKey(this); }

//    public String getOrCreateDescriptionId() { return id != null ? id : Util.makeDescriptionId("raid_group", FWRegistries.raidObjective().getKey(this)); }

//    public Component getDescription() { return Component.translatable(getOrCreateDescriptionId()); }

    public static void save(List<RaidObjective> objectives, CompoundTag tag) {
//        if (objectives != null && !objectives.isEmpty()) {
//            var objectiveTags = new ListTag();
//            objectives.forEach(o -> {
//                CompoundTag tagInList = new CompoundTag();
//                o.save(tagInList);
//                objectiveTags.add(tagInList);
//            });
//            tag.put("RaidObjective", objectiveTags);
//        }
    }
    public static void load(List<RaidObjective> objectives, CompoundTag tag) {
//        var objectiveTags = (ListTag) tag.get("RaidObjective");
//        if (objectiveTags != null) {
//            objectiveTags.forEach(tagInList -> {
//                CompoundTag o = (CompoundTag) tagInList;
//                var id = ((CompoundTag) tagInList).getString("ObjectiveId");
//                var objective = FWRegistries.raidObjective().getValue(ResourceLocation.parse(id));
//                if (objective != null) {
//                    objective.load(o);
//                    objectives.add(objective);
//                }
//            });
//        }
    }
}