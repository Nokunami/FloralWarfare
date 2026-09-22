package nokunami.floral_warfare.common.entity.plants.evolvedPlants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.misc.LegNode;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWPos;
import nokunami.floral_warfare.common.registries.FWAttributes;

public class WarfareSunflower extends EvolvedPlant {
    public LegNode leg1 = new LegNode(Vec3.ZERO);
    public LegNode leg2 = new LegNode(Vec3.ZERO);
    public LegNode leg3 = new LegNode(Vec3.ZERO);
    public LegNode leg4 = new LegNode(Vec3.ZERO);

    public WarfareSunflower(EntityType<? extends WarfareSunflower> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 65)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            if (leg1 != null) {
//                var leg1RestPos = new Vec3(4, 0, -4);
//                leg1 = leg1RestPos;
                leg1.update(this);
            }
        }
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }
}