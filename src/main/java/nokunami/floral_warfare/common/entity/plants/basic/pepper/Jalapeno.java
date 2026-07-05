package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.List;

public class Jalapeno extends AbstractExplodingPlant {

    public Jalapeno(EntityType<? extends AbstractExplodingPlant> type, Level level) { super(type, level); }

    @Override
    public void tick() {
        super.tick();
//        if (this.getTarget() != null || this.getFuseTime() > 0) this.setFuseTime(Math.max(this.getFuseTime() + 1, 0));
//        if (this.getFuseTime() == 1) {
//            this.level().broadcastEntityEvent(this, (byte) 4);
//        } else if (this.tickPrime > 18 && !this.isPrimed()) {
//            this.setPrimed(true);
//        }
//        if (this.isPrimed()) explode();
    }

    @Override
    public void syncedActions(int id) {
        this.level().addParticle(ParticleTypes.EXPLOSION_EMITTER, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        super.syncedActions(id);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.jalapeno, PacketCooldown.jalapeno);
    }

    @Override
    public void fuseSound() {
        this.playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
    }

    @Override
    public void explode(double damage) {
        if (!level().isClientSide) {
//            dead = true;
            discard();
            if (!hasExploded) {
                broadcastSyncedActionsEvent();
                playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
                List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(6), c -> MobUtil.canHitTarget(this, getTarget()));
                for (Mob target : list) {
                    if (MobUtil.canHitTarget(this, target)) {
                        MobUtil.customHurt(target, FWDamageTypes.PEPPER, this, 180);
                        hasExploded = true;
                    }
                }
            }
        }
    }
}
