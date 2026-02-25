package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ExplodeONut extends WallNut {

    public ExplodeONut(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.explodeONut);
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!this.level().isClientSide) {
            this.dead = true;
            this.sendSyncedActionsEvent();
            this.playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
            List<Mob> list = this.level().getEntitiesOfClass(Mob.class, this.getBoundingBox().inflate(6), c -> MobUtil.isSeenAsEnemy(this, c));
            for (Mob target : list) {
//                target.hurt(this.damageSources().source(FWDamageTypes.BOMBARD, this), 180);
//                target.invulnerableTime = 0;
                MobUtil.customHurt(target, FWDamageTypes.BOMBARD, isTamed() ? 360 : 180);
            }
            this.discard();
        }
        super.die(source);
    }

    @Override
    public void syncedActions() {
        this.level().addParticle(ParticleTypes.EXPLOSION_EMITTER, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
    }
}
