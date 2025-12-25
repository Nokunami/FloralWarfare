package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SplitPeaHead extends AbstractPeaHead {

    public SplitPeaHead(EntityType<? extends BasePlant> type, SplitPea parent) {
        super(type, parent);
        this.setParent(parent);
        this.setDefaultPeaAmount(2);
        this.setPeashootingInterval(3);
    }

    public SplitPeaHead(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        this.setDefaultPeaAmount(2);
        this.setPeashootingInterval(3);
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new SplitPeaHeadBodyControl(this);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getParent() != null && this.getParent() instanceof SplitPea pea) {
            pea.split = this;
            this.setYBodyRot(-pea.yBodyRot);
            if (this.getTarget() != null)
                pea.setYHeadRot(-this.yBodyRot);
        }
    }

    @Override
    public int getMaxHeadYRot() {
        return 25;
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (this.getParent() != null && this.getParent() instanceof SplitPea pea && pea.getTarget() != target)
            super.setTarget(target);
    }

    public static class SplitPeaHeadBodyControl extends BodyRotationControl {

        public SplitPeaHeadBodyControl(Mob pMob) {
            super(pMob);
        }

        @Override
        public void clientTick() {
        }
    }
}