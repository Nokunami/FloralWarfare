package nokunami.floral_warfare.common.effect;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import java.util.List;

public class AilmentEffect extends MobEffect {

    public AilmentEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amp) {
        if (entity.tickCount % Mth.clamp(25/(amp + 1), 1, 25) == 0) {
            MobUtil.customHurt(entity, FWDamageTypes.AIL, 1);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        return true;
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return List.of();
    }
}
