package nokunami.floral_warfare.common.statusBuff;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

import java.util.List;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class ChilledBuffStatus extends BuffStatus {

    public ChilledBuffStatus() {
        super(MobEffectCategory.HARMFUL, 9154528);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, "fe7f7300-c0d7-4c5f-a526-773bb2ca9f3c", -0.15F, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amp) {
        int i = entity.getTicksFrozen();
        if (entity.tickCount % 30 == 0 ) {
//            entity.setTicksFrozen(Math.min(500, i + 100));
            entity.setTicksFrozen(Mth.clamp(i + 100, 0, entity.getTicksRequiredToFreeze() + 100));
            entity.clearFire();
            entity.invulnerableTime = 0;
        }
        if (entity.tickCount % 15 == 0)
            particleUtil(entity.level(), ParticleTypes.SNOWFLAKE, entity.position()).speed(0).spread(true, entity, UniformInt.of(2, 3));
    }

    @Override public List<ItemStack> getCurativeItems() { return List.of(); }
}
