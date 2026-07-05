package nokunami.floral_warfare.api.event.entity.living;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingEvent;

public class LivingChangeSunTargetEvent extends LivingEvent {
    private final LivingChangeTargetEvent.ILivingTargetType targetType;
    private final LivingEntity originalTarget;
    private LivingEntity newTarget;

    public LivingChangeSunTargetEvent(LivingEntity entity, LivingEntity originalTarget, LivingChangeTargetEvent.ILivingTargetType targetType) {
        super(entity);
        this.originalTarget = originalTarget;
        this.newTarget = originalTarget;
        this.targetType = targetType;
    }

    /**
     * {@return the new target of this entity.}
     */
    public LivingEntity getNewTarget()
    {
        return newTarget;
    }

    /**
     * Sets the new target this entity shall have.
     * @param newTarget The new target of this entity.
     */
    public void setNewTarget(LivingEntity newTarget)
    {
        this.newTarget = newTarget;
    }

    /**
     * {@return the living target type.}
     */
    public LivingChangeTargetEvent.ILivingTargetType getTargetType()
    {
        return targetType;
    }

    /**
     * {@return the original entity MC intended to use as a target before firing this event.}
     */
    public LivingEntity getOriginalTarget()
    {
        return originalTarget;
    }
}
