package nokunami.floral_warfare.api.event.entity.living;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Cancelable;
import nokunami.floral_warfare.FWHooks;

/**
 * This event allows you to change the ally target an entity has. <br>
 * <br>
 * This event is fired via the {@link FWHooks#onLivingChangeAllyTarget(LivingEntity, LivingEntity, LivingChangeTargetEvent.ILivingTargetType)}<br>
 * <br>
 * {@link #getOriginalTarget()} returns the target that should originally be set.
 * The return value cannot be affected by calling {@link #setNewTarget(LivingEntity)}.<br>
 * {@link #getNewTarget()} returns the new target that this entity will have.
 * The return value can be affected by calling {@link #setNewTarget(LivingEntity)}.<br>
 * {@link #getTargetType()} returns the target type that caused the change of targets.<br>
 * <br>
 * This event is {@link net.minecraftforge.eventbus.api.Cancelable}.<br>
 * <br>
 * If you cancel this event, the target will not be changed and it will stay the same.
 * <br>
 * This event does not have a result. {@link HasResult}<br>
 * <br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}.
 */
@Cancelable
public class LivingChangeAllyTargetEvent extends LivingEvent {
    private final LivingChangeTargetEvent.ILivingTargetType targetType;
    private final LivingEntity originalTarget;
    private LivingEntity newTarget;

    public LivingChangeAllyTargetEvent(LivingEntity entity, LivingEntity originalTarget, LivingChangeTargetEvent.ILivingTargetType targetType) {
        super(entity);
        this.originalTarget = originalTarget;
        this.newTarget = originalTarget;
        this.targetType = targetType;
    }

    /**
     * @return the new target of this entity.
     */
    public LivingEntity getNewTarget() { return newTarget; }

    /**
     * Sets the new target this entity shall have.
     * @param target The new target of this entity.
     */
    public void setNewTarget(LivingEntity target) { newTarget = target; }

    /**
     * @return the living target type.
     */
    public LivingChangeTargetEvent.ILivingTargetType getTargetType() { return targetType; }

    /**
     * @return the original entity MC intended to use as a target before firing this event.
     */
    public LivingEntity getOriginalTarget() { return originalTarget; }
}