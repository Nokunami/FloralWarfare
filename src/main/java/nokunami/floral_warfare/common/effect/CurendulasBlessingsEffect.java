package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.api.util.EffectUtil;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CurendulasBlessingsEffect extends MobEffect {
    private int lastDuration = -1;

    public CurendulasBlessingsEffect() {
        super(MobEffectCategory.BENEFICIAL, 16755200);
//        addAttributeModifier(Attributes.ATTACK_DAMAGE, "6b7b1dfe-690c-41f7-84d9-11543569a350", 0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ATTACK_SPEED, "da07607c-0664-4924-a411-b5f11314a55e", 0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, "0a7bc6f2-8f52-4f19-9ded-162bba135219", 0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR, "a59a53b9-2f93-4111-8889-7f3fcfcfa977", 0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR_TOUGHNESS, "1483d00a-0b8b-4187-be10-8dfc7e8837ce", 0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        boolean b;
        int k = 100 >> amp;
        if (k > 0) b = lastDuration % k == 0;
        else b = true;
        if (b && entity.getHealth() < entity.getMaxHealth()) {
            entity.heal(1);
        }
        if (lastDuration == 1) {
            EffectUtil.clearEffects(entity);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        lastDuration = duration;
        return true;
    }

    @Override
    public List<ItemStack> getCurativeItems() { return List.of(); }
}
