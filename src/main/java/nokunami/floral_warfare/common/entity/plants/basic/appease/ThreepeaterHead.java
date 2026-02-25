package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThreepeaterHead extends AbstractPeaHead {
    protected static final EntityDataAccessor<Integer> HEAD_COUNT = SynchedEntityData.defineId(ThreepeaterHead.class, EntityDataSerializers.INT);

    public ThreepeaterHead(EntityType<? extends BasePlant> type, Threepeater parent, int side) {
        super(type, parent);
        this.setParent(parent);
        this.setHeadCount(side);
    }

    public ThreepeaterHead(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

//    @Override
//    public @NotNull LookControl getLookControl() {
//        return new ThreepeaterHeadLookControl(this);
//    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new ThreepeaterHeadBodyControl(this);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HEAD_COUNT, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HeadCount", this.getHeadCount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("HeadCount"))
            this.setHeadCount(tag.getInt("HeadCount"));
    }

    public int getHeadCount() {
        return this.entityData.get(HEAD_COUNT);
    }

    public void setHeadCount(int count) {
        this.entityData.set(HEAD_COUNT, count);
    }

//    @Override
//    public void tick() {
//        super.tick();
//        if (this.getParent() != null && this.getParent() instanceof Threepeater pea) {
//            if (this.getHeadCount() == 1)
//                pea.rightHead = this;
//            else pea.leftHead = this;
//            this.yBodyRot = pea.yBodyRot;
//            this.setXRot(pea.xRotO);
//        }
//    }

//    @Override
//    public void setTarget(@Nullable LivingEntity target) {
//        if (this.getParent() != null && this.getParent() instanceof Threepeater pea) {
//            if (this.getHeadCount() == 1) pea.setThirdTarget(target);
//            else pea.setSecondTarget(target);
//        }
//        super.setTarget(target);
//    }

    @Override
    public int getMaxHeadYRot() {
        return 10;
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return new ItemStack(FWItems.PlantSeedPackets.THREEPEATER_SEED_PACKET.get());
    }

    public static class ThreepeaterHeadLookControl extends LookControl {

        public ThreepeaterHeadLookControl(Mob pMob) {
            super(pMob);
        }

        @Override
        public void tick() {
        }
    }

    public static class ThreepeaterHeadBodyControl extends BodyRotationControl {

        public ThreepeaterHeadBodyControl(Mob pMob) {
            super(pMob);
        }

        @Override
        public void clientTick() {
        }
    }
}