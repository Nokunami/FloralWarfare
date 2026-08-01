package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

// Credits: goety mod camera shake entity
public class CameraShake extends Entity {
    private static final EntityDataAccessor<Float> RADIUS = SynchedEntityData.defineId(CameraShake.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> MAGNITUDE = SynchedEntityData.defineId(CameraShake.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(CameraShake.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FADE = SynchedEntityData.defineId(CameraShake.class, EntityDataSerializers.INT);

    public CameraShake(EntityType<?> type, Level level) { super(type, level); }

//    public CameraShake(Level level, Vec3 pos, float radius, float magnitude, int duration, int fade) {
//        super(FWEntityTypes.CAMERA_SHAKE.get(), level);
//        setRadius(radius);
//        setMagnitude(magnitude);
//        setDuration(duration);
//        setFade(fade);
//        setPos(pos);
//    }

    @Override
    protected void defineSynchedData() {
        entityData.define(RADIUS, 10F);
        entityData.define(MAGNITUDE, 1F);
        entityData.define(DURATION, 0);
        entityData.define(FADE, 5);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        setRadius(tag.getFloat("Radius"));
        setMagnitude(tag.getFloat("Magnitude"));
        setDuration(tag.getInt("Duration"));
        setFade(tag.getInt("Fade"));
        if (tag.contains("TickAmount")) tickCount = tag.getInt("TickAmount");
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        tag.putFloat("Radius", getRadius());
        tag.putFloat("Magnitude", getMagnitude());
        tag.putInt("Duration", getDuration());
        tag.putInt("Fade", getFade());
        tag.putInt("TickAmount", tickCount);
    }

    public float getRadius() { return entityData.get(RADIUS); }
    public void setRadius(float radius) { entityData.set(RADIUS, radius); }

    public float getMagnitude() { return entityData.get(MAGNITUDE); }
    public void setMagnitude(float magnitude) { entityData.set(MAGNITUDE, magnitude); }

    public int getDuration() { return entityData.get(DURATION); }
    public void setDuration(int duration) { entityData.set(DURATION, duration); }

    public int getFade() { return entityData.get(FADE); }
    public void setFade(int fade) { entityData.set(FADE, fade); }

    @Override
    public void tick() {
        super.tick();
        if (tickCount > getDuration() + getFade()) discard();
    }

    @Override public boolean isInvisible() { return true; }
    @Override public boolean isInvisibleTo(@NotNull Player player) { return true; }
    @Override public boolean displayFireAnimation() { return false; }
    @Override public boolean isInvulnerable() { return true; }
    @Override public boolean isInvulnerableTo(@NotNull DamageSource source) { return true; }

    public float getShakeAmount(Player player, float delta) {
        float ticksDelta = tickCount + delta;
        float timeFrac = 1 - (ticksDelta - getDuration()) / (getFade() + 1);
        float baseAmount = ticksDelta < getDuration() ? getMagnitude() : timeFrac * timeFrac * getMagnitude();
        Vec3 playerPos = player.getEyePosition(delta);
        float distFrac = (float) (1 * Mth.clamp(position().distanceTo(playerPos) / getRadius(), 0, 1));
        return baseAmount * distFrac * distFrac;
    }

    public static void cameraShake(Level level, Vec3 pos, double radius, double magnitude, int duration, int fade) {
        if (!level.isClientSide) {
            CameraShake cameraShake = new CameraShake(FWEntityTypes.Misc.CAMERA_SHAKE.get(), level);
            cameraShake.setRadius((float) radius);
            cameraShake.setMagnitude((float) magnitude);
            cameraShake.setDuration(duration);
            cameraShake.setFade(fade);
            cameraShake.setPos(pos);
            level.addFreshEntity(cameraShake);
        }
    }

    @Override public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}