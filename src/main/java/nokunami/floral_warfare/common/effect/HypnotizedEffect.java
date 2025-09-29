package nokunami.floral_warfare.common.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public class HypnotizedEffect extends MobEffect {
    private int duration = -1;

    public HypnotizedEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        if (entity instanceof Mob mob && (mob.getTarget() instanceof Player || mob.getTarget() instanceof AbstractPlant)) {
            mob.setTarget(null);
            mob.goalSelector.addGoal(0, new NearestAttackableTargetGoal<>(mob, Mob.class, false, c -> c instanceof Enemy));
            if (duration == 1) {
                mob.goalSelector.removeGoal(new NearestAttackableTargetGoal<>(mob, Mob.class, false, c -> c instanceof Enemy && !(c instanceof AbstractPlant)));
            }
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        this.duration = duration;
        return duration > 0;
    }
}
