package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.registries.FWEffects;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FrozenEffect extends MobEffect {
    private int duration = -1;

    public FrozenEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890", -1F, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890", -1F, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.FLYING_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890", -10F, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        this.addAttributeModifier(Attributes.JUMP_STRENGTH, "7107DE5E-7CE8-4030-940E-514C1F160890", 10F, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        super.applyEffectTick(entity, amp);
        if (this.duration == 1) {
            entity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 0, 300, false, false), entity);
        }
        int i = entity.getTicksFrozen();
        entity.setTicksFrozen(Math.min(entity.getTicksRequiredToFreeze(), i + 1));
        entity.clearFire();
        entity.setJumping(false);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        this.duration = duration;
        return duration > 0;
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return List.of();
    }
}
