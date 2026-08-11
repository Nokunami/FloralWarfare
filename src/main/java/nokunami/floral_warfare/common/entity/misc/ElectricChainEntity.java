package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;

import static nokunami.floral_warfare.api.util.MobUtil.canHitTarget;
import static nokunami.floral_warfare.api.util.MobUtil.positionWithEyeOffset;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class ElectricChainEntity extends Entity implements TraceableEntity {
    protected static final EntityDataAccessor<Integer> BRANCH_LIMIT = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> RADIUS = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.FLOAT);

    protected static final EntityDataAccessor<Float> R_COL = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> G_COL = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> B_COL = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.FLOAT);

    protected static final EntityDataAccessor<Integer> CHAIN_LIMIT = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.INT);

    protected static final EntityDataAccessor<Integer> AGE = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> LIFETIME = SynchedEntityData.defineId(ElectricChainEntity.class, EntityDataSerializers.INT);

    @Nullable private UUID ownerUUID;
    @Nullable private Entity cachedOwner;
    private LivingEntity firstTarget;
    private final Set<LivingEntity> excluded = new HashSet<>();
    private DamageSource damageSource = damageSources().source(FWDamageTypes.APPEASE, getOwner());
    private Predicate<Entity> filterPredicate = e -> canHitTarget(getOwner(), e);

    public ElectricChainEntity(EntityType<?> type, Level level) { super(type, level); }

    public ElectricChainEntity(Level level, Entity excludedEntity) {
        this(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), level);
        if (excludedEntity instanceof LivingEntity entity) excluded.add(entity);
    }

    public ElectricChainEntity(Level level) {
        this(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), level);
    }

    public static ElectricChainEntity chain(Entity owner, Level level, Vec3 pos) {
        var chain = new ElectricChainEntity(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), level);
        chain.setPos(pos);
        return chain;
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(BRANCH_LIMIT, -1);
        entityData.define(DAMAGE, 0F);
        entityData.define(RADIUS, 0F);
        entityData.define(R_COL, 0.43F);
        entityData.define(G_COL, 1F);
        entityData.define(B_COL, 0.88F);
        entityData.define(CHAIN_LIMIT, 1);
        entityData.define(AGE, 0);
        entityData.define(LIFETIME, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        tag.putInt("BranchLimit", getBranchLimit());
        tag.putFloat("Damage", getDamage());
        tag.putFloat("Radius", getRadius());
        tag.putFloat("Red", (float) getColor().x);
        tag.putFloat("Green", (float) getColor().y);
        tag.putFloat("Blue", (float) getColor().z);
        tag.putInt("ChainCount", getChainLimit());
        if (ownerUUID != null) tag.putUUID("Owner", ownerUUID);
        tag.putInt("Lifetime", getLifetime());
        tag.putInt("Age", getAge());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        setBranchLimit(tag.getInt("BranchLimit"));
        setDamage(tag.getFloat("Damage"));
        setRadius(tag.getFloat("Radius"));
        float r = tag.getFloat("Red");
        float g = tag.getFloat("Green");
        float b = tag.getFloat("Blue");
        setChainLimit(tag.getInt("ChainCount"));
        setColor(r, g, b);
        if (tag.hasUUID("Owner")) {
            ownerUUID = tag.getUUID("Owner");
            cachedOwner = null;
        }
        setLifetime(tag.getInt("Lifetime"));
        setAge(tag.getInt("Age"));
    }

    /**
     * @param i sets the number of branches, defaults to -1 which is infinity.
     * @return max number of branches.
     */
    public ElectricChainEntity setBranchLimit(int i) { entityData.set(BRANCH_LIMIT, i); return this; }
    public int getBranchLimit() { return entityData.get(BRANCH_LIMIT); }
    public boolean isLimitless() { return getBranchLimit() <= -1; }

    public ElectricChainEntity setDamage(float i) { entityData.set(DAMAGE, i); return this; }
    public float getDamage() { return entityData.get(DAMAGE); }

    public ElectricChainEntity setRadius(float i) { entityData.set(RADIUS, i); return this; }
    public float getRadius() { return entityData.get(RADIUS); }

    public ElectricChainEntity setColor(float r, float g, float b) {
        entityData.set(R_COL, r);
        entityData.set(G_COL, g);
        entityData.set(B_COL, b);
        return this;
    }
    public Vec3 getColor() {
        float r = entityData.get(R_COL);
        float g = entityData.get(G_COL);
        float b = entityData.get(B_COL);
        return new Vec3(r, g, b);
    }

    public void setChainLimit(int i) { entityData.set(CHAIN_LIMIT, i); }
    public int getChainLimit() { return entityData.get(CHAIN_LIMIT); }

    public void setAge(int i) { entityData.set(AGE, i); }
    public int getAge() { return entityData.get(AGE); }

    public void setLifetime(int i) { entityData.set(LIFETIME, i); }
    public int getLifetime() { return entityData.get(LIFETIME); }

    public void setOwner(@Nullable Entity pOwner) {
        if (pOwner != null) {
            ownerUUID = pOwner.getUUID();
            cachedOwner = pOwner;
        }
    }

    @Override
    public @Nullable Entity getOwner() {
        if (cachedOwner != null && !cachedOwner.isRemoved()) {
            return cachedOwner;
        } else if (ownerUUID != null && level() instanceof ServerLevel) {
            cachedOwner = ((ServerLevel) level()).getEntity(ownerUUID);
            return cachedOwner;
        } else {
            return null;
        }
    }

    protected boolean ownedBy(Entity entity) { return entity.getUUID().equals(ownerUUID); }

    public void setFirstTarget(LivingEntity entity) { firstTarget = entity; }

//    public List<Entity> getExcluded() { return excluded; }
//    public void setExcluded(List<Entity> list) { excluded = list; }
    public ElectricChainEntity addExcluded(Entity entity) { if (entity instanceof LivingEntity living) excluded.add(living); return this; }

    public void setDamageType(ResourceKey<DamageType> source, Entity entity) {
        damageSource = level().damageSources().source(source, entity, getOwner());
    }
    public void setDamageType(ResourceKey<DamageType> source) {
        damageSource = level().damageSources().source(source, this, getOwner());
    }
    public void setDamageSourceRaw(DamageSource source) { damageSource = source; }
    public DamageSource getDamageSource() { return damageSource; }

    public void setFilterPredicate(Predicate<Entity> predicate) { filterPredicate = predicate; }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel level) {
            if (getAge() >= getLifetime()) {
                chainLightning(firstTarget, 0, getRadius(), 3);
                discard();
            }
            setAge(getAge() + 1);
        }
    }

    public void chainLightning(LivingEntity source, int depth, double range, int branchFactor) {
        Vec3 particlePos = position();
        if (depth >= getChainLimit()) return;

        List<LivingEntity> targets = getNextChainTargets(source, range, branchFactor);
        if (source != null) targets.remove(source);
        if (targets.isEmpty()) return;

        excluded.addAll(targets);

        for (LivingEntity target : targets) {

            MobUtil.customHurt(target, getDamageSource(), getDamage());
            var chainParticle = new ElectricChainParticleOption(getColor(), positionWithEyeOffset(target), random.nextInt(), 2, random.nextIntBetweenInclusive(5, 15));
            particleUtil(level(), chainParticle, particlePos).sendParticle();
            particleUtil(level(), FWParticles.ELECTRIC_SPARK.get(), particlePos).sendParticle();

            double nextRange = range * 0.75;
            int nextBranchFactor = Math.max(0, branchFactor - 1);

            particlePos = positionWithEyeOffset(target);

            chainLightning(target, depth + 1, nextRange, nextBranchFactor);
        }
    }

    public List<LivingEntity> getNextChainTargets(LivingEntity currentTarget, double range, int branchFactor) {
        boolean limitless = isLimitless();
        int branchLimit = getBranchLimit();
        int maxTargets = limitless ? branchFactor : Math.min(branchFactor, branchLimit);

        AABB searchBox = currentTarget != null ? currentTarget.getBoundingBox().inflate(range) : new AABB(blockPosition()).inflate(getRadius());
        List<LivingEntity> candidates = level().getEntitiesOfClass(LivingEntity.class, searchBox,
                e -> e != firstTarget
                        && e != currentTarget
                        && !excluded.contains(e)
                        && filterPredicate.test(e)
        );
        candidates.sort(Comparator.comparingDouble(e -> currentTarget != null ? e.distanceToSqr(currentTarget) : e.distanceToSqr(this)));
        if (candidates.size() > maxTargets) candidates = candidates.subList(0, maxTargets);
        return candidates;
    }

    @Override public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        Entity entity = this.getOwner();
        return new ClientboundAddEntityPacket(this, entity == null ? 0 : entity.getId());
    }

    @Override
    public void recreateFromPacket(@NotNull ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        Entity entity = level().getEntity(packet.getData());
        if (entity != null) setOwner(entity);
    }

}