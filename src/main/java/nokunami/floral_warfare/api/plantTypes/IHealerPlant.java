package nokunami.floral_warfare.api.plantTypes;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.IPlantAction;
import nokunami.floral_warfare.api.ISolarPower;

import java.util.List;

public interface IHealerPlant extends ISolarPower, IPlantAction {

    boolean isHealingPaused();

    List<LivingEntity> getSearchTarget();

    LivingEntity getHealingTarget();

    void setHealingTarget(LivingEntity healingTarget);

    boolean targetsForHeal();

    boolean targetsForEffect();

    boolean targetsForRevive();

    void healTargets();

    void clearEffects();

    void reviveTargets();

    int getDefaultHealTick();
}
