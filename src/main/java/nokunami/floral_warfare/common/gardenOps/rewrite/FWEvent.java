package nokunami.floral_warfare.common.gardenOps.rewrite;

import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWRegistries;

import javax.annotation.Nullable;

//public abstract class FWEvent {
//    private final ServerLevel level;
//    String eventId;
//
//    public FWEvent(ServerLevel serverLevel) {
//        level = serverLevel;
//    }
//
//    public Level level() { return level; }
//    public ServerLevel serverLevel() { return level; }
//
//    public abstract void save(CompoundTag tag);
//    public abstract void load(CompoundTag tag);
//
//    public abstract void pauseAndSave(CompoundTag tag);
//
//    public abstract void tick();
//
//    @Nullable
//    public ResourceLocation getKey() { return FWRegistries.fwEvents().getKey(this); }
//
//    public String getOrCreateDescriptionId() { return eventId != null ? eventId : Util.makeDescriptionId("floral_warfare_event", FWRegistries.fwEvents().getKey(this)); }
//
//    public Component getDescription() { return Component.translatable(getOrCreateDescriptionId()); }
//}