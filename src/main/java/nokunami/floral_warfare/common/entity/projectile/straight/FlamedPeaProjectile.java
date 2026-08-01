
package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class FlamedPeaProjectile extends PeaProjectile {

    public FlamedPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static FlamedPeaProjectile instance(LivingEntity entity, Level level) {
        FlamedPeaProjectile projectile = new FlamedPeaProjectile(FWEntityTypes.Projectiles.FLAMED_PEA.get(), level);
        projectile.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
        projectile.setOwner(entity);
        return projectile;
    }

    public static void defaultPea(AbstractPeashooter plant, Level level, double damage) {
        defaultPea(plant, level, damage, plant.getPeaType());
    }

    public static void defaultPea(AbstractPeashooter plant, Level level, double damage, int type) {
        FlamedPeaProjectile pea = FlamedPeaProjectile.instance(plant, level);
        pea.shootPea(plant, type, 1, damage);
        pea.addProjectileToLevel();
    }

    @Override
    protected void convertPea() {
        BlockState state = level().getBlockState(blockPosition());
        if ((isInWaterOrRain() || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType))) || state.is(Blocks.POWDER_SNOW)) {
            setType(-1, getBaseDamage(), getBackupOwner());
            if (getPeaType() <= 0)
                convertProjectile(FWEntityTypes.Projectiles.PEA.get());
        }
    }
}