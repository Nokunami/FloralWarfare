package nokunami.floral_warfare.common.entity.living.plants.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.projectile.lobbed.KernelProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class KernelPult extends AbstractRangedPlant {

    public KernelPult(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.kernelPult);
    }

//    @Override
//    public ActionProperties actConfig() {
//        return new ActionProperties(new ActionProperties.builder().animDelay(12));
//    }

    @Override
    public void performRangedAttack(double damage) {
        KernelProjectile kernel = new KernelProjectile(FWEntityTypes.KERNEL_PROJECTILE.get(), this, level());
        boolean targetHasAggro = getTarget() != null && getTarget() instanceof Mob mob && mob.getTarget() != null;

        kernel.setKnockback(0);
        kernel.setPierceLevel((byte) 0);

        double distance = 1;
        float speed = 0.036F;

        if (getTarget() != null) distance = distanceTo(getTarget());
        if (distance > 17) speed = 0.04F;

        kernel.setWeight(Math.min(0.015 + (0.001 * distance), 0.05));
        /*if (targetHasAggro) kernel.shootStraightProjectile(this, 0.5F, 1);
        else*/
        kernel.lobProjectile(this, 0.225F + speed * (float) (distance + distance/8), getAttackDamage(), distance);
        kernel.shootStraightProjectile(this, 0.25F, 1);
        level().addFreshEntity(kernel);
    }
}
