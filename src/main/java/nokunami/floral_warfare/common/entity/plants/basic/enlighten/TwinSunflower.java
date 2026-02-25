package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class TwinSunflower extends Sunflower implements IUpgradePlant {

    public TwinSunflower(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.twinSunflower);
        setDefaultSleepDelay(30);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                ;
    }

    @Override
    public void dropSun() {
        super.dropSun();
        super.dropSun();
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        setSolarBank(getSolarBank());
        return super.extraData(type);
    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(15);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.SUNFLOWER.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.TWIN_SUNFLOWER.get();
    }
}
