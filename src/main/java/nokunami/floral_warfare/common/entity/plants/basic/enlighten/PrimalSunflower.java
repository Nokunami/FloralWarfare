package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;

public class PrimalSunflower extends Sunflower{

    public PrimalSunflower(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(FWAttributes.SOLAR_BANK.get(), 64)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
    }

    @Override
    public void preAction() {
        if (isAct()) super.preAction();
        if (getMaxLevel() > 0) {
            boolean chanceToSpawn2 = Mth.randomBetweenInclusive(random, 0, 50 - (Mth.clamp((getExp() / getMaxLevel()), 0, 1) * 45)) == 0 && getExp() > 0;
            if (chanceToSpawn2) setDoubleSun(true);
        }
        broadcastSyncedActionsEvent();
    }
}