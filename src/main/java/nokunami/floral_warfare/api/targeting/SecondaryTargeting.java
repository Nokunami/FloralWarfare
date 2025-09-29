package nokunami.floral_warfare.api.targeting;

import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public interface SecondaryTargeting {
    @Nullable
    LivingEntity getSecondTarget();

    void setSecondTarget(LivingEntity entity);

    boolean hasSecondTarget();
}
