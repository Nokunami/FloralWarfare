package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

public class Peashooter extends AbstractPeashooter {

    public Peashooter(EntityType<? extends Peashooter> type, Level level) {
        super(type, level);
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
    public ActionConfig actConfig() {
        int exp = (int) Math.min((float) getExp() / getMaxLevel() * 5, 5);
        return new ActionConfig(this)
                .action(27 - exp, 5, 22 - exp)
                ;
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.peashooter, PacketCooldown.peashooter)
                .maxLevel(100);
    }
}
