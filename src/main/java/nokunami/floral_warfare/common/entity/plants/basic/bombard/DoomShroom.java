package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.misc.CameraShake;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class DoomShroom extends AbstractExplodingPlant {

    public DoomShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setDefaultCooldown(960);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(10, getFollowRange())));
    }

    @Override
    public void syncedActions(int id) {
        level().addParticle(FWParticles.DOOM_SHROOM_CLOUD.get(), getX(), getY(), getZ(), 0, 0, 0);
        super.syncedActions(id);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().doomShroom)
                .eyeHeight(0.75)
                ;
    }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
        CameraShake.cameraShake(level(), position(), 32, 0.1, 60, 20);

        util.setDamageType(FWDamageTypes.PLANT_BLAST);
        util.setSound(FWSounds.DOOM);
        util.setSoundVolAndPitch(5, 1);
        util.setDeathAfterBomb(!isTamed());
        util.genericExplode(damage, getBoundingBox().inflate(isTamed() ? 16 : 32), e -> MobUtil.canHitTarget(this, e));
    }
}
