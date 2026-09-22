package nokunami.floral_warfare.common.capability.lunarPower;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.SyncConcealMintS2CPacket;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class ConcealMintPowered {
    private final Entity entity;
    private boolean empowered;
//    private boolean powerProvider;

    private final Predicate<LivingEntity> checkForProvider = living -> {
        var inst = instance(living);
        if (inst != null)
            return inst.isPowerProvider();
        return false;
    };

    public ConcealMintPowered(Entity concealMint) {
        entity = concealMint;
//        if (entity.getType().is(FWEntityTypeTags.CONCEAL_MINT_EMPOWERER))
//            shouldProvidePower(true);
    }

    public void setEmpoweredSynced(boolean set) {
        setEmpowered(set);
        if (isEmpowered() == set)
            FWNet.sentToTrackingEntity(entity, new SyncConcealMintS2CPacket(this));
    }

    public Entity getEntity() { return entity; }

    public void setEmpowered(boolean set) { empowered = set; }
    public boolean isEmpowered() { return empowered; }

//    public void shouldProvidePower(boolean b) { powerProvider = b; }
    public boolean isPowerProvider() { return entity.getType().is(FWEntityTypeTags.CONCEAL_MINT_EMPOWERER); }

    public void loadFrom(ConcealMintPowered source) { empowered = source.empowered; }

    public void save(CompoundTag tag) {
        tag.putBoolean("Empowered", isEmpowered());
//        tag.putBoolean("isProvider", powerProvider);
    }
    public void load(CompoundTag tag) {
        setEmpowered(tag.getBoolean("Empowered"));
//        powerProvider = tag.getBoolean("IsProvider");
    }

    private void checkConcealMints() {
        var level = entity.level();
        var aabb = entity.getBoundingBox().inflate(5);
        if (!level.isClientSide()) {
            List<LivingEntity> toEmpower = level.getEntitiesOfClass(LivingEntity.class, aabb, p -> p instanceof IConcealMint && p != entity);
            for (LivingEntity plant : toEmpower) {
                var concealMint = ConcealMintPowered.instance(plant);
                if (concealMint != null) {
                    concealMint.setEmpoweredSynced(true);
                }
            }
        }
    }

    private void checkForProvider() {
        var level = entity.level();
        var aabb = entity.getBoundingBox().inflate(5);
        if (!level.isClientSide()) {
            if (entity.tickCount % 20 == 0) {
                List<LivingEntity> check = level.getEntitiesOfClass(LivingEntity.class, aabb, checkForProvider.and(p -> p != entity));
                if (check.isEmpty()) setEmpoweredSynced(false);
            }
        }
    }

    @Nullable public static ConcealMintPowered instance(Entity entity) {
        if (entity instanceof IConcealMint) {
            var cap = entity.getCapability(ConcealMintCap.CAP);
            var opt = cap.resolve();
            if (cap.isPresent())
                return opt.orElseGet(() -> new ConcealMintPowered(entity));
        }
        return null;
    }

    public static void tick(LivingEvent.LivingTickEvent event) {
        var entity = event.getEntity();
        var inst = instance(entity);
        if (inst != null) {
            if (entity.tickCount % 20 == 0) {
                inst.checkForProvider();
                if (inst.isPowerProvider()) {
                    inst.checkConcealMints();
                }
            }
        }
    }
}
