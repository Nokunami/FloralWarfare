package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintHealthAlt;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintTamedHealthAlt;

public class TallNut extends AbstractWallPlant {

    public TallNut(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);

        // copied form crops and corpses WallNut
        lookControl = new LookControl(this) {
            @Override
            public void tick() {
                if (resetXRotOnTick()) mob.setXRot(0);

                if (lookAtCooldown > 0) {
                    lookAtCooldown--;
                    getYRotD().ifPresent(p_287447_ -> mob.yHeadRot = rotateTowards(mob.yHeadRot, p_287447_, yMaxRotSpeed));
                    getXRotD().ifPresent(p_352768_ -> mob.setXRot(rotateTowards(mob.getXRot(), p_352768_, xMaxRotAngle)));
                }
            }

            @Override protected boolean resetXRotOnTick() { return false; }
        };
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 200)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new BodyRotationControl(this) {
            @Override
            public void clientTick() { }
        };
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.795F;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, reinforceMintHealthAlt, reinforceMintTamedHealthAlt);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.tallNut, PacketCooldown.tallNut);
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
