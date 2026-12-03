package nokunami.floral_warfare.api.common;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.PortalInfo;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.util.ITeleporter;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.ids.InteractionIds;

public interface IMultiHeadedEntity {
    CompoundTag tempData = new CompoundTag();

    private <T extends AbstractPlant> T self() { return (T) this; }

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
    
    default Entity changeDimensionsMultiHeadEntity(Level level, ServerLevel destination, ITeleporter teleporter) {
        var parent = self();
        if (!ForgeHooks.onTravelToDimension(parent, destination.dimension())) return null;
        if (level instanceof ServerLevel && !parent.isRemoved()) {
            level.getProfiler().push("changeDimension");
            parent.unRide();
            level.getProfiler().push("reposition");
            for (PlantPartEntity head : getAllHeads()) {
                if (head != null && head.getPortalEntrancePos() != null) {
                    parent.setPortalEntrancePos(head.getPortalEntrancePos());
                    break;
                }
            }
            PortalInfo portalinfo = teleporter.getPortalInfo(parent, destination, parent::findDimEntryPoint);
            if (portalinfo == null) {
                return null;
            } else {
                Entity transportedEntity = teleporter.placeEntity(parent, (ServerLevel) level, destination, parent.getYRot(), spawnPortal -> { //Forge: Start vanilla logic
                    level.getProfiler().popPush("reloading");
                    Entity entity = parent.getType().create(destination);
                    Entity[] parts = new Entity[] {null, null};
                    for (PlantPartEntity head : getAllHeads()) {
                        if (head != null)
                            parts[head.getHeadId()] = head.getType().create(destination);
                    }

                    if (entity != null) {
                        entity.restoreFrom(parent);
                        entity.moveTo(portalinfo.pos.x, portalinfo.pos.y, portalinfo.pos.z, portalinfo.yRot, entity.getXRot());
                        entity.setDeltaMovement(portalinfo.speed);
                        destination.addDuringTeleport(entity);
                        if (spawnPortal && destination.dimension() == Level.END) ServerLevel.makeObsidianPlatform(destination);
                        restoreDuringTP(parts, portalinfo, destination);
                    }
                    return entity;
                }); //Forge: End vanilla logic

                parent.removeAfterChangingDims();
                level.getProfiler().pop();
                ((ServerLevel) level).resetEmptyTime();
                destination.resetEmptyTime();
                level.getProfiler().pop();
                return transportedEntity;
            }
        } else {
            return null;
        }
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
            if (part != null) part.removeAfterChangingDims();
    }

    default InteractionResult switchHeadsAggroState(Player player) {
        boolean shouldAttackOnSight = self().shouldAttackOnSight();
        self().setAttackOnSight(!shouldAttackOnSight);
        self().setTarget(null);
        if (!shouldAttackOnSight) player.displayClientMessage(Component.translatable(InteractionIds.plantAggroTrue.id()), true);
        else player.displayClientMessage(Component.translatable(InteractionIds.plantAggroFalse.id()), true);

        for (PlantPartEntity part : getAllHeads())
            if (part != null) {
                part.setAttackOnSight(!shouldAttackOnSight);
                part.setTarget(null);
            }
        return InteractionResult.SUCCESS;
    }

    default void handlePartEntityPortal() {
    }
}
