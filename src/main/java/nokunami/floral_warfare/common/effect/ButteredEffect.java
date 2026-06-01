package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ButteredEffect extends MobEffect {

    public ButteredEffect() {
        super(MobEffectCategory.HARMFUL, 16777045);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "6b7b1dfe-690c-41f7-84d9-11543569a350", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.ATTACK_SPEED, "da07607c-0664-4924-a411-b5f11314a55e", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.FLYING_SPEED, "0a7bc6f2-8f52-4f19-9ded-162bba135219", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR, "a59a53b9-2f93-4111-8889-7f3fcfcfa977", 0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR_TOUGHNESS, "1483d00a-0b8b-4187-be10-8dfc7e8837ce", 0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

//    @Override
//    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
//        super.applyEffectTick(pLivingEntity, pAmplifier);
//    }
}