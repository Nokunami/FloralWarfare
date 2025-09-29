package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.List;

public class CherryBomb extends AbstractExplodingPlant {

    public CherryBomb(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cherryBomb);
        this.setTickPrimed(0);
    }

    @Override
    protected void explode() {
        if (!this.level().isClientSide) {
            this.dead = true;
            if (!hasExploded) {
                this.sendParticlesEvent();
                this.playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
                List<Mob> list = this.level().getEntitiesOfClass(Mob.class, this.getBoundingBox().inflate(6), c -> MobUtil.isSeenAsEnemy(this, this.getTarget()));
                for (Mob target : list) {
                    target.hurt(this.damageSources().source(FWDamageTypes.BOMBARD, this), 180);
                    target.invulnerableTime = 0;
                    hasExploded = true;
                }
            }
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getTarget() != null || this.getTickPrimed() > 0) this.setTickPrimed(Math.max(this.getTickPrimed() + 1, 0));
        if (this.getTickPrimed() == 1) {
            this.playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
            this.level().broadcastEntityEvent(this, (byte) 4);
        } else if (this.tickPrime > 18 && !this.isPrimed()) {
            this.setPrimed(true);
            this.shouldPerformActions(true);
            explode();
        }
        if (this.isPrimed()) sendExplosionEvent();
    }

    @Override
    public void makeParticles() {
        this.level().addParticle(ParticleTypes.EXPLOSION_EMITTER, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
    }
}
