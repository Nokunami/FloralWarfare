package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.List;

public class DoomShroom extends AbstractExplodingPlant {

    public DoomShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSleepingTime(PlantSleepingTime.DAY);
        setSunCost(PlantSunCost.doomShroom);
        this.setTickPrimed(0);
    }

    @Override
    protected void explode() {
        if (!this.level().isClientSide) {
            this.dead = true;
            this.sendParticlesEvent();
            this.playSound(FWSounds.DOOM.get(), 5, 1);
            List<Mob> doomed = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(32));
            for (Mob target : doomed) {
                target.hurt(this.damageSources().source(FWDamageTypes.BOMBARD, this), 180);
                target.invulnerableTime = 0;
//                if (target.distanceTo(this) > 6 && MobUtil.isEnemy(this, target)) {
//                } else if (target.distanceTo(this) < 6) {
//                    target.hurt(this.damageSources().source(FWDamageTypes.BOMBARD, this), 180);
//                    target.invulnerableTime = 0;
//                }
            }
//            List<Mob> enemy = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(32), c -> (c instanceof Enemy || MobUtil.enemy(this, c) && !doomed.contains(c)));
//            for (Mob target : enemy) {
//                target.hurt(this.damageSources().source(FWDamageTypes.BOMBARD, this), 180);
//                target.invulnerableTime = 0;
//            }
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.canPerformActions())
            if (this.getTarget() != null || this.getTickPrimed() > 0) this.setTickPrimed(Math.max(this.getTickPrimed() + 1, 0));
        if (this.getTickPrimed() == 1) {
            this.playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
//            this.startActionAnim1Event(true);
            this.sendAnimEvent(1);
        } else if (this.tickPrime > 18 && !this.isPrimed()) {
            this.setPrimed(true);
        }
        if (this.isPrimed()) explode();
    }

    @Override
    public void makeParticles() {
        this.level().addParticle(FWParticles.DOOM_CLOUD.get(), this.getX(), this.getY(), this.getZ(), 0, 0, 0);
    }
}
