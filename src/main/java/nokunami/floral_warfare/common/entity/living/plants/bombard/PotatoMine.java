package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class PotatoMine extends AbstractExplodingPlant {
    public int armingTick = 0;
    public int detectorTick = 0;

    public PotatoMine(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.potatoMine);
        this.shouldPerformActions(false);
        setArmingTick(280);
    }

    @Override
    protected void explode() {
        if (!this.level().isClientSide) {
//            float f = this.isPowered() ? 2.0F : 1.0F;
            float f = 1.0F;
            this.dead = true;
            this.level().explode(this, damageSources().source(FWDamageTypes.BOMBARD, this), null, this.getX(), this.getY(), this.getZ(), explosionRadius, false, Level.ExplosionInteraction.NONE);
            this.discard();
//            this.spawnLingeringCloud();
        }
    }

    public int getArmingTick() {
        return armingTick;
    }

    public void setArmingTick(int tick) {
        this.armingTick = tick;
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (this.isPrimed() && entity instanceof Enemy) {
            explode();
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setArmingTick(Math.max(this.getArmingTick() - 1, 0));
        if (this.getArmingTick() <= 0 && !this.isPrimed()) {
            this.level().broadcastEntityEvent(this, (byte) 4);
            this.setPrimed(true);
            this.shouldPerformActions(true);
            this.playSound(FWSounds.DIRT_RISE.get());
        }

        Set<Mob> hitSet = new HashSet<>(this.level().getEntitiesOfClass(Mob.class, this.getBoundingBox().inflate(10), c -> c instanceof Enemy || this.getTarget() == c));
        if (this.isPrimed()) {
            if (hitSet.isEmpty()) {
                if (detectorTick == 0 && this.tickCount % 20 == 0) {
                    detectorTick = 1;
                } else if (this.tickCount % 5 == 0) {
                    detectorTick = 0;
                }
            } else {
                for (Mob target : hitSet) {
                    if (detectorTick == 1 && this.tickCount % Math.max(target.distanceTo(this), 2) == 0) {
                        detectorTick = 0;
                    } else if (this.tickCount % Math.max(target.distanceTo(this), 2) == 0) {
                        detectorTick = 1;
                    }
                }
            }
        }
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ArmingTick", this.getArmingTick());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ArmingTick", 99)) {
            this.setArmingTick(tag.getInt("ArmingTick"));
        }
    }
}
