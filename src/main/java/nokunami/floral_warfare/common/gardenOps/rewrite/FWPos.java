package nokunami.floral_warfare.common.gardenOps.rewrite;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class FWPos extends Vec3 {
    Vec3 pos;

    public FWPos(Vec3 vec3) { this(vec3.x, vec3.y, vec3.z); }
    public FWPos(double x, double y, double z) { super(x, y, z); }
    public FWPos(CompoundTag tag) { super(tag.getDouble("PosX"), tag.getDouble("PosY"), tag.getDouble("PosZ")); }

    public BlockPos blockPos() { return new BlockPos((int) pos.x(), (int) pos.y(), (int) pos.z()); }

    public BlockPos getRandomPos(RandomSource random, int scale) {
        int x = (int) (pos.x() + random.nextIntBetweenInclusive(-scale, scale));
        int y = (int) pos.x();
        int z = (int) (pos.z() + random.nextIntBetweenInclusive(-scale, scale));
        return new BlockPos(x, y, z);
    }

    public CompoundTag saveAsTag() {
        var tag = new CompoundTag();
        tag.putDouble("PosX", x);
        tag.putDouble("PosY", y);
        tag.putDouble("PosZ", z);
        return tag;
    }

    public FWPos loadFromTag(CompoundTag tag) {
        return new FWPos(tag.getDouble("PosX"), tag.getDouble("PosY"), tag.getDouble("PosZ"));
    }
}
