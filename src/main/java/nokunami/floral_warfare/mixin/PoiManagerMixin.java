//package nokunami.floral_warfare.mixin;
//
//import com.mojang.datafixers.DataFixer;
//import com.mojang.serialization.Codec;
//import net.minecraft.core.RegistryAccess;
//import net.minecraft.tags.PoiTypeTags;
//import net.minecraft.util.datafix.DataFixTypes;
//import net.minecraft.world.entity.ai.village.poi.PoiManager;
//import net.minecraft.world.entity.ai.village.poi.PoiSection;
//import net.minecraft.world.level.LevelHeightAccessor;
//import net.minecraft.world.level.chunk.storage.SectionStorage;
//import nokunami.floral_warfare.common.gardenOps.FWPoiManager;
//import nokunami.floral_warfare.common.gardenOps.FWPoiSection;
//import nokunami.floral_warfare.common.gardenOps.GardenLocator;
//import nokunami.floral_warfare.common.tag.FWPoiTags;
//import org.spongepowered.asm.mixin.Final;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.Shadow;
//
//import java.nio.file.Path;
//import java.util.Optional;
//import java.util.function.Function;
//
//@Mixin(PoiManager.class)
//public class PoiManagerMixin extends SectionStorage<FWPoiSection> implements FWPoiManager {
//
//    public PoiManagerMixin(Path pFolder, Function<Runnable, Codec<FWPoiSection>> pCodec, Function<Runnable, FWPoiSection> pFactory, DataFixer pFixerUpper, DataFixTypes pType, boolean pSync, RegistryAccess pRegistryAccess, LevelHeightAccessor pLevelHeightAccessor) {
//        super(pFolder, pCodec, pFactory, pFixerUpper, pType, pSync, pRegistryAccess, pLevelHeightAccessor);
//    }
//
//    @Override
//    public boolean FW$isGardenCenter(long pChunkPos) {
//        Optional<FWPoiSection> optional = this.get(pChunkPos);
//        return optional == null ? false : optional.map((p_217883_) -> {
//            return p_217883_.getRecords((p_217927_) -> {
//                return p_217927_.is(FWPoiTags.GARDEN_POI);
//            }, GardenLocator.Occupancy.ANY).findAny().isPresent();
//        }).orElse(false);
//    }
//}
