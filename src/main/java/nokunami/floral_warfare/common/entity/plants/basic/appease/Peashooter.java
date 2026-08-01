package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.UUID;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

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
        return super.actConfig()
                .action(mob -> {
                    int exp = (int) Math.min((float) getExp() / getMaxLevel() * 5, 5);
                    return new ActionInterval(27 - exp, 5, 22 - exp);
                })
                ;
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().peashooter)
                ;
    }
}
