package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;

public class PrimalPeashooter extends AbstractPeashooter {

    public PrimalPeashooter(EntityType<? extends Peashooter> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(50, 8, 8)
                ;
    }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
    }
}