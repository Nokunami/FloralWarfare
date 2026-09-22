package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintTamedHealthAlt;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class TallNut extends AbstractWallPlant {

    public TallNut(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    @Override protected LookControl createLookControl() { return new WallLookControl(this); }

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

//    @Override
//    protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dim) {
//        return dim.height * 0.795F;
//    }

    @Override public void tamedAttributes(boolean tamed) { tamedHealthStat(this, reinforceMintTamedHealthAlt); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().tallNut)
                .eyeHeight(0.795)
                ;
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
