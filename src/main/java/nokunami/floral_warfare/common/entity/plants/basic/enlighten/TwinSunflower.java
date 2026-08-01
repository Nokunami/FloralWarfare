package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.SUNFLOWER;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.TWIN_SUNFLOWER;

public class TwinSunflower extends Sunflower implements IUpgradePlant {

    public TwinSunflower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                .add(FWAttributes.SOLAR_BANK.get(), 64)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override public EntityType<?> getPreUpgradePlant() { return SUNFLOWER.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return TWIN_SUNFLOWER.get(); }

    @Override
    public void sun() {
        super.sun();
        super.sun();
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.twinSunflower, PacketCooldown.twinSunflower)
                .setWithConfig(plantPropertiesConfig().twinSunflower)
                .defaultSleepDelay(30);
    }
}