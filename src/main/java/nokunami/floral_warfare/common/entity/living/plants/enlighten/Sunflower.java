package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.SunRequestGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class Sunflower extends AbstractSunProducer {

    public Sunflower(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.sunflower);
        setDefaultSleepDelay(30);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(1, new SunRequestGoal<>(this, false));
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.is(FWItems.SPROUTENTIAL.get()) && getAge() <= 0) {
            setAge(300);
            getRadiantSun(player, hand, this);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    static <T extends BasePlant> void getRadiantSun(Player player, InteractionHand hand, T plant) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == FWItems.SPROUTENTIAL.get() && plant.isPlantAlive()) {
            List<Item> getRandomSprout = List.of(
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SPROUTENTIAL.get()
            );
            List<Item> getRandomSprout1 = List.of(
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.PEA_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SUN_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.SHROOM_SPROUT.get(),
                    FWItems.LATENT_SPROUT.get()
            );

            plant.playSound(FWSounds.DIRT_RISE.get(), 0.5F, 1);
            RandomSource random = plant.getRandom();
            ItemStack itemStack = new ItemStack(getRandomSprout.get(Mth.clamp(random.nextIntBetweenInclusive(0, getRandomSprout.size() - 1), 0 , getRandomSprout.size() - 1)));
            if (itemStack.getItem() == FWItems.SPROUTENTIAL.get()) itemStack =  new ItemStack(getRandomSprout1.get(Mth.clamp(random.nextIntBetweenInclusive(0, getRandomSprout1.size() - 1), 0 , getRandomSprout1.size() - 1)));
            ItemStack filledResult = ItemUtils.createFilledResult(itemstack, player, itemStack, false);
            player.setItemInHand(hand, filledResult);
        }
    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(15);
    }
}