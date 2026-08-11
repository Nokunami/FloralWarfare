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
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Sunflower extends AbstractSunProducer {

    public Sunflower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

//    @Override
//    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        if (isBaby()) return EntityDimensions.scalable(0.6F, 0.8F);
//        return super.getDimensions(pose);
//    }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(FWAttributes.SOLAR_BANK.get(), 32)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        return super.mobInteract(player, hand);
    }

    @Override
    public PlantInfo plantProperties() {
        return super.plantProperties()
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