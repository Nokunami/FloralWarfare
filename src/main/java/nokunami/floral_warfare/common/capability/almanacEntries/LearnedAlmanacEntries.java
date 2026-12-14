package nokunami.floral_warfare.common.capability.almanacEntries;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.almanac.AlmanacHelper;

import java.util.HashSet;
import java.util.Set;

public class LearnedAlmanacEntries {
    private static final String LEARNED_ENTRIES = "learned_entries";

    public final Set<ResourceLocation> unlockedEntries = new HashSet<>();

    public void unlockEntry(AbstractAlmanacEntry entry) {
//        unlockedEntries.add(entry.getDescriptionId());
    }

    public void save(CompoundTag tag) {
        if (!unlockedEntries.isEmpty()) {
            ListTag listTag = new ListTag();
            for (ResourceLocation resourceLocation : unlockedEntries) {
                listTag.add(StringTag.valueOf(resourceLocation.toString()));
            }
            tag.put(LEARNED_ENTRIES, listTag);
        }
    }

    public void load(CompoundTag tag) {
        ListTag learnedTag = (ListTag) tag.get(LEARNED_ENTRIES);
        if (learnedTag != null && !learnedTag.isEmpty()) {
            for (Tag tagInList : learnedTag) {
                if (tagInList instanceof StringTag stringTag) {
                    ResourceLocation location = ResourceLocation.parse(stringTag.getAsString());
//                    if (AlmanacHelper.getEntry(location) != null) {
//                        unlockedEntries.add(location);
//                    }
                }
            }
        }
    }
}