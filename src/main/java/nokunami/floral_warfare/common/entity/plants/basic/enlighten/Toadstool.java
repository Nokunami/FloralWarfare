package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.IChomper;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ChomperChompGoal;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.EnforcemintPlant;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class Toadstool extends EnforcemintPlant implements IChomper {
    protected static final EntityDataAccessor<Boolean> IS_CHOMPING = SynchedEntityData.defineId(Toadstool.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> CHEWING = SynchedEntityData.defineId(Toadstool.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Integer> CHEWING_TIME = SynchedEntityData.defineId(Toadstool.class, EntityDataSerializers.INT);

    public Toadstool(EntityType<? extends EnforcemintPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.chomper);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new ChomperChompGoal<>(this, 1.25, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 20)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_CHOMPING, false);
        this.entityData.define(CHEWING, false);
        this.entityData.define(CHEWING_TIME, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsChomping", this.isChomping());
        tag.putBoolean("IsChewing", this.isChewing());
        tag.putInt("ChewingTime", this.getChewingTime());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setChomp(tag.getBoolean("IsChomping"));
        this.shouldChew(tag.getBoolean("IsChewing"));
        this.setChewingTime(tag.getInt("ChewingTime"));
    }

    @Override
    public boolean isChomping() { return this.entityData.get(IS_CHOMPING); }
    @Override
    public void setChomp(boolean chomp) { this.entityData.set(IS_CHOMPING, chomp); }

    @Override
    public boolean isChewing() { return this.entityData.get(CHEWING); }
    @Override
    public void shouldChew(boolean chomp) { this.entityData.set(CHEWING, chomp); }

    public int getChewingTime() { return this.entityData.get(CHEWING_TIME); }
    public void setChewingTime(int chewingTime) { this.entityData.set(CHEWING_TIME, chewingTime); }

    @Override
    public void tick() {
        super.tick();
        this.tickCHewingTime(true);
    }

    @Override
    public void animationTick() {
        super.animationTick();
        if (this.getChewingTime() <= 25 && this.isChewing()) actionAnim2.stop();
        actionAnim3.animateWhen(this.getChewingTime() <= 25, tickCount);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 38 && !this.level().isClientSide() && !this.isRemoved()) {
            super.tickDeath();
        }
    }

    @Override
    public void chomp(Entity entity) {
        this.playSound(FWSounds.CHOMPER_CHOMP.get());
        if (entity instanceof LivingEntity living) {
//            if (!((entity.getBbWidth() > 1.6 || entity.getBbHeight() > 2) && !entity.getType().is(FWTags.UNCHOMPABLE))) {
            if (!(MobUtil.isSmallerThan(entity, 1.6, 2) && !entity.getType().is(FWEntityTypeTags.UNCHOMPABLE))) {
                living.die(this.level().damageSources().mobAttack(this));
//                if (!(living instanceof Player)) living.discard();
                MobUtil.customHurt(living, damageSources().mobAttack(this), Float.MAX_VALUE);
                living.setHealth(0);
                this.shouldChew(true);
                this.setChewingTime(200);
                this.sendAnimEvent(2, false);
            } else {
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
            }
        }
    }
}
