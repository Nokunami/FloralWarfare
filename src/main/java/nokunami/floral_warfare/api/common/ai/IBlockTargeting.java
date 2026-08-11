package nokunami.floral_warfare.api.common.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.block.IAttackableBlock;

public interface IBlockTargeting {

    private Mob self() { return (Mob) this; }

    <T extends BlockEntity & IAttackableBlock> T getBlockTarget();
    <T extends BlockEntity & IAttackableBlock> void setBlockTarget(T entity);

    default <T extends BlockEntity & IAttackableBlock> boolean canAttack(T entity) { return false; }

    default double distanceToSqr(BlockEntity pEntity) {
        return distanceToSqr(pEntity.getBlockPos().getCenter());
    }

    default double distanceToSqr(Vec3 pVec) {
        double d0 = self().getX() - pVec.x;
        double d1 = self().getY() - pVec.y;
        double d2 = self().getZ() - pVec.z;
        return d0 * d0 + d1 * d1 + d2 * d2;
    }

    default boolean hasLineOfSight(BlockEntity entity) {
        if (entity.getLevel() != self().level()) {
            return false;
        } else {
            Vec3 vec3 = new Vec3(self().getX(), self().getEyeY(), self().getZ());
            Vec3 vec31 = new Vec3(entity.getBlockPos().getX(), entity.getBlockPos().getY(), entity.getBlockPos().getZ());
            if (vec31.distanceTo(vec3) > 128) {
                return false;
            } else {
                return self().level().clip(new ClipContext(vec3, vec31, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, self())).getType() == HitResult.Type.MISS;
            }
        }
    }
}