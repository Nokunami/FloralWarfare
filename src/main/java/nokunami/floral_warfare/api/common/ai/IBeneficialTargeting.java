package nokunami.floral_warfare.api.common.ai;

import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public interface IBeneficialTargeting {

    /**
     * Used by support plants. (for example, Sunflower for healing)
     * @return the target.
     */
    @Nullable LivingEntity getAllyTarget();

    /**
     * Used by support plants. (for example, Sunflower for healing)
     * @param target set target for unconditional support.
     */
    void setAllyTarget(@Nullable LivingEntity target);
}
