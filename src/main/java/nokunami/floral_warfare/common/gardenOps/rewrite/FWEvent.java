package nokunami.floral_warfare.common.gardenOps.rewrite;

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