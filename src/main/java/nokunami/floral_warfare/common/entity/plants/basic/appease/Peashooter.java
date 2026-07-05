package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantCombatMovementGoal1;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.UUID;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;

public class Peashooter extends AbstractPeashooter {
    /** Stores the UUID of the most recent lightning bolt to strike */
    @Nullable
    private UUID lastLightningBoltUUID;

    public Peashooter(EntityType<? extends Peashooter> type, Level level) { super(type, level); }

    @Override
    public void thunderHit(@NotNull ServerLevel level, @NotNull LightningBolt lightningBolt) {
        UUID uuid = lightningBolt.getUUID();
        if (!uuid.equals(this.lastLightningBoltUUID)) {
            this.lastLightningBoltUUID = uuid;
            convertPlant(FWEntityTypes.Plants.ELECTRO_PEA.get(), true);
        }
    }

    @Override
    public ActionConfig actConfig() {
        int exp = (int) Math.min((float) getExp() / getMaxLevel() * 5, 5);
        return super.actConfig()
                .action(27 - exp, 5, 22 - exp)
                ;
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.peashooter, PacketCooldown.peashooter);
    }
}
