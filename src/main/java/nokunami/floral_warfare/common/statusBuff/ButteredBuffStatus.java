package nokunami.floral_warfare.common.statusBuff;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ButteredBuffStatus extends BuffStatus {

    public ButteredBuffStatus() {
        super(MobEffectCategory.HARMFUL, 16777045);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "6b7b1dfe-690c-41f7-84d9-11543569a350", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.ATTACK_SPEED, "da07607c-0664-4924-a411-b5f11314a55e", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.FLYING_SPEED, "0a7bc6f2-8f52-4f19-9ded-162bba135219", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }
}