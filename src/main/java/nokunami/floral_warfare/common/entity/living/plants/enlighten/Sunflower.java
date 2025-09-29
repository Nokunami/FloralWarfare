package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.living.plants.SunProducingPlant;
import org.jetbrains.annotations.NotNull;

public class Sunflower extends SunProducingPlant {

    public Sunflower(EntityType<? extends SunProducingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.sunflower);
        setSleepingTime(PlantSleepingTime.NIGHT);
        setDefaultSleepDelay(30);
        setSunAnim(10);
        setSunCost(2);
    }

    @Override
    public void animationTick() {
        super.animationTick();
    }

//    @Override
//    public int getMaxHeadXRot() {
//        return 10;
//    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.isSecondaryUseActive()) {
            this.shouldProduceSun(!this.isAbleToProduceSun());
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}
