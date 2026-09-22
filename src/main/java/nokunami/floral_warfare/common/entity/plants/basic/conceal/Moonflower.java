package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Moonflower extends AbstractSunProducer implements IConcealMint {

    public Moonflower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(FWAttributes.SOLAR_BANK.get(), 32)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public void sun() {
        if (isEmpowered()) {
            super.sun();
            super.sun();
        } else {
            super.sun();
        }
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().moonflower)
                .eyeHeight(0.275)
                ;
    }

    @Override public ConcealMintPowered getConcealMint() { return ConcealMintPowered.instance(this); }
}
