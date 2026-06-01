package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.targeting.SplitTargeting;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SplitPea extends AbstractPeashooter implements SplitTargeting {
    protected static final EntityDataAccessor<Boolean> SPLIT_HEAD_SUMMONED = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.BOOLEAN);

    protected static final EntityDataAccessor<Float> LYHeadRot = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> LYHeadRotO = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> LXRot = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> LXRotO = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> LYBody = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> LYBodyO = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.FLOAT);

    public SplitPeaHead split;

    public SplitPea(EntityType<? extends AbstractPeashooter> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SPLIT_HEAD_SUMMONED, false);

        this.entityData.define(LYHeadRot, 0F);
        this.entityData.define(LYHeadRotO, 0F);
        this.entityData.define(LXRot, 0F);
        this.entityData.define(LXRotO, 0F);
        this.entityData.define(LYBody, 0F);
        this.entityData.define(LYBodyO, 0F);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SplitSummoned", this.isSplitSummoned());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setSplitSummoned(tag.getBoolean("SplitSummoned"));
    }

    public boolean isSplitSummoned() {
        return this.entityData.get(SPLIT_HEAD_SUMMONED);
    }

    public void setSplitSummoned(boolean isSummoned) {
        this.entityData.set(SPLIT_HEAD_SUMMONED, isSummoned);
    }

    public float syHeadRot() {return this.entityData.get(LYHeadRot);}
    public void setSYHeadRot(float rot) {this.entityData.set(LYHeadRot, rot);}
    public float syHeadRotO() {return this.entityData.get(LYHeadRotO);}
    public void setSYHeadRotO(float rot) {this.entityData.set(LYHeadRotO, rot);}

    public float getsxRot() {return this.entityData.get(LXRot);}
    public void setSXRot(float rot) {this.entityData.set(LXRot, rot);}
    public float sxRotO() {return this.entityData.get(LXRotO);}
    public void setSXRotO(float rot) {this.entityData.set(LXRotO, rot);}

    public float syBodyRot() {return this.entityData.get(LYBody);}
    public void setSYBody(float rot) {this.entityData.set(LYBody, rot);}
    public float syBodyRotO() {return this.entityData.get(LYBodyO);}
    public void setSYBodyO(float rot) {this.entityData.set(LYBodyO, rot);}

    @Override
    public void tick() {
        super.tick();
        Vec3 offset = new Vec3(-0.3, 0.6, 0).yRot((float) (-Math.toRadians(this.yBodyRot) - Math.PI / 2));
        if (this.split != null) this.split.offsetPos(offset.x, offset.y, offset.z);
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (this.split != null) {
            this.setSYHeadRot(this.split.yHeadRot);
            this.setSXRot(this.split.getXRot());
            this.setSYBody(this.yBodyRot);
            this.setSYHeadRotO(this.syHeadRot());
            this.setSXRotO(this.getsxRot());
            this.setSYBodyO(this.syBodyRot());
            if (this.split.getTarget() != null && this.getTarget() == null) {
                this.setYHeadRot(-split.yHeadRot);
            }
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (!this.isSplitSummoned()) {
            SplitPeaHead head = new SplitPeaHead(FWEntityTypes.Plants.SPLIT_PEA_HEAD.get(), this);
            level().addFreshEntity(head);
            this.split = head;
            this.setSplitSummoned(true);
        }
    }

    @Override
    public void remove(@NotNull RemovalReason remove) {
        if (split != null) this.split.remove(remove);
        super.remove(remove);
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (this.split != null) this.split.die(source);
        super.die(source);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.splitPea, PacketCooldown.splitPea);
    }

    @Override
    public int getMaxHeadXRot() {
        return super.getMaxHeadXRot();
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (this.split != null && this.split.getTarget() != target)
            super.setTarget(target);
    }

    @Override
    public @Nullable LivingEntity getSecondTarget() {
        return this.split != null ? split.getTarget() : this.getTarget();
    }

    @Override
    public boolean hasSecondTarget() {
        return false;
    }

    public void setSecondTarget(@Nullable LivingEntity target) {
        if (this.split != null)
            split.setTarget(target);
    }
}
