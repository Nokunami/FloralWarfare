package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSitGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantRandomLookAroundGoal;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class PotatoMine extends AbstractExplodingPlant {
    public double detectorTick = 0;
    public double delayTick = 0;

    public PotatoMine(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setFuseTime(280);
    }

    @Override
    protected void registerGoals() {
        if (isPlantAlive()) {
            if (!isSleeping()) {
                goalSelector.addGoal(1, new FloatGoal(this));
            }
            targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
        }
        goalSelector.addGoal(1, new PlantSitGoal(this));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (isPrimed() && (getTarget() == entity || entity instanceof Enemy)) {
            explode(getExplodeAttackDamage());
        }
        super.doPush(entity);
    }

    @Override
    public void tick() {
        super.tick();
        setFuseTime(Math.max(getFuseTime() - 1, 0));
        if (getFuseTime() <= 0 && !isPrimed()) {
            broadcastAnimEvent(4);
            setPrimed(true);
            playSound(FWSounds.DIRT_RISE.get());
        }

        Set<Mob> hitSet = new HashSet<>(level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(10), c -> c instanceof Enemy || getTarget() == c));
        if (isPrimed()) {
            if (detectorTick == 1) delayTick = 1; else if (detectorTick == 0) delayTick = 0;
            float step = detectorTick < 1 && delayTick != 1 ? -0.1F : 0.1F;
            if (!hitSet.isEmpty()) {
                for (Mob target : hitSet) {
                    float mobDist = Math.max(target.distanceTo(this)/10, 0.1F);
//                    step = detectorTick < 1 && delayTick != 1 ? mobDist : -mobDist;
                    step = detectorTick < 1 && delayTick != 1 ? -mobDist : mobDist;
                }
            }
            detectorTick = Mth.clampedLerp(0, 1, detectorTick + step);
        }
    }

    @Override
    public boolean canPerformActions() {
        return isPrimed() && super.canPerformActions();
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.potatoMine, PacketCooldown.potatoMine);
    }

    @Override
    public void syncedActions(int id) {
        level().addParticle(FWParticles.SPUDOW.get(), getX(), getY(), getZ(), 0, 0, 0);
        super.syncedActions(id);
    }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
        CameraShake.cameraShake(level(), position(), 6, 0.1, 5, 6);
        genericExplode(1.5, 3, 1.5, FWDamageTypes.BOMBARD, (float) damage, FWSounds.SPUDOW, 1, (random.nextFloat() - random.nextFloat()) * 0.15F + 1, true);
    }
}
