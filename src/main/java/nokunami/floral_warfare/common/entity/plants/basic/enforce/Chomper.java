package nokunami.floral_warfare.common.entity.plants.basic.enforce;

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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.IChomper;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ChomperChompGoal;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class Chomper extends EnforcemintPlant implements IChomper {
    protected static final EntityDataAccessor<Boolean> IS_CHOMPING = SynchedEntityData.defineId(Chomper.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> CHEWING = SynchedEntityData.defineId(Chomper.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Integer> CHEWING_TIME = SynchedEntityData.defineId(Chomper.class, EntityDataSerializers.INT);

    public Chomper(EntityType<? extends EnforcemintPlant> type, Level level) {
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

    @Override public boolean isChomping() { return this.entityData.get(IS_CHOMPING); }
    @Override public void setChomp(boolean chomp) { this.entityData.set(IS_CHOMPING, chomp); }

    @Override public boolean isChewing() { return this.entityData.get(CHEWING); }
    @Override public void shouldChew(boolean chomp) { this.entityData.set(CHEWING, chomp); }

    public int getChewingTime() { return this.entityData.get(CHEWING_TIME); }
    public void setChewingTime(int chewingTime) { this.entityData.set(CHEWING_TIME, chewingTime); }

    @Override
    public void tick() {
        super.tick();
        tickCHewingTime(getChewingTime() > 0);
    }

    @Override
    public void animationTick() {
        super.animationTick();
        actionAnim2.animateWhen(getChewingTime() >= 25 && getChewingTime() < 190 && isChewing(), tickCount);
        actionAnim3.animateWhen(getChewingTime() <= 25 && !isChomping(), tickCount);
    }

    @Override
    public boolean playIdleAnim() {
        return !(getChewingTime() >= 25 && getChewingTime() < 190) && !isChomping() && !isChewing() && super.playIdleAnim();
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 38 && !this.level().isClientSide() && !this.isRemoved()) {
            super.tickDeath();
        }
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.CHOMPER_CHOMP.get());
    }

    @Override
    public void chomp(Entity entity) {
        if (entity instanceof LivingEntity living) {
            if (!MobUtil.isSmallerThan(entity, 1.6, 2) && MobUtil.isChompable(living) && !MobUtil.targetHasLineOfSight(this, entity) && living.isAttackable()) {
                heal(living.getMaxHealth() / 2);
                if (!(living instanceof Player)) {
                    MobUtil.customHurt(living, damageSources().mobAttack(this), Float.MAX_VALUE);
                    living.die(this.level().damageSources().mobAttack(this));
                    living.discard();
                } else {
                    MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
                    living.die(this.level().damageSources().mobAttack(this));
                    living.setHealth(0);
                }
                setChewingTime(200);
            } else {
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
            }
        }
    }


}
