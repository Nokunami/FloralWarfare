package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class Marigold extends BasePlant {

    public Marigold(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isBaby()) return EntityDimensions.scalable(0.6F, 0.8F);
        return super.getDimensions(pose);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                ;
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.marigold, PacketCooldown.marigold)
                .setWithConfig(plantPropertiesConfig().marigold)
                ;
    }
}
