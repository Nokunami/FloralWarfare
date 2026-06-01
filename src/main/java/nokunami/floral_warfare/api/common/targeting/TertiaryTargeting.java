package nokunami.floral_warfare.api.common.targeting;

import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public interface TertiaryTargeting extends SecondaryTargeting {

    @Nullable
    LivingEntity getThirdTarget();

    void setThirdTarget(LivingEntity entity);

    boolean hasThirdTarget();
}
