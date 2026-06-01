package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.client.ParticleEffects;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ExplodeONut extends WallNut {

    public ExplodeONut(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!level().isClientSide) {
            dead = true;
//            broadcastSyncedActionsEvent();
            ParticleEffects.cherryBomb(this);
            playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
            List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(6), c -> MobUtil.isSeenAsEnemy(this, c));
            for (Mob target : list) {
//                target.hurt(damageSources().source(FWDamageTypes.BOMBARD, this), 180);
//                target.invulnerableTime = 0;
                MobUtil.customHurt(target, FWDamageTypes.BOMBARD, isTamed() ? 360 : 180);
            }
            discard();
        }
        super.die(source);
    }

//    @Override
//    public void syncedActions(int id) {
//        level().addParticle(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 0, 0, 0);
//        super.syncedActions(id);
//    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.explodeONut, PacketCooldown.explodeONut);
    }
}
