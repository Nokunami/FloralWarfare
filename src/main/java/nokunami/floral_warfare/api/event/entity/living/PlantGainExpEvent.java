package nokunami.floral_warfare.api.event.entity.living;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import nokunami.floral_warfare.FWHooks;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

/**
 * PlantGainExpEvent is fired just before a plant gains experience.<br>
 * <br>
 * This event is fired via the {@link FWHooks#onPlantExpGain(AbstractPlant, int)}.<br>
 * <br>
 * {@link #plant} contains the Plant that gained exp. <br>
 * {@link #expIn} contains the original exp amount that will be added to the Plant. <br>
 * {@link #expNew} contains the modifiable exp that will be added to the Plant. <br>
 * <br>
 * This event is {@link Cancelable}.<br>
 * If this event is canceled, the Plant will not gain any exp.<br>
 **/
public class PlantGainExpEvent extends LivingEvent {
    private final AbstractPlant plant;
    private final int expIn;
    private int expNew;

    public PlantGainExpEvent(AbstractPlant entity, int incomingExp) {
        super(entity);
        plant = entity;
        expIn = incomingExp;
        expNew = incomingExp;
    }

    /**
     * @return The plant that gained exp.
     */
    public AbstractPlant getPlant()  { return plant; }

    /**
     * @return the original incoming experience.
     */
    public int getOriginalIncomingExp()  { return expIn; }

    /**
     * @return the incoming experience.
     */
    public int getIncomingExp()  { return expNew; }

    /**
     * Modify incoming experience.
     */
    public void setIncomingExp(int exp)  { expNew = exp; }
}