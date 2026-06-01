package nokunami.floral_warfare.common.entity.plants.basic.enchant;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractShroom;
import nokunami.floral_warfare.common.registries.FWEffects;
import org.jetbrains.annotations.NotNull;

public class HypnoShroom extends AbstractShroom {

    public HypnoShroom(EntityType<? extends AbstractShroom> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new DistractEnemyGoal(this));
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        Entity attcker = source.getEntity();
        if (attcker instanceof Mob mob && mob.distanceTo(this) < 2 && MobUtil.isNotHypnotized(mob)) {
            mob.addEffect(new MobEffectInstance(FWEffects.HYPNOTIZED.get(), -1));
        }
        return super.hurt(source, amount);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.hypnoShroom, PacketCooldown.hypnoShroom);
    }
}