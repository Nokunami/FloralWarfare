package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ChilledEffect extends MobEffect {

    public ChilledEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890", -0.15F, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amp) {
        int i = entity.getTicksFrozen();
        if (entity.tickCount % 30 == 0 ) {
            entity.setTicksFrozen(Math.min(500, i + 100));
            entity.clearFire();
            entity.invulnerableTime = 0;
        }
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return true;
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return List.of();
    }
}
