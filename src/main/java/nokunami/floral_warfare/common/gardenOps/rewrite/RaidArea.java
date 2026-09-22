package nokunami.floral_warfare.common.gardenOps.rewrite;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;

public class RaidArea {
    private FWPos centralSpawnPos;
    private boolean resetSpawnPos;
    private final List<FWPos> spawnPosList = new ArrayList<>(); // used for special dungeons
    private FWPos center; // center of raid event
    private AABB aabb;

    public void save(CompoundTag tag) {
        if (getCentralSpawnPos() != null) tag.put("CentralSpawnPos", getCentralSpawnPos().saveAsTag());
        tag.putBoolean("ResetSpawnPos", resetSpawnPos());
        saveSpawnPosList(tag);
        if (getCenter() != null) tag.put("Center", getCenter().saveAsTag());
        saveBoundingBox(tag);
    }
    public void load(CompoundTag tag) {
        if (tag.contains("CentralSpawnPos"))
            setCentralSpawnPos(new FWPos(tag.getCompound("CentralSpawnPos")));
        setResetSpawnPos(tag.getBoolean("ResetSpawnPos"));
        loadSpawnPosList(tag);
        if (tag.contains("Center")) setCenter(new FWPos(tag.getCompound("Center")));
        loadBoundingBox(tag);
    }

    private void saveSpawnPosList(CompoundTag tag) {
        var list = new ListTag();
        if (!spawnPosList.isEmpty()) {
            spawnPosList.forEach(pos -> list.add(pos.saveAsTag()));
            tag.put("SpawnPosList", list);
        }
    }
    private void loadSpawnPosList(CompoundTag tag) {
        var list = tag.get("SpawnPosList");
        if (list != null) {
            ((ListTag) list).forEach(tagList -> getSpawnPosList().add(new FWPos((CompoundTag) tagList)));
        }
    }
    private void saveBoundingBox(CompoundTag tag) {
        if (getBoundingBox() != null) {
            var bb = new CompoundTag();
            bb.putDouble("minX", getBoundingBox().minX);
            bb.putDouble("minY", getBoundingBox().minY);
            bb.putDouble("minZ", getBoundingBox().minZ);
            bb.putDouble("maxX", getBoundingBox().maxX);
            bb.putDouble("maxY", getBoundingBox().maxY);
            bb.putDouble("maxZ", getBoundingBox().maxZ);
            tag.put("BoundingBox", bb);
        }
    }
    private void loadBoundingBox(CompoundTag tag) {
        var bb = tag.get("BoundingBox");
        if (bb != null) {
            var bb1 = (CompoundTag) bb;
            setBoundingBox(new AABB(
                    bb1.getDouble("minX"),
                    bb1.getDouble("minY"),
                    bb1.getDouble("minZ"),
                    bb1.getDouble("maxX"),
                    bb1.getDouble("maxY"),
                    bb1.getDouble("maxZ")
            ));
        }
    }

    public FWPos getCentralSpawnPos() { return centralSpawnPos; }
    public void setCentralSpawnPos(FWPos pos) { centralSpawnPos = pos; }

    public boolean resetSpawnPos() { return resetSpawnPos; }
    public void setResetSpawnPos(boolean reset) { resetSpawnPos = reset; }

    public List<FWPos> getSpawnPosList() { return spawnPosList; }

    public FWPos getCenter() { return center; }
    public void setCenter(FWPos pos) { center = pos; }

    public AABB getBoundingBox() { return aabb; }
    public void setBoundingBox(AABB newAabb) { aabb = newAabb; }
}