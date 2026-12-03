package nokunami.floral_warfare.common.statusBuff;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.registries.FWParticles;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SpookedBuffStatus extends BuffStatus {
    public SpookedBuffStatus() { super(MobEffectCategory.HARMFUL, 9154528); }

    @Override
    public void applyEffectTick(LivingEntity livingEntity, int amp) {
        if (livingEntity.tickCount % 15 == 0)
            particleUtil(livingEntity.level(), FWParticles.SPOOK_SPIRIT, livingEntity.position()).speed(0).spread(true, livingEntity, UniformInt.of(2, 3));
    }
}