package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Sunflower extends AbstractSunProducer {

    public Sunflower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(FWAttributes.SOLAR_BANK.get(), 32)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().sunflower)
                .defaultSleepDelay(40)
                .babyBb(EntityDimensions.scalable(0.6F, 0.8F))
                ;
    }

    @Override
    public AbstractPlant extraData(AbstractPlant transformingInto) {
        if (transformingInto instanceof TwinSunflower twin)
            SolarBank.instance(twin).copyFrom(getBank());
        return super.extraData(transformingInto);
    }
}