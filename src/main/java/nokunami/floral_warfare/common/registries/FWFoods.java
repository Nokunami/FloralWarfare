package nokunami.floral_warfare.common.registries;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class FWFoods {
    public static FoodProperties SUNFLOWER_SEED_COOKIE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(1.2F)
            .effect(() -> new MobEffectInstance(MobEffects.HEAL), 1)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 20, 1, false, true), 1)
            .build();

    public static FoodProperties PEA_SOUP = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(1F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0, false, true), 1)
            .build();

    public static FoodProperties POP_OTATO_CHIP = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(1.1F)
//            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0, false, true), 1)
            .build();
}
