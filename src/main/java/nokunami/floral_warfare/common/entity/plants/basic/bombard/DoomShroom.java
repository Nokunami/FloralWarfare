package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;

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

    @Override
    protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(10, getFollowRange())));
    }

    @Override    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) { return dimensions.height * 0.75F; }

    @Override
    public void syncedActions(int id) {
//        if (isManuallyActivated() || !isTamed()) level().addParticle(FWParticles.DOOM_CLOUD1.get(), getX(), getY(), getZ(), 0, 0, 0);
//        else FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.LARGE_SMOKE, this, UniformInt.of(5, 20), 0, 1.2);
        level().addParticle(FWParticles.DOOM_SHROOM_CLOUD.get(), getX(), getY(), getZ(), 0, 0, 0);
        super.syncedActions(id);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.doomShroom, PacketCooldown.doomShroom);
    }

    @Override
    public void fuseSound() { playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1); }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
        CameraShake.cameraShake(level(), position(), 32, 0.1, 60, 20);
        genericExplode(isTamed() ? 16 : 32, FWDamageTypes.BOMBARD, (float) damage, FWSounds.DOOM, 5, 1, true);
    }

    @Override
    public void performAttack(double damage) {
        CameraShake.cameraShake(level(), position(), 12, 1, 0, 10);
        genericAttack(8, FWDamageTypes.BOMBARD, (float) damage, FWSounds.FIRE_PEA_IGNITE, 1, 2);
    }

//    @Override
//    public ActionConfig actConfig() {
//        return super.actConfig()
//                .action(30, 0, 20)
//                ;
//    }
}
