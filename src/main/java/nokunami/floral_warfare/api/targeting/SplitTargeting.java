package nokunami.floral_warfare.api.targeting;

import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public interface SplitTargeting {
    @Nullable
    LivingEntity getSecondTarget();

    boolean hasSecondTarget();
}
