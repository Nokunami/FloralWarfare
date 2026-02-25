package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

public class Peashooter extends AbstractPeashooter {
    public Peashooter(EntityType<? extends Peashooter> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.peashooter);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (getExp() < 100) setExp(Mth.clamp(getExp() + 1, 0, 100));
        return super.hurt(source, amount);
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel serverLevel, @NotNull LivingEntity entity) {
        if (getExp() < 100) setExp(Mth.clamp(getExp() + random.nextIntBetweenInclusive(1, 3), 0, 100));
        return super.killedEntity(serverLevel, entity);
    }

    @Override
    public ActionProperties actConfig() {
        int exp = Mth.clamp((getExp() / 100) * 20, 0, 20);
        return new ActionProperties().actionDelay(32 - exp, 28 - exp, 32 - exp);
    }
}
