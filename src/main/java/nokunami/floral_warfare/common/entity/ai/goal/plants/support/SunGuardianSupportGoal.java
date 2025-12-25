package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Curendula;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

public class SunGuardianSupportGoal extends NearestAttackableTargetGoal<Mob> {
    Curendula guardian;

    public SunGuardianSupportGoal(Curendula sunGuardian) {
        super(sunGuardian, Mob.class, true, (entity) -> entity.getLastHurtByMob() instanceof BasePlant);
        guardian = sunGuardian;
    }

    @Override
    public boolean canUse() {
        return guardian.canPerformActions();
    }

    @Override
    public boolean canContinueToUse() {
        return guardian.getSolarBank() > 0;
    }

    @Override
    public void tick() {
        if (target != null) {
            if (guardian.getSolarBank() > 0) {
                guardian.setSolarBank(guardian.getSolarBank() - 1);
                if (guardian.tickCount % 30 == 0) {
                    guardian.particleType = 1;
                    guardian.sendParticlesEvent();
                    MobUtil.customHurt(target, FWDamageTypes.ENLIGHTEN, 5);
                }
            }
        }
    }
}