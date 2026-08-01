package nokunami.floral_warfare.common.statusBuff;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public class HypnotizedBuffStatus extends BuffStatus {
    private int duration = -1;

    public HypnotizedBuffStatus() { super(MobEffectCategory.HARMFUL, 9154528); }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        if (entity instanceof Mob mob && (mob.getTarget() instanceof Player || mob.getTarget() instanceof BasePlant)) {
            mob.goalSelector.addGoal(0, new NearestAttackableTargetGoal<>(mob, Mob.class, false, c -> c instanceof Enemy));
            if (duration == 0) {
                mob.goalSelector.removeGoal(new NearestAttackableTargetGoal<>(mob, Mob.class, false, c -> c instanceof Enemy && !(c instanceof BasePlant)));
            }
        }
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amp) {
        this.duration = duration;
        return duration > 0;
    }
}
