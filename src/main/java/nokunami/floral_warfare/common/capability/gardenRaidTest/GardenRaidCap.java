package nokunami.floral_warfare.common.capability.gardenRaidTest;

//public class GardenRaidCap implements ICapabilityProvider, ICapabilitySerializable<CompoundTag> {
//    public static ResourceLocation ID = id("test_garden_raid_capability");
//    public static Capability<TestGardenRaid> CAP = CapabilityManager.get(new CapabilityToken<>() { });
//    private TestGardenRaid cap = null;
//    private final LazyOptional<TestGardenRaid> opt = LazyOptional.of(this::create);
//    private final ServerLevel level;
//
//    public GardenRaidCap(ServerLevel serverLevel) { level = serverLevel; }
//
//    private TestGardenRaid create() { return cap == null ? cap = new TestGardenRaid(level) : cap; }
//
//    @Override
//    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
//        return getCapability(cap);
//    }
//
//    @Override
//    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap) {
//        return cap == CAP ? opt.cast() : LazyOptional.empty();
//    }
//
//    @Override
//    public CompoundTag serializeNBT() {
//        CompoundTag tag = new CompoundTag();
//        create().save(tag);
//        return tag;
//    }
//
//    @Override
//    public void deserializeNBT(CompoundTag nbt) {
//        create().load(nbt);
//    }
//
//
//    public static void addCap(AttachCapabilitiesEvent<ServerLevel> event) {
//        if (!event.getObject().isClientSide) {
//            if (!event.getObject().getCapability(CAP).isPresent()) {
//                event.addCapability(ID, new GardenRaidCap(event.getObject()));
//                FloralWarfare.LOGGER.info("added garden raid capability.");
//            }
//        }
//    }
//}
