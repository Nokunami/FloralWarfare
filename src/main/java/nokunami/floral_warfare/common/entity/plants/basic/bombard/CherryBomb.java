package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.client.ParticleEffects;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.misc.CameraShake;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class CherryBomb extends AbstractExplodingPlant {

    public CherryBomb(EntityType<? extends AbstractExplodingPlant> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(5, getFollowRange())));
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().cherryBomb)
                ;
    }

    @Override public void fuseSound() { playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1); }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
//        ParticleEffects.cherryBomb(this);
        particleUtil(level(), FWParticles.CHERRY_BOMB_EXPLOSION.get(), getEyePosition()).sendParticle();
        CameraShake.cameraShake(level(), position(), 5, 0.1, 1, 0);
//        genericExplode(6, FWDamageTypes.PLANT_BLAST, (float) damage, FWSounds.CHERRY_BOMB_EXPLOSION, 5, 1, false);

        util.setDamageType(FWDamageTypes.PLANT_BLAST);
        util.setSound(FWSounds.CHERRY_BOMB_EXPLOSION);
        util.setSoundVolAndPitch(5, 1);
        util.setDeathAfterBomb(true);
        util.genericExplode(damage, getBoundingBox().inflate(6), e -> MobUtil.canHitTarget(this, e));
    }
}