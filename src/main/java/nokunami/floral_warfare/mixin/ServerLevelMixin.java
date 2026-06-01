//package nokunami.floral_warfare.mixin;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Holder;
//import net.minecraft.core.RegistryAccess;
//import net.minecraft.core.SectionPos;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.server.MinecraftServer;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.server.level.progress.ChunkProgressListener;
//import net.minecraft.util.profiling.ProfilerFiller;
//import net.minecraft.world.RandomSequences;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.dimension.DimensionType;
//import net.minecraft.world.level.dimension.LevelStem;
//import net.minecraft.world.level.storage.DimensionDataStorage;
//import net.minecraft.world.level.storage.LevelStorageSource;
//import net.minecraft.world.level.storage.ServerLevelData;
//import net.minecraft.world.level.storage.WritableLevelData;
//import nokunami.floral_warfare.common.gardenOps.FWServerLevelAccessor;
//import nokunami.floral_warfare.common.gardenOps.GardenRaid;
//import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
//import nokunami.floral_warfare.common.gardenOps.PoiSearcher;
//import nokunami.floral_warfare.common.tag.FWPoiTags;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.Shadow;
//import org.spongepowered.asm.mixin.Unique;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//
//import javax.annotation.Nullable;
//import java.util.List;
//import java.util.concurrent.Executor;
//import java.util.function.BooleanSupplier;
//import java.util.function.Supplier;
//
//import static nokunami.floral_warfare.common.gardenOps.GardenRaid.VALID_RAID_RADIUS_SQR;
//
//@Mixin(ServerLevel.class)
//public abstract class ServerLevelMixin extends Level implements FWServerLevelAccessor {
//
//    @Shadow
//    public abstract DimensionDataStorage getDataStorage();
//
//    @Shadow public abstract ServerLevel getLevel();
//
//    @Unique
//    public GardenRaidSavedData FW$gardenRaids;
//
//    public ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dim, RegistryAccess access, Holder<DimensionType> dimType, Supplier<ProfilerFiller> profiler, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
//        super(levelData, dim, access, dimType, profiler, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
//    }
//
//    @Inject(method = "<init>", at = @At("TAIL"))
//    public void initGardenRaids(MinecraftServer server, Executor dispatcher, LevelStorageSource.LevelStorageAccess access, ServerLevelData levelData, ResourceKey dim, LevelStem levelStem, ChunkProgressListener progressListener, boolean pIsDebug, long pBiomeZoomSeed, List pCustomSpawners, boolean pTickTime, RandomSequences pRandomSequences, CallbackInfo ci) {
////        FW$gardenRaids = getDataStorage().computeIfAbsent(
////                (tag) -> GardenRaidSavedData.load(getLevel(), tag),
////                () -> new GardenRaidSavedData(getLevel()),
////                GardenRaidSavedData.getFileId(dimensionTypeRegistration()));
//        FW$gardenRaids = GardenRaidSavedData.manage(getDataStorage(), getLevel(), dimensionTypeRegistration());
//    }
//
//    public boolean FW$isGarden(BlockPos pos) { return this.FW$isCloseToGarden(pos, 1); }
//    public boolean FW$isGarden(SectionPos pos) { return this.FW$isGarden(pos.center()); }
//
//    public boolean FW$isCloseToGarden(BlockPos pos, int sections) {
//        return sections <= 6 && FW$sectionsToGarden(SectionPos.of(pos)) <= sections;
//    }
//
//    public int FW$sectionsToGarden(SectionPos pos) {
//        return PoiSearcher.getSectionDistance(getLevel(), p -> p.is(FWPoiTags.GARDEN_POI), pos);
//    }
//
//    @Override public GardenRaidSavedData FW$getGardenRaids() { return FW$gardenRaids; }
//
//    @Override
//    public @Nullable GardenRaid FW$getGardenRaidAt(BlockPos pos) {
//        return FW$gardenRaids.getNearbyRaid(pos, VALID_RAID_RADIUS_SQR);
//    }
//
//    @Override
//    public boolean FW$isGardenInvaded(BlockPos pos) { return FW$getGardenRaidAt(pos) != null; }
//
//    @Inject(method = "tick", at = @At("TAIL"))
//    public void floralWarfare$tick(BooleanSupplier pHasTimeLeft, CallbackInfo ci) {
//        ProfilerFiller profilerfiller = getProfiler();
//
//        profilerfiller.popPush("garden_raid");
//        FW$gardenRaids.tick();
//    }
//}
