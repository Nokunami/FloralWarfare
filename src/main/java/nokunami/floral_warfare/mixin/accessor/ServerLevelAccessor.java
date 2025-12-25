package nokunami.floral_warfare.mixin.accessor;

import net.minecraft.core.BlockPos;
import nokunami.floral_warfare.common.entity.gardenOps.GardenInvasions;
import nokunami.floral_warfare.common.entity.gardenOps.GardenOpsEvent;
import org.spongepowered.asm.mixin.Unique;

import javax.annotation.Nullable;

//@Mixin(ServerLevel.class)
public interface ServerLevelAccessor {

    @Unique
    GardenInvasions floralWarfare$getGardenInvasions();

    @Unique
    @Nullable
    GardenOpsEvent floralWarfare$getGardenInvasionAt(BlockPos pos);

    @Unique
    boolean floralWarfare$isGardenInvaded(BlockPos pos);
}
