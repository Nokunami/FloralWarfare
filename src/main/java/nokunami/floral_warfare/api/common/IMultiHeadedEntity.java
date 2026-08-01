package nokunami.floral_warfare.api.common;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.portal.PortalInfo;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

public interface IMultiHeadedEntity {
    CompoundTag tempData = new CompoundTag();

//    float getHeadXRot(int head);

//    float getHeadYRot(int head);

//    int getAltTarget(int head);

//    void setAltTarget(int pTargetOffset, int pNewId);

//    LivingEntity getAltTarget(int head);

//    void setAltTarget(int head, LivingEntity target);

//    List<LivingEntity> getAltTargets();

    PlantPartEntity[] getAllHeads();
    default PlantPartEntity getHeads(int head) { return getAllHeads()[head]; }
    default void setHeads(int head, PlantPartEntity entity) { getAllHeads()[head] = entity; }

    default void reviveMultiHeads(float healAmount) {
        for (PlantPartEntity head : getAllHeads())
            if (head != null) head.revivePlant(healAmount);
    }

    default void tameMultiHeads(Player player) {
        for (PlantPartEntity head : getAllHeads())
            if (head != null) head.tame(player);
    }

    default CompoundTag getTempData() { return tempData; }

    default void saveMultiHeadData(CompoundTag tag, boolean isTamed, boolean isBaby) {
        for (PlantPartEntity head : getAllHeads()) {
            if (head != null)
                tag.put("Head" + head.getHeadId(), head.savePartToPacket(isTamed, isBaby));
        }
    }

    default void loadMultiHeadData(CompoundTag tag) {
        for (int i = 0; i < getAllHeads().length; i++) {
            var s = "Head" + i;
            var sd = tag.get(s);
            if (sd != null) getTempData().put(s, sd);
        }
    }

    default void removeHeads(Entity.RemovalReason reason) {
        for (PlantPartEntity part : getAllHeads()) if (part != null) part.remove(reason);
    }

    default void dieHeads(DamageSource source) {
        for (PlantPartEntity part : getAllHeads()) if (part != null) part.die(source);
    }

    default void restoreDuringTP(Entity[] parts, PortalInfo portalInfo, ServerLevel destination) {
        for (int i = 0; i < parts.length; i++) {
            if (parts[i] != null) {
                parts[i].restoreFrom(getHeads(i));
                parts[i].moveTo(portalInfo.pos.x, portalInfo.pos.y, portalInfo.pos.z, portalInfo.yRot, parts[i].getXRot());
                parts[i].setDeltaMovement(portalInfo.speed);
                destination.addDuringTeleport(parts[i]);
            }
        }
    }

    default void removeAfterChangingDimHeads() {
        for (PlantPartEntity part : getAllHeads())
            if (part != null) part.removeAfterChangingDimensionsPublic();
    }

    default void handlePartEntityPortal() {
    }
}
