//package nokunami.floral_warfare.mixin;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Holder;
//import net.minecraft.core.RegistryAccess;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.util.profiling.ProfilerFiller;
//import net.minecraft.world.entity.raid.Raids;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.WorldGenLevel;
//import net.minecraft.world.level.dimension.DimensionType;
//import net.minecraft.world.level.storage.DimensionDataStorage;
//import net.minecraft.world.level.storage.WritableLevelData;
//import nokunami.floral_warfare.common.entity.gardenOps.GardenInvasions;
//import nokunami.floral_warfare.common.entity.gardenOps.GardenOpsEvent;
//import nokunami.floral_warfare.mixin.accessor.ServerLevelAccessor;
//import org.jetbrains.annotations.Nullable;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.Shadow;
//import org.spongepowered.asm.mixin.Unique;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//
//import java.util.function.BooleanSupplier;
//import java.util.function.Supplier;
//
//@Mixin(ServerLevel.class)
//public abstract class ServerLevelMixin extends Level implements ServerLevelAccessor {
//    @Shadow
//    public abstract DimensionDataStorage getDataStorage();
//
//    @Shadow
//    public abstract ServerLevel getLevel();
//
//    @Unique
//    public GardenInvasions floralWarfare$gardenInvasions;
//
//    protected ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dim, RegistryAccess access, Holder<DimensionType> dimType, Supplier<ProfilerFiller> profiler, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
//        super(levelData, dim, access, dimType, profiler, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
//        this.floralWarfare$gardenInvasions = getDataStorage().computeIfAbsent((p_184095_) ->
//                GardenInvasions.load(getLevel(), p_184095_),
//                () -> new GardenInvasions(getLevel()),
//                GardenInvasions.getFileId(this.dimensionTypeRegistration()));
//    }
//
//    @Override
//    public GardenInvasions floralWarfare$getGardenInvasions() {
//        return floralWarfare$gardenInvasions;
//    }
//
//    @Override
//    public @Nullable GardenOpsEvent floralWarfare$getGardenInvasionAt(BlockPos pos) {
//        return floralWarfare$gardenInvasions.getNearbyRaid(pos, 9216);
//    }
//
//    @Override
//    public boolean floralWarfare$isGardenInvaded(BlockPos pos) {
//        return this.floralWarfare$getGardenInvasionAt(pos) != null;
//    }
//
//    @Inject(method = "tick", at = @At("TAIL"))
//    public void floralWarfare$tick(BooleanSupplier pHasTimeLeft, CallbackInfo ci) {
//        ProfilerFiller profilerfiller = this.getProfiler();
//
//        profilerfiller.popPush("raid");
//        this.floralWarfare$gardenInvasions.tick();
//    }
//}
