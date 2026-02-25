package nokunami.floral_warfare.common.entity.plants.basic.appease;

import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.MultiHeadedEntity;
import nokunami.floral_warfare.api.targeting.TertiaryTargeting;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class Threepeater extends AbstractPeashooter implements MultiHeadedEntity {
//    protected static final EntityDataAccessor<Boolean> LEFT_HEAD_SUMMONED = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.BOOLEAN);
//    protected static final EntityDataAccessor<Boolean> RIGHT_HEAD_SUMMONED = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.BOOLEAN);
//
//    protected static final EntityDataAccessor<Float> LYHeadRot = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> LYHeadRotO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> LXRot = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> LXRotO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> LYBody = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> LYBodyO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//
//    protected static final EntityDataAccessor<Float> RYHeadRot = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> RYHeadRotO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> RXRot = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> RXRotO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> RYBody = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);
//    protected static final EntityDataAccessor<Float> RYBodyO = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Integer> DATA_TARGET_A = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_TARGET_B = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_TARGET_C = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.INT);
    private static final List<EntityDataAccessor<Integer>> DATA_TARGETS = ImmutableList.of(DATA_TARGET_A, DATA_TARGET_B, DATA_TARGET_C);
    private static final EntityDataAccessor<Integer> DATA_ID_INV = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.INT);
    private final float[] xRotHeads = new float[2];
    private final float[] yRotHeads = new float[2];
    private final float[] xRotOHeads = new float[2];
    private final float[] yRotOHeads = new float[2];
    private final int[] nextHeadUpdate = new int[2];
    private final int[] idleHeadUpdates = new int[2];

    @Override
    protected float tickHeadTurn(float pYRot, float pAnimStep) {
        return super.tickHeadTurn(pYRot, pAnimStep);
    }

//    public ThreepeaterHead leftHead;
//    public ThreepeaterHead rightHead;


    public Threepeater(EntityType<? extends AbstractPeashooter> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.threepeater);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
//        this.entityData.define(LEFT_HEAD_SUMMONED, false);
//        this.entityData.define(RIGHT_HEAD_SUMMONED, false);
//
//        this.entityData.define(LYHeadRot, 0F);
//        this.entityData.define(LYHeadRotO, 0F);
//        this.entityData.define(LXRot, 0F);
//        this.entityData.define(LXRotO, 0F);
//        this.entityData.define(LYBody, 0F);
//        this.entityData.define(LYBodyO, 0F);
////
//        this.entityData.define(RYHeadRot, 0F);
//        this.entityData.define(RYHeadRotO, 0F);
//        this.entityData.define(RXRot, 0F);
//        this.entityData.define(RXRotO, 0F);
//        this.entityData.define(RYBody, 0F);
//        this.entityData.define(RYBodyO, 0F);

        this.entityData.define(DATA_TARGET_A, 0);
        this.entityData.define(DATA_TARGET_B, 0);
        this.entityData.define(DATA_TARGET_C, 0);
        this.entityData.define(DATA_ID_INV, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putBoolean("LeftHeadSummoned", this.getLeftHeadSummoned());
//        tag.putBoolean("RightHeadSummoned", this.getRightHeadSummoned());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        this.setLeftHeadSummoned(tag.getBoolean("LeftHeadSummoned"));
//        this.setRightHeadSummoned(tag.getBoolean("RightHeadSummoned"));
    }

//    public boolean getLeftHeadSummoned() {
//        return this.entityData.get(LEFT_HEAD_SUMMONED);
//    }
//    public void setLeftHeadSummoned(boolean isSummoned) {
//        this.entityData.set(LEFT_HEAD_SUMMONED, isSummoned);
//    }
//    public boolean getRightHeadSummoned() {
//        return this.entityData.get(RIGHT_HEAD_SUMMONED);
//    }
//    public void setRightHeadSummoned(boolean isSummoned) {
//        this.entityData.set(RIGHT_HEAD_SUMMONED, isSummoned);
//    }
//
//    public float lyHeadRot() {return this.entityData.get(LYHeadRot);}
//    public void setLYHeadRot(float rot) {this.entityData.set(LYHeadRot, rot);}
//    public float lyHeadRotO() {return this.entityData.get(LYHeadRotO);}
//    public void setLYHeadRotO(float rot) {this.entityData.set(LYHeadRotO, rot);}
//
//    public float getlxRot() {return this.entityData.get(LXRot);}
//    public void setLXRot(float rot) {this.entityData.set(LXRot, rot);}
//    public float lxRotO() {return this.entityData.get(LXRotO);}
//    public void setLXRotO(float rot) {this.entityData.set(LXRotO, rot);}
//
//    public float lyBodyRot() {return this.entityData.get(LYBody);}
//    public void setLYBody(float rot) {this.entityData.set(LYBody, rot);}
//    public float lyBodyRotO() {return this.entityData.get(LYBodyO);}
//    public void setLYBodyO(float rot) {this.entityData.set(LYBodyO, rot);}
//
//
//    public float ryHeadRot() {return this.entityData.get(RYHeadRot);}
//    public void setRYRot(float rot) {this.entityData.set(RYHeadRot, rot);}
//    public float ryHeadRotO() {return this.entityData.get(RYHeadRotO);}
//    public void setRYRotO(float rot) {this.entityData.set(RYHeadRotO, rot);}
//
//    public float getrxRot() {return this.entityData.get(RXRot);}
//    public void setRXRot(float rot) {this.entityData.set(RXRot, rot);}
//    public float rxRotO() {return this.entityData.get(RXRotO);}
//    public void setRXRotO(float rot) {this.entityData.set(RXRotO, rot);}
//
//    public float ryBodyRot() {return this.entityData.get(RYBody);}
//    public void setRYBody(float rot) {this.entityData.set(RYBody, rot);}
//    public float ryBodyRotO() {return this.entityData.get(RYBodyO);}
//    public void setRYBodyO(float rot) {this.entityData.set(RYBodyO, rot);}

    @Override
    public void tick() {
        super.tick();
//        Vec3 offset = new Vec3(0.1, 0.9, -0.42).yRot((float) (-Math.toRadians(this.yBodyRot) - Math.PI / 2));
//        Vec3 offset1 = new Vec3(-0.1, 0.75, 0.35).yRot((float) (-Math.toRadians(this.yBodyRot) - Math.PI / 2));

//        if (this.leftHead != null) this.leftHead.offsetPos(offset.x, offset.y, offset.z);
//        if (this.rightHead != null) this.rightHead.offsetPos(offset1.x, offset1.y, offset1.z);
    }

    @Override
    public void baseTick() {
        super.baseTick();
//        if (this.leftHead != null) {
//            this.setLYHeadRot(this.leftHead.yHeadRot);
//            this.setLXRot(this.leftHead.getXRot());
////            this.setLYBody(this.leftHead.yBodyRot);
//            this.setLYBody(this.yBodyRot);
//            this.setLYHeadRotO(this.lyHeadRot());
//            this.setLXRotO(this.getlxRot());
//            this.setLYBodyO(this.lyBodyRot());
//        }
//        if (this.rightHead != null) {
//            this.setRYRot(this.rightHead.yHeadRot);
//            this.setRXRot(this.rightHead.getXRot());
////            this.setRYBody(this.rightHead.yBodyRot);
//            this.setRYBody(this.yBodyRot);
//            this.setRYRotO(this.ryHeadRot());
//            this.setRXRotO(this.getrxRot());
//            this.setRYBodyO(this.ryBodyRot());
//        }
    }

    @Override
    public float getHeadXRot(int head) {
        return 0;
    }

    @Override
    public float getHeadYRot(int head) {
        return 0;
    }

    @Override
    public int getAltTarget(int pHead) {
        return 0;
    }

    @Override
    public void setAltTarget(int pTargetOffset, int pNewId) {

    }

//    @Override
//    protected void customServerAiStep() {
//        if (!level().isClientSide) {
//            ThreepeaterHead leftHead = new ThreepeaterHead(FWEntityTypes.THREEPEATER_HEAD.get(), this, 0);
//            ThreepeaterHead rightHead = new ThreepeaterHead(FWEntityTypes.THREEPEATER_HEAD.get(), this, 1);
//            if (this.leftHead == null && !this.getLeftHeadSummoned()) {
//                this.leftHead = leftHead;
//                this.setLeftHeadSummoned(true);
//                level().addFreshEntity(leftHead);
//            }
//            if (this.rightHead == null && !this.getRightHeadSummoned()) {
//                this.rightHead = rightHead;
//                this.setRightHeadSummoned(true);
//                level().addFreshEntity(rightHead);
//            }
//        }
//    }

//    @Override
//    public void remove(@NotNull RemovalReason remove) {
//        if (leftHead != null) this.leftHead.remove(remove);
//        if (rightHead != null) this.rightHead.remove(remove);
//        super.remove(remove);
//    }

//    @Override
//    public void die(@NotNull DamageSource source) {
//        if (this.leftHead != null) this.leftHead.die(source);
//        if (this.rightHead != null) this.rightHead.die(source);
//        super.die(source);
//    }

//    @Override
//    public void setTarget(@Nullable LivingEntity target) {
//        if (this.leftHead != null)
//            super.setTarget(target);
//    }

//    @Override
//    public @Nullable LivingEntity getThirdTarget() {
//        return this.getTarget();
//    }

//    @Override
//    public void setThirdTarget(LivingEntity entity) {
//    }

//    @Override
//    public boolean hasThirdTarget() {
//        return this.getThirdTarget() != null;
//    }

//    @Override
//    public @Nullable LivingEntity getSecondTarget() {
////        return leftHead != null ? leftHead.getTarget() : this.getTarget();
//        return this.getTarget();
//    }

//    @Override
//    public void setSecondTarget(LivingEntity entity) {
////        if (leftHead != null && (entity != this.getTarget() || entity != this.getThirdTarget())) leftHead.setTarget(entity);
//    }

//    @Override
//    public boolean hasSecondTarget() {
//        return this.getSecondTarget() != null;
//    }
}
