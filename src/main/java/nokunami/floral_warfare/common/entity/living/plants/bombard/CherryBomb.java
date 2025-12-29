package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.List;

public class CherryBomb extends AbstractExplodingPlant {

    public CherryBomb(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cherryBomb);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 5));
    }

    @Override
    public void makeParticles() {
        level().addParticle(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    public void fuseSound() {
        playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
    }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        sendParticlesEvent();
        genericExplode(6, FWDamageTypes.BOMBARD, (float) damage, FWSounds.CHERRY_BOMB_EXPLOSION, 5, 1, false);
    }
}
