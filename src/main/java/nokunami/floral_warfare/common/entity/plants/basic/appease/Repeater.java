package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

public class Repeater extends AbstractPeashooter {
    public Repeater(EntityType<? extends Repeater> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.repeater);
        setDefaultShotAmount(2);
        setShootingInterval(3);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        MobUtil.tamedHealthStat(this, tamed, 20, 30);
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (itemStack.is(Items.NETHERITE_HELMET)) {
            convertPlant(FWEntityTypes.GATLING_PEA.get(), true);
            itemStack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().actInterval(8);
    }
}
