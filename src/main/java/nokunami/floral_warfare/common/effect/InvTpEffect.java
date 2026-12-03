package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class InvTpEffect extends MobEffect {
    int tick;

    public InvTpEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        if (pLivingEntity.onGround()) {
            if (tick++ > 10) pLivingEntity.removeEffect(this);
        }
    }
}
