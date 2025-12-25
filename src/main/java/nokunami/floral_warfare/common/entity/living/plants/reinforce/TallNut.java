package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.PlantAttributeValues;

public class TallNut extends AbstractWallPlant {

    public TallNut(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.tallNut);

        // copied form crops and corpses WallNut
        lookControl = new LookControl(this) {
            @Override
            public void tick() {
                if (resetXRotOnTick()) {
                    mob.setXRot(0);
                }
            }

            @Override
            protected boolean resetXRotOnTick() {
                return false;
            }
        };
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 200)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        if (tamed) {
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(PlantAttributeValues.reinforceMintTamedHealthAlt);
            setHealth((float) PlantAttributeValues.reinforceMintTamedHealthAlt);
        } else this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(PlantAttributeValues.reinforceMintHealthAlt);
    }

    @Override
    public void baseTick() {
        // copied form crops and corpses WallNut
        if (firstTick) {
            setYRot(Math.round(getYRot()/90) * 90);
            setYHeadRot(Math.round(getYRot()/90) * 90);
            setYBodyRot(Math.round(getYRot()/90) * 90);
        }
        super.baseTick();
    }
}
