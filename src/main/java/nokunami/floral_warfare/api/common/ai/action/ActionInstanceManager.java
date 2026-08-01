package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.HashMap;
import java.util.Map;

public class ActionInstanceManager {
    Map<String, ActionInstance> cooldownMap = new HashMap<>();

    public void add(AbstractAction<?> action) { cooldownMap.put(action.getId(), new ActionInstance(action.getProperties())); }
    public void add(String id, int cooldown, int state) { cooldownMap.put(id, new ActionInstance(cooldown, state)); }

    public void setState(AbstractAction<?> action) { setState(action.getId(), action.getProperties().shouldTickPost() ? 2 : 3); }
    public void setState(String id, int i) { cooldownMap.replace(id, cooldownMap.get(id).setState(i)); }

    public void setTicking(AbstractAction<?> action) {
        var cInst = get(action);
        if (cInst != null) cooldownMap.replace(action.getId(), cInst.setTicking(action.getProperties().alwaysTick()));
    }

    public void replace(String id, ActionInstance cooldown) { cooldownMap.replace(id, cooldown); }

    public boolean isOnCooldown(AbstractAction<?> action) { return cooldownMap.containsKey(action.getId()); }
    public boolean hasCooldowns() { return !cooldownMap.isEmpty(); }

    public ActionInstance get(AbstractAction<?> action) { return get(action.getId()); }
    public ActionInstance get(String id) { return cooldownMap.get(id); }

    public void tick(double actionSpeed) {
        var list = cooldownMap.entrySet().stream().filter((cooldown -> cooldown.getValue().isTicking((int) actionSpeed))).toList();
        list.forEach(cooldowns -> cooldownMap.remove(cooldowns.getKey()));
    }

    public void save(CompoundTag tag) {
        if (hasCooldowns()) {
            var listTag = new ListTag();
            cooldownMap.forEach((id, cooldown) -> {
                CompoundTag cooldownTag = new CompoundTag();
                if (cooldown.getTick() > 0) {
                    cooldownTag.putString("id", id);
                    cooldown.save(cooldownTag);
                }
                listTag.add(cooldownTag);
            });
            tag.put("ActionInstance", listTag);
        }
    }

    public void load(CompoundTag tag) {
        var listTag = (ListTag) tag.get("ActionInstance");
        if (listTag != null) {
            listTag.forEach(tagInList -> {
                CompoundTag cooldownTag = (CompoundTag) tagInList;
                String id = cooldownTag.getString("id");
                cooldownMap.put(id, ActionInstance.load(cooldownTag));
            });
        }
    }

    public String toString() {
        var tag = new CompoundTag();
        var listTag = new ListTag();
        if (hasCooldowns()) {
            cooldownMap.forEach((id, cooldown) -> {
                CompoundTag cooldownTag = new CompoundTag();
                if (cooldown.getTick() > 0) {
                    cooldownTag.putString("id", id);
                    cooldown.save(cooldownTag);
                }
                listTag.add(cooldownTag);
            });
            tag.put("ActionInstance", listTag);
        }
        var list = tag.get("ActionInstance");
        return list != null ? list.toString() : "meh";
    }
}
