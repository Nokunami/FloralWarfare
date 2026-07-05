package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FloralCheerEffect extends MobEffect {

    public FloralCheerEffect() {
        super(MobEffectCategory.BENEFICIAL, 9154528);
//        addAttributeModifier(Attributes.ATTACK_DAMAGE, "6b7b1dfe-690c-41f7-84d9-11543569a350", 0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.ATTACK_SPEED, "da07607c-0664-4924-a411-b5f11314a55e", 0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "0a7bc6f2-8f52-4f19-9ded-162bba135219", 0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, "0a7bc6f2-8f52-4f19-9ded-162bba135219", 0.1D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR, "a59a53b9-2f93-4111-8889-7f3fcfcfa977", 0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL);
//        addAttributeModifier(Attributes.ARMOR, "38960677-b39d-4e7a-b51e-83fe00924211", 4D, AttributeModifier.Operation.ADDITION);
//        addAttributeModifier(Attributes.ARMOR_TOUGHNESS, "1483d00a-0b8b-4187-be10-8dfc7e8837ce", 0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        if (entity instanceof BasePlant plant) {
//            plant.setTempMorale(25 * amp);
            plant.setTempMorale(25);
//            if (plant instanceof ISolarPower sun && plant.tickCount % Mth.clamp(120 - (amp * 10), 2, 500) == 0) {
//                sun.setSolarBank(Mth.clamp(sun.getSolarBank() + 1, 0, sun.getMaxSolarBank()));
//            }
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        return true;
    }

    @Override
    public List<ItemStack> getCurativeItems() { return List.of(); }
}
