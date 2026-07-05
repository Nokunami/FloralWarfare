package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.client.ParticleEffects;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;

public class CherryBomb extends AbstractExplodingPlant {

    public CherryBomb(EntityType<? extends AbstractExplodingPlant> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
//        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 5));
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(5, getFollowRange())));
    }

    @Override
    public void syncedActions(int id) {
//        level().addParticle(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 0, 0, 0);
//        level().addParticle(FWParticles.CHERRY_BOMB_SMOKE_EMITTER.get(), getX(), getY(1), getZ(), 0, 0, 0);
//        ParticleEffects.sendTest(this, level());
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.cherryBomb, PacketCooldown.cherryBomb);
    }

    @Override public void fuseSound() { playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1); }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
        ParticleEffects.cherryBomb(this);
        CameraShake.cameraShake(level(), position(), 5, 0.1, 1, 0);
        genericExplode(6, FWDamageTypes.BOMBARD, (float) damage, FWSounds.CHERRY_BOMB_EXPLOSION, 5, 1, false);
    }
}
