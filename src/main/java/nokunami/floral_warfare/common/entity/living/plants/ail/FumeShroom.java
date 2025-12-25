package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.living.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.FumeProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

public class FumeShroom extends AbstractRangedShroom {

    public FumeShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.fumeShroom);
    }

    public void sleepParticles() {
        if (tickCount % random.nextIntBetweenInclusive(20, 30) == 0) {
            Vec3 eyePos = getEyePosition();
            Vec3 target = eyePos.add(Vec3.directionFromRotation(getViewXRot(tickCount), getViewYRot(tickCount)).scale(1));
            Vec3 offsetToTarget = target.subtract(eyePos);
            Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.5));

            level().addParticle(FWParticles.SLEEPING.get(), pos.x, pos.y, pos.z, 0, 10, 0);
        }
    }

    @Override
    public void performRangedAttack(double damage) {
        FumeProjectile fume = new FumeProjectile(FWEntityTypes.FUME.get(), this, level());
        fume.setKnockback(0);
        fume.setPierceLevel((byte) 0);
        fume.sprayFume(this, 1F, getAttackDamage(), getSporeType());
        level().addFreshEntity(fume);
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().animDelay(5).actionDelay(30);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.FUME_SHOOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}