package nokunami.floral_warfare.common.entity.plants.special;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

public class MovcadiaPult extends BasePlant {
    public static final EntityDataAccessor<Integer> DEBUFF_BERRIES = SynchedEntityData.defineId(MovcadiaPult.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> NORMAL_BERRIES = SynchedEntityData.defineId(MovcadiaPult.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> GOOD_BERRIES = SynchedEntityData.defineId(MovcadiaPult.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> REGROW_TIME = SynchedEntityData.defineId(MovcadiaPult.class, EntityDataSerializers.INT);

    public MovcadiaPult(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        this.entityData.define(DEBUFF_BERRIES, 0);
        this.entityData.define(NORMAL_BERRIES, 2);
        this.entityData.define(GOOD_BERRIES, 0);
        this.entityData.define(REGROW_TIME, 40);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("DebuffBerries", this.getDebuffBerries());
        tag.putInt("NormalBerries", this.getNormalBerries());
        tag.putInt("BuffBerries", this.getBuffBerries());
        tag.putInt("RegrowTime", this.getRegrowTime());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setDebuffBerries(tag.getInt("DebuffBerries"));
        this.setNormalBerries(tag.getInt("NormalBerries"));
        this.setBuffBerries(tag.getInt("BuffBerries"));
        this.setRegrowTime(tag.getInt("RegrowTime"));
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }

    public int getDebuffBerries() {
        return this.entityData.get(DEBUFF_BERRIES);
    }
    public void setDebuffBerries(int amount) {
        this.entityData.set(DEBUFF_BERRIES, amount);
    }

    public int getNormalBerries() {
        return this.entityData.get(NORMAL_BERRIES);
    }
    public void setNormalBerries(int amount) {
        this.entityData.set(NORMAL_BERRIES, amount);
    }

    public int getBuffBerries() {
        return this.entityData.get(GOOD_BERRIES);
    }
    public void setBuffBerries(int amount) {
        this.entityData.set(GOOD_BERRIES, amount);
    }

    public int getTotalBerries() {
        return this.getBuffBerries() + this.getNormalBerries() + this.getDebuffBerries();
    }
    public void growBerries() {
        int value = random.nextIntBetweenInclusive(0, 2);
        switch (value) {
            case 1 : this.setNormalBerries(this.getNormalBerries() + 1);
            case 2 : this.setBuffBerries(this.getBuffBerries() + 1);
            default: this.setDebuffBerries(this.getDebuffBerries() + 1);
        }
    }

    public int getRegrowTime() {
        return this.entityData.get(REGROW_TIME);
    }
    public void setRegrowTime(int amount) {
        this.entityData.set(REGROW_TIME, amount);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getTotalBerries() < 6) {
            this.setRegrowTime(Math.max(this.getRegrowTime() - 1, 0));
            if (this.getRegrowTime() <= 0) {
                this.growBerries();
                this.setRegrowTime(40);
            }
        }
    }
}
