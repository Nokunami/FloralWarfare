package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class DoomShroom extends AbstractExplodingPlant {

    public DoomShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.doomShroom);
        setDefaultExplosionCooldown(960);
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
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 10, 16));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public void makeParticles() {
        if (isManuallyActivated() || !isTamed()) level().addParticle(FWParticles.DOOM_CLOUD1.get(), getX(), getY(), getZ(), 0, 0, 0);
        else ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.LARGE_SMOKE, this, UniformInt.of(5, 20), 0, 1.2);
    }

    @Override
    public void fuseSound() { playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1); }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        sendParticlesEvent();
        CameraShake.cameraShake(level(), position(), 32, 0.1, 60, 20);
        genericExplode(isTamed() ? 16 : 32, FWDamageTypes.BOMBARD, (float) damage, FWSounds.DOOM, 5, 1, true);
    }

    @Override
    public void performAttack(double damage) {
        CameraShake.cameraShake(level(), position(), 12, 1, 0, 10);
        genericAttack(8, FWDamageTypes.BOMBARD, (float) damage, FWSounds.FIRE_PEA_IGNITE, 1, 2);
    }

    @Override
    public ActionProperties actConfig() { return super.actConfig().animDelay(20); }
}
